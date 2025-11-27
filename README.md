# LiteScript - Compilador

**LiteScript** é uma linguagem de programação estaticamente tipada com sintaxe inspirada em JavaScript/TypeScript e suporte a orientação a objetos. Este projeto implementa um compilador completo que realiza análise léxica, sintática, semântica e geração de código LLVM IR.

---

## Índice

- [Instalação](#instalação)
- [Execução](#execução)
  - [Exemplos de Código com Sucesso](#exemplos-de-código-com-sucesso)
  - [Exemplos de Código com Erro](#exemplos-de-código-com-erro)
- [Especificação da Linguagem](#especificação-da-linguagem)
  - [Tipos Primitivos](#tipos-primitivos)
  - [Operadores](#operadores)
  - [Precedência de Operadores](#precedência-de-operadores)
  - [Estruturas de Controle](#estruturas-de-controle)
  - [Funções](#funções)
  - [Classes](#classes)
  - [Escopo](#escopo)
  - [Funções Nativas](#funções-nativas)
- [Arquitetura do Compilador](#arquitetura-do-compilador)
- [Testes](#testes)

---

## Instalação

```bash
pip install -r requirements.txt
```

As bibliotecas necessárias são:
- `antlr4-python3-runtime==4.13.1` - Runtime do ANTLR para análise léxica/sintática
- `llvmlite==0.41.1` - Interface Python para geração de código LLVM IR

---

## Execução

### Compilar um arquivo específico

```bash
python compiler.py <caminho_do_arquivo.lts>
```

### Compilar todos os testes

```bash
python compile_all.py
```

Este comando compila todos os arquivos `.lts` no diretório `tests/` e exibe um relatório de sucessos e falhas.

---

## Exemplos de Código com Sucesso

### 1. Hello World com Operadores Básicos

```javascript
// Arquivo: hello.lts
function void main() {
    print("Hello, LiteScript!");
    
    let int x = 10;
    let int y = 20;
    let int soma = x + y;
    
    print("A soma de", x, "e", y, "é", soma);
}
```

**Compilar:**
```bash
python compiler.py hello.lts
```

**Saída esperada:**
```
✓ Análise sintática concluída com sucesso
✓ Análise semântica concluída com sucesso
✓ Geração de código concluída
```

---

### 2. Novos Operadores (Exponenciação e Módulo)

```javascript
// Arquivo: novos_operadores.lts
function void main() {
    // Operador unário +
    let int positivo = +15;
    print("Positivo:", positivo);
    
    // Exponenciação **
    let int base = 2;
    let int exp = 8;
    let int resultado = base ** exp;
    print("2^8 =", resultado);  // 256
    
    // Módulo % (apenas inteiros)
    let int dividendo = 17;
    let int divisor = 5;
    let int resto = dividendo % divisor;
    print("17 % 5 =", resto);  // 2
    
    // Concatenação de strings com +
    let str saudacao = "Olá" + " " + "Mundo";
    print(saudacao);
}
```

**Compilar:**
```bash
python compiler.py novos_operadores.lts
```

---

### 3. Funções com Retorno e Recursão

```javascript
// Arquivo: funcoes.lts
function int fatorial(int n) {
    if (n <= 1) {
        return 1;
    }
    return n * fatorial(n - 1);
}

function real potencia(real base, int exp) {
    let real resultado = 1.0;
    for (let int i = 0; i < exp; i = i + 1) {
        resultado *= base;
    }
    return resultado;
}

function void main() {
    let int fat = fatorial(5);
    print("5! =", fat);  // 120
    
    let real pot = potencia(2.5, 3);
    print("2.5^3 =", pot);  // 15.625
}
```

---

### 4. Classes e Orientação a Objetos

```javascript
// Arquivo: classes.lts
class Contador {
    int valor;
    
    Contador constructor(int inicial) {
        this.valor = inicial;
    }
    
    void incrementar() {
        this.valor = this.valor + 1;
    }
    
    int obterValor() {
        return this.valor;
    }
}

function void main() {
    let Contador c = new Contador(10);
    c.incrementar();
    c.incrementar();
    
    let int val = c.obterValor();
    print("Valor do contador:", val);  // 12
}
```

---

### 5. Conversão de Tipos (Cast)

```javascript
// Arquivo: cast.lts
function void main() {
    // Int <-> Real
    let int x = 42;
    let real y = real(x);
    print("Int para Real:", y);  // 42.0
    
    let real pi = 3.14159;
    let int pi_int = int(pi);
    print("Real para Int:", pi_int);  // 3
    
    // Qualquer tipo para String
    let str num_str = str(x);
    print("Int para String:", num_str);
    
    // Para Bool (0 = false, != 0 = true)
    let bool zero = bool(0);
    let bool nao_zero = bool(5);
    print("0 -> bool:", zero);      // false
    print("5 -> bool:", nao_zero);  // true
}
```

---

## Exemplos de Código com Erro

### 1. Erro: Função sem Retorno

```javascript
// ERRO: função int deve ter return
function int semReturn() {
    let int x = 10;
    print(x);
    // FALTA: return x;
}
```

**Erro esperado:**
```
[ERRO] Função 'semReturn' deve ter pelo menos um return
```

---

### 2. Erro: Tipo Incompatível

```javascript
// ERRO: atribuição de tipos incompatíveis
function void main() {
    let int x = "texto";  // int não pode receber string
}
```

**Erro esperado:**
```
[ERRO] Tipo incompatível na atribuição: esperado 'int', encontrado 'str'
```

---

### 3. Erro: Variável Não Declarada

```javascript
// ERRO: variável não declarada
function void main() {
    x = 10;  // 'x' não foi declarada
    print(x);
}
```

**Erro esperado:**
```
[ERRO] Variável 'x' não declarada
```

---

### 4. Erro: Break Fora de Loop

```javascript
// ERRO: break só pode ser usado dentro de loops
function void main() {
    let int x = 10;
    break;  // break fora de for/while
}
```

**Erro esperado:**
```
[ERRO] 'break' só pode ser usado dentro de loops
```

---

### 5. Erro: Cast Inválido

```javascript
// ERRO: string não pode ser convertida para int/bool
function void main() {
    let str texto = "hello";
    let int numero = int(texto);  // Cast inválido
}
```

**Erro esperado:**
```
[ERRO] Cast inválido: não é possível converter 'str' para 'int'
```

---

### 6. Erro: Operador Módulo com Real

```javascript
// ERRO: % só aceita inteiros
function void main() {
    let real x = 10.5;
    let real y = 3.2;
    let real resto = x % y;  // % requer int
}
```

**Erro esperado:**
```
[ERRO] Operador '%' requer operandos inteiros, encontrado 'real'
```

---

### 7. Erro: Concatenação Inválida

```javascript
// ERRO: não pode concatenar string + int diretamente
function void main() {
    let str msg = "Valor: " + 10;  // precisa de cast: str(10)
}
```

**Erro esperado:**
```
[ERRO] Operador '+' requer operandos do mesmo tipo para concatenação
```

---

## Especificação da Linguagem

### Tipos Primitivos

| Tipo   | Descrição              | Exemplo               |
|--------|------------------------|-----------------------|
| `int`  | Número inteiro         | `42`, `-10`, `0`      |
| `real` | Número real            | `3.14`, `-2.5`, `1e-3`|
| `str`  | String                 | `"Olá"`, `"mundo"`    |
| `bool` | Booleano               | `true`, `false`       |
| `void` | Sem retorno (funções)  | -                     |

**Arrays multidimensionais:**
```javascript
let int[5] vetor;           // Array 1D
let real[3][3] matriz;      // Array 2D
let str[2][4][3] tensor;    // Array 3D
```

---

### Operadores

#### Aritméticos
| Operador | Descrição       | Exemplo       | Resultado |
|----------|-----------------|---------------|-----------|
| `+`      | Adição          | `5 + 3`       | `8`       |
| `-`      | Subtração       | `5 - 3`       | `2`       |
| `*`      | Multiplicação   | `5 * 3`       | `15`      |
| `/`      | Divisão         | `10 / 3`      | `3`       |
| `%`      | Módulo (int)    | `10 % 3`      | `1`       |
| `**`     | Exponenciação   | `2 ** 8`      | `256`     |

**Observação:** O operador `%` **só aceita operandos inteiros**.

#### Unários Aritméticos
| Operador | Descrição           | Exemplo | Resultado      |
|----------|---------------------|---------|----------------|
| `+`      | Positivo            | `+5`    | `5`            |
| `-`      | Negação             | `-5`    | `-5`           |

#### Incremento/Decremento
| Operador | Descrição           | Exemplo | Resultado      |
|----------|---------------------|---------|----------------|
| `++`     | Pré-incremento      | `++x`   | `x = x + 1`    |
| `--`     | Pré-decremento      | `--x`   | `x = x - 1`    |

#### Relacionais
| Operador | Descrição         | Exemplo  | Resultado |
|----------|-------------------|----------|-----------|
| `<`      | Menor que         | `5 < 10` | `true`    |
| `>`      | Maior que         | `5 > 10` | `false`   |
| `<=`     | Menor ou igual    | `5 <= 5` | `true`    |
| `>=`     | Maior ou igual    | `5 >= 3` | `true`    |
| `==`     | Igual             | `5 == 5` | `true`    |
| `!=`     | Diferente         | `5 != 3` | `true`    |

#### Lógicos
| Operador | Descrição      | Exemplo             | Resultado |
|----------|----------------|---------------------|-----------|
| `&&`     | E lógico       | `true && false`     | `false`   |
| `||`     | OU lógico      | `true || false`     | `true`    |
| `!`      | Negação        | `!true`             | `false`   |

**Curto-circuito:** Os operadores `&&` e `||` avaliam o segundo operando apenas se necessário:
- `false && expr` → não avalia `expr`
- `true || expr` → não avalia `expr`

#### Atribuição
| Operador | Descrição                  | Exemplo     | Equivalente        |
|----------|----------------------------|-------------|--------------------|
| `=`      | Atribuição simples         | `x = 5`     | -                  |
| `+=`     | Adiciona e atribui         | `x += 5`    | `x = x + 5`        |
| `-=`     | Subtrai e atribui          | `x -= 5`    | `x = x - 5`        |
| `*=`     | Multiplica e atribui       | `x *= 5`    | `x = x * 5`        |
| `/=`     | Divide e atribui           | `x /= 5`    | `x = x / 5`        |
| `%=`     | Módulo e atribui           | `x %= 5`    | `x = x % 5`        |
| `&&=`    | E lógico e atribui         | `x &&= y`   | `x = x && y`       |
| `||=`    | OU lógico e atribui        | `x ||= y`   | `x = x || y`       |

#### Concatenação de Strings
```javascript
let str msg = "Olá" + " " + "Mundo";  // "Olá Mundo"
```
**Atenção:** Não é possível concatenar `str` diretamente com outros tipos. Use cast:
```javascript
let str msg = "Valor: " + str(42);  // OK
```

---

### Precedência de Operadores

Da **maior** para **menor** precedência:

| Nível | Operadores              | Associatividade   |
|-------|-------------------------|-------------------|
| 1     | `++`, `--`, `!`, `+`(unário), `-`(unário) | Direita para Esquerda |
| 2     | `**`                    | **Direita para Esquerda** |
| 3     | `*`, `/`, `%`           | Esquerda para Direita |
| 4     | `+`, `-`                | Esquerda para Direita |
| 5     | `<`, `>`, `<=`, `>=`, `==`, `!=` | Esquerda para Direita |
| 6     | `&&`                    | Esquerda para Direita |
| 7     | `||`                    | Esquerda para Direita |
| 8     | `=`, `+=`, `-=`, `*=`, `/=`, `%=`, `&&=`, `||=` | **Direita para Esquerda** |

**Notas importantes:**
- **Exponenciação (`**`)** e **atribuições** são avaliadas da **direita para esquerda**
- Exemplo: `2 ** 3 ** 2` = `2 ** (3 ** 2)` = `2 ** 9` = `512`
- Use parênteses para alterar a precedência: `(2 ** 3) ** 2` = `8 ** 2` = `64`

---

### Estruturas de Controle

#### if / else if / else
```javascript
if (condicao1) {
    // código
} else if (condicao2) {
    // código
} else {
    // código
}
```

#### for
```javascript
for (let int i = 0; i < 10; i = i + 1) {
    // código
}
```

#### while
```javascript
while (condicao) {
    // código
    if (condicao_saida) {
        break;  // sai do loop
    }
}
```

---

### Funções

#### Declaração
```javascript
function tipo_retorno nome(tipo param1, tipo param2) {
    // código
    return valor;
}
```

#### Funções void
```javascript
function void procedimento() {
    print("Sem retorno");
    return;  // opcional
}
```

#### Regras de retorno
- Funções **não-void** devem ter pelo menos um `return` com valor
- Funções **void** podem ter `return` sem valor ou não ter `return`
- O tipo do valor retornado deve ser compatível com o tipo declarado

---

### Classes

#### Declaração
```javascript
class NomeDaClasse {
    tipo atributo1;
    tipo atributo2;
    
    NomeDaClasse constructor(tipo param) {
        this.atributo1 = param;
    }
    
    tipo_retorno metodo(tipo param) {
        // código
        return valor;
    }
}
```

#### Instanciação e uso
```javascript
let NomeDaClasse obj = new NomeDaClasse(argumento);
obj.atributo1 = valor;
let tipo resultado = obj.metodo(argumento);
```

#### Acesso com `this`
Dentro de métodos e construtores, use `this` para acessar atributos:
```javascript
this.atributo = valor;
let tipo x = this.outroAtributo;
```

---

### Escopo

LiteScript suporta **dois tipos de escopo local**:

1. **Escopo de função:** Variáveis declaradas em funções são locais à função
2. **Escopo de bloco:** Variáveis declaradas em blocos `{ }` (if, for, while) são locais ao bloco

```javascript
function void exemplo() {
    let int x = 10;  // escopo da função
    
    if (x > 5) {
        let int y = 20;  // escopo do bloco if
        print(y);  // OK
    }
    
    print(y);  // ERRO: y não está acessível aqui
}
```

**Escopo global:** Variáveis, funções e classes declaradas fora de qualquer bloco são globais.

---

### Funções Nativas

#### print
Imprime valores no console:
```javascript
print("Texto", variavel, 42, 3.14);
```

#### input
Lê valores do teclado:
```javascript
let int x, y;
input(x, y);
```

#### Cast (Conversão de Tipos)

| Função    | Conversão                        | Válido?               |
|-----------|----------------------------------|-----------------------|
| `int()`   | `real` → `int`                   | ✅ (trunca)           |
|           | `str` → `int`                    | ❌ Erro               |
|           | `bool` → `int`                   | ✅ (true=1, false=0)  |
| `real()`  | `int` → `real`                   | ✅                    |
|           | `str` → `real`                   | ❌ Erro               |
|           | `bool` → `real`                  | ✅ (true=1.0, false=0.0) |
| `str()`   | Qualquer tipo → `str`            | ✅ Sempre válido      |
| `bool()`  | `int` → `bool`                   | ✅ (0=false, !=0=true)|
|           | `real` → `bool`                  | ✅ (0.0=false, !=0.0=true) |
|           | `str` → `bool`                   | ❌ Erro               |

**Exemplos:**
```javascript
let int x = int(3.14);        // 3
let real y = real(5);         // 5.0
let str s = str(42);          // "42"
let bool b = bool(10);        // true
let bool b2 = bool(0);        // false
```

---

## Arquitetura do Compilador

O compilador é dividido em **4 fases principais**:

### 1. Análise Léxica e Sintática (ANTLR)
- **Arquivo:** `gen/LiteScript.g4`
- **Ferramenta:** ANTLR4
- Gera parser e lexer automaticamente
- Constrói árvore sintática abstrata (AST)

### 2. Descoberta de Símbolos
- **Arquivo:** `discovery_visitor.py`
- Primeira passagem pela AST
- Descobre funções, classes, métodos e construtores
- Constrói protótipos antes da análise semântica

### 3. Análise Semântica
- **Arquivo:** `semantic_analyzer.py`
- Segunda passagem pela AST
- Verifica tipos, escopos, retornos, declarações
- Detecta erros semânticos

### 4. Geração de Código (Ainda em Desenvolvimento)
- **Arquivo:** `code_generator.py`
- Terceira passagem pela AST
- Gera código LLVM IR
- Saída: arquivo `.ll` (LLVM Intermediate Representation)

### Fluxo de Execução

```
arquivo.lts
    ↓
[Lexer/Parser ANTLR] → AST
    ↓
[Discovery Visitor] → Tabela de Símbolos
    ↓
[Semantic Analyzer] → Validação + Erros
    ↓
[Code Generator] → arquivo.ll (LLVM IR)
```

---

## Testes

O diretório `tests/` contém **8 arquivos** de teste:

| Arquivo            | Descrição                                      | Status   |
|--------------------|------------------------------------------------|----------|
| `basics.lts`       | Tipos básicos, variáveis, arrays               | ✅ Passa |
| `operators.lts`    | Todos os operadores (incluindo novos)          | ✅ Passa |
| `control_flow.lts` | if, for, while, break                          | ✅ Passa |
| `functions.lts`    | Funções, parâmetros, retornos, recursão        | ✅ Passa |
| `strings.lts`      | print, input, concatenação, cast               | ✅ Passa |
| `classes.lts`      | Classes, construtores, métodos, this           | ✅ Passa |
| `complete.lts`     | Teste integrado com todas as funcionalidades   | ✅ Passa |
| `errors.lts`       | 15+ erros semânticos intencionais              | ❌ Falha (esperado) |

### Executar todos os testes

```bash
python compile_all.py
```

### Executar teste específico

```bash
python compiler.py tests/operators.lts
```

---

## Atualizações da Especificação

### Novidades Implementadas

#### 1. Novos Operadores
- **`+` unário:** Operador de positivação explícita (como `-` unário)
- **`+` binário para strings:** Concatenação de strings (`"a" + "b"`)
- **`%` módulo:** Resto da divisão **apenas entre inteiros**
- **`**` exponenciação:** Potenciação com associatividade direita-esquerda

#### 2. Precedência de Operadores Atualizada
- **Associatividade direita-esquerda:**
  - Operadores de atribuição: `=`, `+=`, `-=`, `*=`, `/=`, `%=`, `&&=`, `||=`
  - Exponenciação: `**`
- **Curto-circuito em operadores lógicos:**
  - `&&`: se o primeiro operando é `false`, não avalia o segundo
  - `||`: se o primeiro operando é `true`, não avalia o segundo

#### 3. Escopo de Bloco
- Variáveis declaradas em blocos `{ }` (if, for, while) têm escopo local ao bloco
- Antes: apenas escopo de função
- Agora: escopo de função **e** escopo de bloco

#### 4. Funções de Conversão de Tipos
- `int()`, `real()`, `str()`, `bool()`
- Conversões explícitas entre tipos compatíveis
- Regras de validação para evitar conversões inválidas (ex: `str` → `int`)