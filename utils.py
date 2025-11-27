RED = "\033[91m"
GREEN = "\033[92m"
YELLOW = "\033[93m"
BLUE = "\033[94m"
MAGENTA = "\033[95m"
CYAN = "\033[96m"
WHITE = "\033[97m"
RESET = "\033[0m"


class Parameter:
    """Representa um parâmetro de função ou método"""

    def __init__(
        self,
        param_type: str,
        name: str,
        is_array: bool = False,
        array_dims: list = None,
    ):
        self.type = param_type
        self.name = name
        self.is_array = is_array
        self.array_dims = array_dims or []

    def __repr__(self):
        array_str = (
            "".join([f"[{dim}]" for dim in self.array_dims]) if self.is_array else ""
        )
        return f"{self.type}{array_str} {self.name}"


class FunctionPrototype:
    """Representa o protótipo de uma função"""

    def __init__(
        self,
        name: str,
        return_type: str,
        params: list[Parameter],
        is_array_return: bool = False,
        array_dims: list[int] = None,
    ):
        self.name = name
        self.return_type = return_type
        self.params = params
        self.is_array_return = is_array_return
        self.array_dims = array_dims or []

    def __repr__(self):
        array_str = (
            "".join([f"[{dim}]" for dim in self.array_dims])
            if self.is_array_return
            else ""
        )
        params_str = ", ".join([str(p) for p in self.params])
        return f"{self.return_type}{array_str} {self.name}({params_str})"


class ClassAttribute:
    """Representa um atributo de classe"""

    def __init__(
        self,
        attr_type: str,
        name: str,
        is_array: bool = False,
        array_dims: list[int] = None,
    ):
        self.type = attr_type
        self.name = name
        self.is_array = is_array
        self.array_dims = array_dims or []

    def __repr__(self):
        array_str = (
            "".join([f"[{dim}]" for dim in self.array_dims]) if self.is_array else ""
        )
        return f"{self.type}{array_str} {self.name}"


class ClassDefinition:
    """Representa uma definição de classe"""

    def __init__(self, name: str):
        self.name = name
        self.attributes: dict[str, ClassAttribute] = {}
        self.constructor: FunctionPrototype = None
        self.methods: dict[str, FunctionPrototype] = {}

    def add_attribute(self, attr: ClassAttribute):
        self.attributes[attr.name] = attr

    def set_constructor(self, constructor: FunctionPrototype):
        self.constructor = constructor

    def add_method(self, method: FunctionPrototype):
        self.methods[method.name] = method

    def __repr__(self):
        attrs_str = "\n  ".join([str(attr) for attr in self.attributes.values()])
        methods_str = "\n  ".join([str(method) for method in self.methods.values()])
        const_str = f"\n  {self.constructor}" if self.constructor else ""
        return f"class {self.name} {{\n  {attrs_str}{const_str}\n  {methods_str}\n}}"
