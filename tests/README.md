# Testes do Compilador LiteScript

Este diretório contém os arquivos de teste consolidados para validar o compilador LiteScript.

## Estrutura dos Testes (8 arquivos)

### Testes com Sucesso (7)

#### **basics.lts**
Tipos básicos e estruturas fundamentais:
- Declaração de variáveis (int, real, str, bool)
- Constantes
- Arrays unidimensionais e multidimensionais
- Iteração sobre arrays
- Atribuição composta em arrays

#### **operators.lts**
Todos os operadores da linguagem:
- Aritméticos: +, -, *, /, %, **
- Unários: -, ++, --
- Lógicos: &&, ||, !
- Relacionais: <, >, <=, >=, ==, !=
- Atribuição composta: +=, -=, *=, /=, %=, &&=, ||=
- Mistura de tipos (int + real = real)

#### **control_flow.lts**
Estruturas de controle:
- if, else if, else
- for (simples e aninhado)
- while (simples, com break, aninhado)
- Combinações de estruturas

#### **functions.lts**
Funções e procedimentos:
- Declaração e chamada de funções
- Parâmetros múltiplos
- Tipos de retorno: int, real, str, bool, void
- Arrays como parâmetros e retorno
- Funções recursivas (fatorial)
- Return vazio em funções void

#### **strings.lts**
Operações com strings e I/O:
- print com múltiplos parâmetros
- input com múltiplas variáveis
- Concatenação de strings (+ operator)
- Cast entre tipos (int↔real, para str, para bool)
- Cast em expressões

#### **classes.lts**
Programação orientada a objetos:
- Declaração de classes
- Atributos de instância
- Construtores
- Métodos (com e sem retorno)
- this para acesso a atributos
- Arrays como atributos
- Múltiplas classes

#### **complete.lts**
Teste integrado com todas as funcionalidades combinadas

### Teste com Falha Intencional (1)

#### **errors.lts**
Validação de 15 erros semânticos diferentes:

**Erros de Return (5):**
1. Função int sem return
2. Função void com return de valor
3. Função int com return sem valor
4. Tipo de retorno incompatível
5. Função str sem return

**Erros de Variáveis (3):**
6. Variável não declarada
7. Redeclaração de variável
8. Tipo incompatível na atribuição

**Erros de Controle (1):**
9. Break fora de loop

**Erros de Tipos (2):**
10. Operação com tipos incompatíveis
11. Função não declarada

**Erros de Cast (2):**
12. Cast inválido (str → int)
13. Cast inválido (str → bool)

**Erros de Operadores (2):**
14. Concatenação inválida (str + int)
15. Operação aritmética com string

## Regras de Validação

### Return
1. Funções `void` e construtores:
   - Podem não ter return
   - Se tiverem return, deve ser vazio (sem expressão)

2. Funções não-void:
   - Devem ter pelo menos um return
   - Return deve ter uma expressão do tipo correto

### Cast
- `int` ↔ `real`: Conversão válida
- Qualquer tipo → `str`: Sempre permitido
- `int`/`real`/`bool` → `bool`: Válido
- `str` → outros tipos: Inválido

### Concatenação
- `str` + `str` = `str`: Válido
- `int`/`real` + `int`/`real`: Operação aritmética
- `str` + outros tipos: Inválido

### Tipos em Expressões
- `int` + `int` = `int`
- `real` + `real` = `real`
- `int` + `real` = `real` (promoção automática)

## Como Executar

### Compilar um arquivo específico
```bash
python compiler.py tests/basics.lts
```

### Compilar todos os testes
```bash
python compile_all.py
```

## Estatísticas
- **Total de arquivos:** 8 (redução de 50% vs. anterior)
- **Testes passando:** 7 (87.5%)
- **Testes com erros intencionais:** 1 (12.5%)
- **Erros detectados:** 15 tipos diferentes de erros semânticos

## Melhorias na Organização

### Consolidações Realizadas
- `if.lts` + `for.lts` + `while.lts` → **control_flow.lts**
- `arithmetic.lts` + `logic.lts` + `assignment.lts` → **operators.lts**
- `variables.lts` + `vectors.lts` + `arrays_advanced.lts` → **basics.lts**
- `class.lts` + testes avançados → **classes.lts**
- `print_input.lts` + concatenação + cast → **strings.lts**
- `functions.lts` + `returns.lts` → **functions.lts** (consolidado)
- `errors.lts` + `return_errors.lts` → **errors.lts** (unificado)

### Benefícios
✅ Menos arquivos para gerenciar  
✅ Testes mais abrangentes por arquivo  
✅ Melhor organização por categoria  
✅ Cobertura completa mantida  
✅ Facilita manutenção futura
