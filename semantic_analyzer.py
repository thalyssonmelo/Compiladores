from utils import *
from gen.LiteScriptVisitor import LiteScriptVisitor
from gen.LiteScriptParser import LiteScriptParser
from antlr4 import ParserRuleContext


class Symbol:
    """Representa um símbolo na tabela de símbolos"""

    def __init__(
        self,
        name: str,
        symbol_type: str,
        is_const: bool = False,
        is_array: bool = False,
        array_dims: list = None,
    ):
        self.name = name
        self.type = symbol_type
        self.is_const = is_const
        self.is_array = is_array
        self.array_dims = array_dims or []


class Scope:
    """Representa um escopo de símbolos"""

    def __init__(self, name: str, parent: "Scope" = None):
        self.name = name
        self.parent = parent
        self.symbols: dict[str, Symbol] = {}

    def define(self, symbol: Symbol):
        """Define um símbolo no escopo atual"""
        self.symbols[symbol.name] = symbol

    def resolve(self, name: str):
        """Resolve um símbolo buscando no escopo atual e nos pais"""
        if name in self.symbols:
            return self.symbols[name]
        elif self.parent:
            return self.parent.resolve(name)
        return None

    def resolve_local(self, name: str):
        """Resolve um símbolo apenas no escopo atual"""
        return self.symbols.get(name)


class SemanticAnalyzer(LiteScriptVisitor):

    PRIMITIVE_TYPES = {"int", "real", "str", "bool"}

    def __init__(
        self,
        functions: dict[str, FunctionPrototype],
        classes: dict[str, ClassDefinition],
        debug_mode: bool = True,
    ):
        super().__init__()
        self.debug_mode = debug_mode
        self.error_count: int = 0

        # Informações de descoberta
        self.functions: dict[str, FunctionPrototype] = functions  # Funções descobertas
        self.classes: dict[str, ClassDefinition] = classes  # Classes descobertas
        self.current_scope = Scope("global")  # Escopo atual

        # Contexto de execução
        self.current_function: FunctionPrototype = None  # FunctionPrototype atual
        self.current_class: ClassDefinition = None  # ClassDefinition atual
        self.in_loop: bool = False  # Se está dentro de loop
        self.in_constructor: bool = False  # Se está dentro de construtor

    def _error(self, msg, ctx: ParserRuleContext):
        self.error_count += 1
        line = ctx.start.line if hasattr(ctx, "start") else "?"
        column = ctx.start.column if hasattr(ctx, "start") else "?"
        print(f"{RED}[ERRO] {msg} na linha {line}, coluna {column}{RESET}")

    def _debug(self, msg, flag_list=None):
        if flag_list:
            flags = f"{{{','.join(f'{flag}' for flag in flag_list)}}} "
        else:
            flags = ""
        if self.debug_mode:
            print(f"{BLUE}{flags}{msg}{RESET}")

    def _has_return(self, stat_block_ctx):
        """Verifica se há pelo menos um return no bloco de código"""
        if not stat_block_ctx:
            return False

        # Verifica em stat*
        if stat_block_ctx.stat():
            for stat in stat_block_ctx.stat():
                if stat.returnStat():
                    return True

        # Verifica em finalStat
        if stat_block_ctx.finalStat():
            final_stat = stat_block_ctx.finalStat()
            if final_stat.returnStat():
                return True

        return False

    def _enter_scope(self, name: str):
        """Entra em um novo escopo"""
        self.current_scope = Scope(name, self.current_scope)
        self._debug(f"Entrando no escopo: {name}")

    def _exit_scope(self):
        """Sai do escopo atual"""
        self._debug(f"Saindo do escopo: {self.current_scope.name}")
        self.current_scope = self.current_scope.parent

    def _type_exists(self, type_name: str) -> bool:
        """Verifica se um tipo existe"""
        return type_name in self.PRIMITIVE_TYPES or type_name in self.classes

    def _types_compatible(self, left: str, right: str) -> bool:
        """Verifica se dois tipos são compatíveis para atribuição"""
        if left == right:
            return True

        # int pode ser atribuído a real
        if left == "real" and right == "int":
            return True

        # null pode ser atribuído a objetos
        if right == "null" and left in self.classes:
            return True

        return False

    def _get_arithmetic_result_type(self, left: str, right: str) -> str:
        """Retorna o tipo resultado de uma operação aritmética"""
        # Se pelo menos um é real, o resultado é real
        if left == "real" or right == "real":
            return "real"
        # Se ambos são int, o resultado é int
        if left == "int" and right == "int":
            return "int"
        return None  # Tipos incompatíveis

    def _extract_type_from_ctx(self, type_ctx: LiteScriptParser.TypeContext) -> dict:
        """Extrai informações de tipo de um contexto"""
        result = {"base_type": None, "is_array": False, "array_dims": []}

        if type_ctx.PRIMTYPE():
            result["base_type"] = type_ctx.PRIMTYPE().getText()
        elif type_ctx.ID():
            result["base_type"] = type_ctx.ID().getText()

        if type_ctx.vecShape():
            result["is_array"] = True
            vec_shape = type_ctx.vecShape()
            for i in range(len(vec_shape.INT())):
                dim = int(vec_shape.INT(i).getText())
                result["array_dims"].append(dim)

        return result

    # ===== VISITADORES PRINCIPAIS =====

    def visitProg(self, ctx):
        """Analisa o programa principal"""
        self._debug("Iniciando análise semântica")

        # Adiciona todas as funções e classes ao escopo global
        for func_name, func_proto in self.functions.items():
            symbol = Symbol(func_name, func_proto.return_type)
            self.current_scope.define(symbol)

        for class_name in self.classes.keys():
            symbol = Symbol(class_name, class_name)
            self.current_scope.define(symbol)

        # Analisa o corpo do programa
        self.visit(ctx.statBlock())

        return self.error_count == 0

    def visitStatBlock(self, ctx):
        """Visita bloco de statements"""
        for stat in ctx.stat():
            self.visit(stat)
        self.visit(ctx.finalStat())

    def visitStat(self, ctx):
        """Visita um statement"""
        for child in ctx.children:
            txt = child.getText() if hasattr(child, "getText") else str(child)
            if txt not in [";", "\n", "\r", ""]:
                self.visit(child)

    def visitFinalStat(self, ctx):
        """Visita um statement final"""
        for child in ctx.children:
            txt = child.getText() if hasattr(child, "getText") else str(child)
            if txt not in [";", "\n", "\r", ""]:
                self.visit(child)

    # ===== VARIÁVEIS E CONSTANTES =====

    def visitVarDecl(self, ctx):
        var_type = self._extract_type_from_ctx(ctx.type_())
        var_name = ctx.ID().getText()
        op = ctx.ASSIGNOP().getText() if ctx.ASSIGNOP() else None
        if not self._type_exists(var_type["base_type"]):
            self._error(f'Tipo \'{var_type["base_type"]}\' não existe', ctx)
            return None
        if self.current_scope.resolve_local(var_name):
            self._error(f"Identificador '{var_name}' já declarado neste escopo", ctx)
            return None
        if op and op != "=":
            self._error(f"Operador inválido '{op}' na declaração de constante", ctx)
            return None
        symbol = Symbol(
            var_name,
            var_type["base_type"],
            is_array=var_type["is_array"],
            array_dims=var_type["array_dims"],
        )
        self.current_scope.define(symbol)
        if ctx.expr():
            expr_type = self.visit(ctx.expr())
            if expr_type and not self._types_compatible(
                var_type["base_type"], expr_type
            ):
                self._error(
                    f'Não é possível atribuir \'{expr_type}\' a \'{var_type["base_type"]}\'',
                    ctx,
                )
        return None

    def visitVarListDecl(self, ctx):
        var_type = self._extract_type_from_ctx(ctx.type_())
        if not self._type_exists(var_type["base_type"]):
            self._error(f"Tipo '{var_type['base_type']}' não existe", ctx)
            return None
        for id_node in ctx.ID():
            var_name = id_node.getText()
            if self.current_scope.resolve_local(var_name):
                self._error(
                    f"Identificador '{var_name}' já declarado neste escopo", ctx
                )
                continue
            symbol = Symbol(
                var_name,
                var_type["base_type"],
                is_array=var_type["is_array"],
                array_dims=var_type["array_dims"],
            )
            self.current_scope.define(symbol)
        return None

    def visitConstDecl(self, ctx):
        const_type = self._extract_type_from_ctx(ctx.type_())
        const_name = ctx.ID().getText()
        op = ctx.ASSIGNOP().getText()
        if not self._type_exists(const_type["base_type"]):
            self._error(f'Tipo \'{const_type["base_type"]}\' não existe', ctx)
            return None
        if self.current_scope.resolve_local(const_name):
            self._error(f"Identificador '{const_name}' já declarado neste escopo", ctx)
            return None
        if op != "=":
            self._error(f"Operador inválido '{op}' na declaração de constante", ctx)
            return None
        symbol = Symbol(
            const_name,
            const_type["base_type"],
            is_const=True,
            is_array=const_type["is_array"],
            array_dims=const_type["array_dims"],
        )
        self.current_scope.define(symbol)
        expr_type = self.visit(ctx.expr())
        if expr_type and not self._types_compatible(const_type["base_type"], expr_type):
            self._error(
                f'Não é possível atribuir \'{expr_type}\' a \'{const_type["base_type"]}\'',
                ctx,
            )
        return None

    # ===== CLASSES =====

    def visitClassDecl(self, ctx):
        class_name = ctx.ID().getText()
        class_def = self.classes[class_name]
        self._debug(f"Analisando classe: {class_name}")
        self.current_class = class_def
        if ctx.classConstructor():
            self.visit(ctx.classConstructor())
        for method_ctx in ctx.classMethod():
            self.visit(method_ctx)
        self.current_class = None

    def visitClassConstructor(self, ctx):
        constructor_name = ctx.ID().getText()
        self._debug(f"Analisando construtor: {constructor_name}")
        self._enter_scope(f"constructor_{constructor_name}")
        self.in_constructor = True
        self.current_function = self.current_class.constructor
        if ctx.paramList():
            for param in self.current_class.constructor.params:
                symbol = Symbol(
                    param.name,
                    param.type,
                    is_array=param.is_array,
                    array_dims=param.array_dims,
                )
                if self.current_scope.resolve_local(param.name):
                    self._error(f"Parâmetro '{param.name}' já declarado", ctx)
                else:
                    self.current_scope.define(symbol)
        self.visit(ctx.statBlock())
        self.in_constructor = False
        self.current_function = None
        self._exit_scope()

    def visitClassMethod(self, ctx):
        method_name = ctx.ID().getText()
        method_proto = self.current_class.methods[method_name]
        self._debug(f"Analisando método: {method_name}")
        self._enter_scope(f"method_{method_name}")
        self.current_function = method_proto
        if ctx.paramList():
            for param in method_proto.params:
                symbol = Symbol(
                    param.name,
                    param.type,
                    is_array=param.is_array,
                    array_dims=param.array_dims,
                )
                if self.current_scope.resolve_local(param.name):
                    self._error(f"Parâmetro '{param.name}' já declarado", ctx)
                else:
                    self.current_scope.define(symbol)
        self.visit(ctx.statBlock())

        # Métodos não-void devem ter return
        if method_proto.return_type != "void" and not self._has_return(ctx.statBlock()):
            self._error(
                f"Método '{method_name}' de tipo '{method_proto.return_type}' deve ter um 'return'",
                ctx,
            )

        self.current_function = None
        self._exit_scope()

    def visitNewObject(self, ctx):
        class_name = ctx.ID().getText()
        if class_name not in self.classes:
            self._error(f"Classe '{class_name}' não foi declarada", ctx)
            return None
        class_def = self.classes[class_name]
        args = []
        if ctx.argList():
            for expr_ctx in ctx.argList().expr():
                arg_type = self.visit(expr_ctx)
                args.append(arg_type)
        if len(args) != len(class_def.constructor.params):
            self._error(
                f"Construtor de '{class_name}' espera {len(class_def.constructor.params)} argumentos, recebeu {len(args)}",
                ctx,
            )
        else:
            for i, (arg_type, param) in enumerate(
                zip(args, class_def.constructor.params)
            ):
                if arg_type and not self._types_compatible(param.type, arg_type):
                    self._error(
                        f"Argumento {i+1} do construtor: esperado '{param.type}', encontrado '{arg_type}'",
                        ctx,
                    )
        return class_name

    def visitAttrAccess(self, ctx):
        accesses = ctx.varConstAccess()
        if not accesses:
            return None
        first_access = accesses[0]
        if first_access.ID():
            obj_name = first_access.ID().getText()
            symbol = self.current_scope.resolve(obj_name)
            if not symbol:
                self._error(f"Objeto '{obj_name}' não foi declarado", ctx)
                return None
            if symbol.type not in self.classes:
                self._error(f"'{obj_name}' não é um objeto", ctx)
                return None
            current_class = self.classes[symbol.type]
            for i in range(1, len(accesses)):
                access = accesses[i]
                if access.ID():
                    attr_name = access.ID().getText()
                    if attr_name not in current_class.attributes:
                        self._error(
                            f"Classe '{current_class.name}' não tem atributo '{attr_name}'",
                            ctx,
                        )
                        return None
                    attr = current_class.attributes[attr_name]
                    if i < len(accesses) - 1:
                        if attr.type not in self.classes:
                            self._error(f"'{attr_name}' não é um objeto", ctx)
                            return None
                        current_class = self.classes[attr.type]
                    else:
                        return attr.type
        return None

    def visitMethodCall(self, ctx):
        attr_access = ctx.attrAccess()
        accesses = attr_access.varConstAccess()
        if len(accesses) < 2:
            self._error("Chamada de método inválida", ctx)
            return None
        first_access = accesses[0]
        if first_access.ID():
            obj_name = first_access.ID().getText()
            symbol = self.current_scope.resolve(obj_name)
            if not symbol:
                self._error(f"Objeto '{obj_name}' não foi declarado", ctx)
                return None
            if symbol.type not in self.classes:
                self._error(f"'{obj_name}' não é um objeto", ctx)
                return None
            current_class = self.classes[symbol.type]
            for i in range(1, len(accesses) - 1):
                access = accesses[i]
                if access.ID():
                    attr_name = access.ID().getText()
                    if attr_name not in current_class.attributes:
                        self._error(
                            f"Classe '{current_class.name}' não tem atributo '{attr_name}'",
                            ctx,
                        )
                        return None
                    attr = current_class.attributes[attr_name]
                    if attr.type not in self.classes:
                        self._error(f"'{attr_name}' não é um objeto", ctx)
                        return None
                    current_class = self.classes[attr.type]
            last_access = accesses[-1]
            if last_access.ID():
                method_name = last_access.ID().getText()
                if method_name not in current_class.methods:
                    self._error(
                        f"Classe '{current_class.name}' não tem método '{method_name}'",
                        ctx,
                    )
                    return None
                method = current_class.methods[method_name]
                args = []
                if ctx.argList():
                    for expr_ctx in ctx.argList().expr():
                        arg_type = self.visit(expr_ctx)
                        args.append(arg_type)
                if len(args) != len(method.params):
                    self._error(
                        f"Método '{method_name}' espera {len(method.params)} argumentos, recebeu {len(args)}",
                        ctx,
                    )
                else:
                    for i, (arg_type, param) in enumerate(zip(args, method.params)):
                        if arg_type and not self._types_compatible(
                            param.type, arg_type
                        ):
                            self._error(
                                f"Argumento {i+1} de '{method_name}': esperado '{param.type}', encontrado '{arg_type}'",
                                ctx,
                            )
                return method.return_type
        return None

    def visitThisAttrAccess(self, ctx):
        if not self.current_class:
            self._error("'this' só pode ser usado dentro de uma classe", ctx)
            return None
        accesses = ctx.varConstAccess()
        if not accesses:
            return None
        current_class = self.current_class
        for i, access in enumerate(accesses):
            if access.ID():
                attr_name = access.ID().getText()
                if attr_name not in current_class.attributes:
                    self._error(
                        f"Classe '{current_class.name}' não tem atributo '{attr_name}'",
                        ctx,
                    )
                    return None
                attr = current_class.attributes[attr_name]
                if i < len(accesses) - 1:
                    if attr.type not in self.classes:
                        self._error(f"'{attr_name}' não é um objeto", ctx)
                        return None
                    current_class = self.classes[attr.type]
                else:
                    return attr.type
        return None

    def visitThisMethodCall(self, ctx):
        if not self.current_class:
            self._error("'this' só pode ser usado dentro de uma classe", ctx)
            return None
        this_attr_access = ctx.thisAttrAccess()
        accesses = this_attr_access.varConstAccess()
        if not accesses:
            return None
        current_class = self.current_class
        for i in range(len(accesses) - 1):
            access = accesses[i]
            if access.ID():
                attr_name = access.ID().getText()
                if attr_name not in current_class.attributes:
                    self._error(
                        f"Classe '{current_class.name}' não tem atributo '{attr_name}'",
                        ctx,
                    )
                    return None
                attr = current_class.attributes[attr_name]
                if attr.type not in self.classes:
                    self._error(f"'{attr_name}' não é um objeto", ctx)
                    return None
                current_class = self.classes[attr.type]
        last_access = accesses[-1]
        if last_access.ID():
            method_name = last_access.ID().getText()
            if method_name not in current_class.methods:
                self._error(
                    f"Classe '{current_class.name}' não tem método '{method_name}'", ctx
                )
                return None
            method = current_class.methods[method_name]
            args = []
            if ctx.argList():
                for expr_ctx in ctx.argList().expr():
                    arg_type = self.visit(expr_ctx)
                    args.append(arg_type)
            if len(args) != len(method.params):
                self._error(
                    f"Método '{method_name}' espera {len(method.params)} argumentos, recebeu {len(args)}",
                    ctx,
                )
            else:
                for i, (arg_type, param) in enumerate(zip(args, method.params)):
                    if arg_type and not self._types_compatible(param.type, arg_type):
                        self._error(
                            f"Argumento {i+1} de '{method_name}': esperado '{param.type}', encontrado '{arg_type}'",
                            ctx,
                        )
            return method.return_type
        return None

    # ===== FUNÇÕES =====

    def visitFuncDecl(self, ctx):
        func_name = ctx.ID().getText()
        func_proto = self.functions[func_name]
        self._enter_scope(f"function_{func_name}")
        self.current_function = func_proto
        if ctx.paramList():
            for param in func_proto.params:
                symbol = Symbol(
                    param.name,
                    param.type,
                    is_array=param.is_array,
                    array_dims=param.array_dims,
                )
                if self.current_scope.resolve_local(param.name):
                    self._error(f"Parâmetro '{param.name}' já declarado", ctx)
                else:
                    self.current_scope.define(symbol)
        self.visit(ctx.statBlock())

        # Funções não-void devem ter return
        if func_proto.return_type != "void" and not self._has_return(ctx.statBlock()):
            self._error(
                f"Função '{func_name}' de tipo '{func_proto.return_type}' deve ter um 'return'",
                ctx,
            )

        self.current_function = None
        self._exit_scope()

    def visitReturnStat(self, ctx):
        if not self.current_function:
            self._error("'return' só pode ser usado dentro de uma função", ctx)
            return None

        has_expr = ctx.expr() is not None
        expected_type = self.current_function.return_type
        is_constructor = self.current_function.name == "constructor"

        # Funções void ou construtores devem ter return vazio
        if expected_type == "void" or is_constructor:
            if has_expr:
                self._error("Função 'void' ou construtor não deve retornar valor", ctx)
        # Funções não-void devem ter return com expressão
        else:
            if not has_expr:
                self._error(
                    f"Função de tipo '{expected_type}' deve retornar um valor", ctx
                )
            else:
                expr_type = self.visit(ctx.expr())
                if expr_type and not self._types_compatible(expected_type, expr_type):
                    self._error(
                        f"Tipo de retorno incompatível: esperado '{expected_type}', encontrado '{expr_type}'",
                        ctx,
                    )
        return None

    def visitFuncCall(self, ctx):
        if ctx.printStat():
            for expr_ctx in ctx.printStat().expr():
                self.visit(expr_ctx)
            return "void"
        elif ctx.inputStat():
            for id_node in ctx.inputStat().ID():
                var_name = id_node.getText()
                symbol = self.current_scope.resolve(var_name)
                if not symbol:
                    self._error(f"Variável '{var_name}' não foi declarada", ctx)
            return "void"
        elif ctx.castStat():
            return self.visit(ctx.castStat())
        else:
            func_name = ctx.ID().getText()
            if func_name not in self.functions:
                self._error(f"Função '{func_name}' não foi declarada", ctx)
                return None
            func_proto = self.functions[func_name]
            args = []
            if ctx.argList():
                for expr_ctx in ctx.argList().expr():
                    arg_type = self.visit(expr_ctx)
                    args.append(arg_type)
            if len(args) != len(func_proto.params):
                self._error(
                    f"Função '{func_name}' espera {len(func_proto.params)} argumentos, recebeu {len(args)}",
                    ctx,
                )
            else:
                for i, (arg_type, param) in enumerate(zip(args, func_proto.params)):
                    if arg_type and not self._types_compatible(param.type, arg_type):
                        self._error(
                            f"Argumento {i+1} de '{func_name}': esperado '{param.type}', encontrado '{arg_type}'",
                            ctx,
                        )
            return func_proto.return_type

    # ===== ATRIBUIÇÕES =====

    def visitVarAssign(self, ctx):
        var_access = ctx.varConstAccess()
        if var_access.ID():
            var_name = var_access.ID().getText()
            symbol = self.current_scope.resolve(var_name)
            if not symbol:
                self._error(f"Variável '{var_name}' não foi declarada", ctx)
                return None
            if symbol.is_const:
                self._error(f"Não é possível atribuir à constante '{var_name}'", ctx)
                return None
            expr_type = self.visit(ctx.expr())
            if expr_type and not self._types_compatible(symbol.type, expr_type):
                self._error(
                    f"Não é possível atribuir '{expr_type}' a '{symbol.type}'", ctx
                )
        return None

    def visitAttrAssign(self, ctx):
        attr_type = self.visit(ctx.attrAccess())
        expr_type = self.visit(ctx.expr())
        if attr_type and expr_type and not self._types_compatible(attr_type, expr_type):
            self._error(f"Não é possível atribuir '{expr_type}' a '{attr_type}'", ctx)
        return None

    def visitThisAttrAssign(self, ctx):
        if not self.current_class:
            self._error("'this' só pode ser usado dentro de uma classe", ctx)
            return None
        attr_type = self.visit(ctx.thisAttrAccess())
        expr_type = self.visit(ctx.expr())
        if attr_type and expr_type and not self._types_compatible(attr_type, expr_type):
            self._error(f"Não é possível atribuir '{expr_type}' a '{attr_type}'", ctx)
        return None

    # ===== CONTROLE DE FLUXO =====

    def visitIfStat(self, ctx):
        for expr_ctx in ctx.expr():
            cond_type = self.visit(expr_ctx)
            if cond_type and cond_type != "bool":
                self._error(
                    f"Condição deve ser 'bool', encontrado '{cond_type}'", expr_ctx
                )
        for stat_block in ctx.statBlock():
            self._enter_scope("if")
            self.visit(stat_block)
            self._exit_scope()
        return None

    def visitForStat(self, ctx):
        self._enter_scope("for")
        self.in_loop = True
        if ctx.forLeftStat():
            self.visit(ctx.forLeftStat())
        if ctx.expr():
            cond_type = self.visit(ctx.expr())
            if cond_type and cond_type != "bool":
                self._error(
                    f"Condição do for deve ser 'bool', encontrado '{cond_type}'",
                    ctx.expr(),
                )
        if ctx.forRightStat():
            self.visit(ctx.forRightStat())
        self.visit(ctx.statBlock())
        self.in_loop = False
        self._exit_scope()
        return None

    def visitWhileStat(self, ctx):
        cond_type = self.visit(ctx.expr())
        if cond_type and cond_type != "bool":
            self._error(
                f"Condição do while deve ser 'bool', encontrado '{cond_type}'",
                ctx.expr(),
            )
        self._enter_scope("while")
        self.in_loop = True
        self.visit(ctx.statBlock())
        self.in_loop = False
        self._exit_scope()
        return None

    def visitBreakStat(self, ctx):
        if not self.in_loop:
            self._error("'break' só pode ser usado dentro de loop (for/while)", ctx)
        return None

    # ===== FUNÇÕES NATIVAS =====

    def visitCastStat(self, ctx):
        target_type = ctx.PRIMTYPE().getText()
        expr_type = self.visit(ctx.expr())

        # Cast é válido entre tipos numéricos
        if target_type in ["int", "real", "bool"]:
            if expr_type not in ["int", "real", "bool"]:
                self._error(
                    f"Não é possível fazer cast de '{expr_type}' para '{target_type}'",
                    ctx,
                )
                return None
        elif target_type == "str":
            # Qualquer tipo pode ser convertido para string
            pass
        else:
            self._error(f"Tipo de cast inválido: '{target_type}'", ctx)
            return None

        return target_type

    # ===== EXPRESSÕES BÁSICAS =====

    def visitIntExpr(self, ctx):
        return "int"

    def visitRealExpr(self, ctx):
        return "real"

    def visitBoolExpr(self, ctx):
        return "bool"

    def visitStrExpr(self, ctx):
        return "str"

    def visitNullExpr(self, ctx):
        return "null"

    def visitAttrExpr(self, ctx):
        return self.visit(ctx.attrAccess())

    def visitMethodExpr(self, ctx):
        return self.visit(ctx.methodCall())

    def visitThisAttrExpr(self, ctx):
        return self.visit(ctx.thisAttrAccess())

    def visitNewExpr(self, ctx):
        return self.visit(ctx.newObject())

    def visitThisMethodExpr(self, ctx):
        return self.visit(ctx.thisMethodCall())

    def visitFuncExpr(self, ctx):
        return self.visit(ctx.funcCall())

    def visitParensExpr(self, ctx):
        return self.visit(ctx.expr())

    def visitIdExpr(self, ctx):
        id_name = ctx.ID().getText()
        symbol = self.current_scope.resolve(id_name)
        if not symbol:
            self._error(f"Identificador '{id_name}' não foi declarado", ctx)
            return None
        return symbol.type

    def visitVarConstExpr(self, ctx):
        var_access = ctx.varConstAccess()
        if var_access.ID():
            var_name = var_access.ID().getText()
            symbol = self.current_scope.resolve(var_name)
            if not symbol:
                self._error(f"Variável '{var_name}' não foi declarada", ctx)
                return None
            return symbol.type
        return None

    # ===== OPERAÇÕES =====

    def visitUnaryOpExpr(self, ctx):
        expr_type = self.visit(ctx.expr())
        op = ctx.ADDOP().getText()
        if expr_type and expr_type not in ["int", "real"]:
            self._error(
                f"Operador '{op}' requer tipo numérico, encontrado '{expr_type}'", ctx
            )
            return None
        return expr_type

    def visitNotOpExpr(self, ctx):
        expr_type = self.visit(ctx.expr())
        if expr_type and expr_type != "bool":
            self._error(
                f"Operador '!' requer tipo 'bool', encontrado '{expr_type}'", ctx
            )
            return None
        return "bool"

    def visitIncOpExpr(self, ctx):
        expr_type = self.visit(ctx.expr())
        op = ctx.INCOP().getText()
        if expr_type and expr_type not in ["int", "real"]:
            self._error(
                f"Operador '{op}' requer tipo numérico, encontrado '{expr_type}'", ctx
            )
            return None
        return expr_type

    def visitExpOpExpr(self, ctx):
        exprs = ctx.expr()
        left = self.visit(exprs[0])
        right = self.visit(exprs[1])
        if left and left not in ["int", "real"]:
            self._error(
                f"Operador '**' requer tipos numéricos, encontrado '{left}'", ctx
            )
            return None
        if right and right not in ["int", "real"]:
            self._error(
                f"Operador '**' requer tipos numéricos, encontrado '{right}'", ctx
            )
            return None
        return self._get_arithmetic_result_type(left, right)

    def visitMulOpExpr(self, ctx):
        exprs = ctx.expr()
        left = self.visit(exprs[0])
        right = self.visit(exprs[1])
        op = ctx.MULOP().getText()
        if op == "%":
            # Operador % requer tipos inteiros
            if left and left != "int":
                self._error(f"Operador '%' requer tipo 'int', encontrado '{left}'", ctx)
                return None
            if right and right != "int":
                self._error(
                    f"Operador '%' requer tipo 'int', encontrado '{right}'", ctx
                )
                return None
            return "int"
        else:
            if left and left not in ["int", "real"]:
                self._error(
                    f"Operador '{op}' requer tipos numéricos, encontrado '{left}'",
                    ctx,
                )
                return None
            if right and right not in ["int", "real"]:
                self._error(
                    f"Operador '{op}' requer tipos numéricos, encontrado '{right}'",
                    ctx,
                )
                return None
            return self._get_arithmetic_result_type(left, right)

    def visitAddOpExpr(self, ctx):
        exprs = ctx.expr()
        left = self.visit(exprs[0])
        right = self.visit(exprs[1])

        # Verifica o operador
        op = ctx.ADDOP().getText()

        # Se é +, pode ser concatenação de strings ou operação aritmética
        if op == "+":
            # Se ambos são strings, é concatenação
            if left == "str" and right == "str":
                return "str"
            # Se ambos são numéricos, é soma
            elif left in ["int", "real"] and right in ["int", "real"]:
                return self._get_arithmetic_result_type(left, right)
            else:
                self._error(f"Operador '+' não suporta '{left}' e '{right}'", ctx)
                return None
        else:
            # Operador - requer tipos numéricos
            if left and left not in ["int", "real"]:
                self._error(
                    f"Operador '{op}' requer tipos numéricos, encontrado '{left}'",
                    ctx,
                )
                return None
            if right and right not in ["int", "real"]:
                self._error(
                    f"Operador '{op}' requer tipos numéricos, encontrado '{right}'",
                    ctx,
                )
                return None
            return self._get_arithmetic_result_type(left, right)

    def visitRelOpExpr(self, ctx):
        exprs = ctx.expr()
        left = self.visit(exprs[0])
        right = self.visit(exprs[1])
        op = ctx.RELOP().getText()
        if op in ["==", "!="]:
            # Igualdade pode comparar qualquer tipo
            if not self._types_compatible(left, right) and not self._types_compatible(
                right, left
            ):
                self._error(
                    f"Operador '{op}' não pode comparar '{left}' com '{right}'", ctx
                )
        else:
            # Outros operadores relacionais requerem tipos numéricos
            if left not in ["int", "real"]:
                self._error(
                    f"Operador '{op}' requer tipos numéricos, encontrado '{left}'",
                    ctx,
                )
            if right not in ["int", "real"]:
                self._error(
                    f"Operador '{op}' requer tipos numéricos, encontrado '{right}'",
                    ctx,
                )

        return "bool"

    def visitLogicOpExpr(self, ctx):
        exprs = ctx.expr()
        left = self.visit(exprs[0])
        right = self.visit(exprs[1])
        op = ctx.LOGICOP().getText()
        if left != "bool":
            self._error(f"Operador '{op}' requer tipo 'bool', encontrado '{left}'", ctx)
        if right != "bool":
            self._error(
                f"Operador '{op}' requer tipo 'bool', encontrado '{right}'", ctx
            )
        return "bool"
