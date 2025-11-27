"""
Script principal para compilação de LiteScript
Usa o lexer e parser gerados pelo ANTLR junto com análise semântica
"""

import os
import sys
import argparse
from antlr4 import *
from gen.LiteScriptLexer import LiteScriptLexer
from gen.LiteScriptParser import LiteScriptParser
from semantic_analyzer import SemanticAnalyzer
from discovery_visitor import DiscoveryVisitor
from utils import *


def main():
    parser_args = argparse.ArgumentParser(
        description="Compilador LiteScript - Análise léxica, sintática e semântica"
    )
    parser_args.add_argument(
        "arquivo_entrada",
        nargs="?",
        default="tests/complete.lts",
        help="Arquivo de entrada para análise",
    )
    parser_args.add_argument(
        "-d", "--debug", action="store_true", help="Ativa o modo de debug"
    )
    args = parser_args.parse_args()

    filename = args.arquivo_entrada
    debug_mode = args.debug

    if not os.path.exists(filename):
        print(f"{RED}Arquivo '{filename}' não encontrado.{RESET}")
        sys.exit(1)

    try:
        print(f"\n{CYAN}{'='*60}")
        print(f"Compilando: {filename}")
        print(f"{'='*60}{RESET}\n")

        # Lê o arquivo de entrada
        input_stream = FileStream(filename, encoding="utf-8")

        # Análise Léxica
        print(f"{YELLOW}[FASE 1] Análise Léxica{RESET}")
        lexer = LiteScriptLexer(input_stream)

        from antlr4.error.ErrorListener import ErrorListener

        class MyLexerErrorListener(ErrorListener):
            def syntaxError(self, recognizer, offendingSymbol, line, column, msg, e):
                raise Exception(f"Erro léxico na linha {line}, coluna {column}: {msg}")

        lexer.removeErrorListeners()
        lexer.addErrorListener(MyLexerErrorListener())

        token_stream = CommonTokenStream(lexer)
        print(f"{GREEN}Análise léxica concluída{RESET}\n")

        # Análise Sintática
        print(f"{YELLOW}[FASE 2] Análise Sintática{RESET}")
        parser = LiteScriptParser(token_stream)
        parser.removeErrorListeners()

        class MyParserErrorListener(ErrorListener):
            def syntaxError(self, recognizer, offendingSymbol, line, column, msg, e):
                raise Exception(
                    f"Erro de sintaxe na linha {line}, coluna {column}: {msg}"
                )

        parser.addErrorListener(MyParserErrorListener())

        tree = parser.prog()
        print(f"{GREEN}Análise sintática concluída{RESET}\n")

        # Discovery Phase
        print(f"{YELLOW}[FASE 3] Descoberta (Funções e Classes){RESET}")
        discovery_visitor = DiscoveryVisitor(debug_mode=debug_mode)
        discovery_success = discovery_visitor.visitProg(tree)

        if not discovery_success:
            print(f"{RED}Erros encontrados na fase de descoberta{RESET}")
            sys.exit(1)

        print(f"{GREEN}Descoberta concluída com sucesso{RESET}\n")

        # Análise Semântica
        print(f"{YELLOW}[FASE 4] Análise Semântica{RESET}")

        semantic_analyzer = SemanticAnalyzer(
            discovery_visitor.functions,
            discovery_visitor.classes,
            debug_mode=debug_mode,
        )
        semantic_success = semantic_analyzer.visitProg(tree)

        if semantic_success:
            print(f"{GREEN}{'='*60}")
            print(f"[OK] Análise semântica concluída com sucesso!")
            print(f"{'='*60}{RESET}\n")

            if debug_mode:
                print(f"{CYAN}Funções encontradas:{RESET}")
                for _, func_proto in discovery_visitor.functions.items():
                    print(f"  • {func_proto}")

                if discovery_visitor.classes:
                    print(f"\n{CYAN}Classes encontradas:{RESET}")
                    for class_name, _ in discovery_visitor.classes.items():
                        print(f"  • {class_name}")
        else:
            print(f"{RED}{'='*60}")
            print(
                f"[ERRO] Análise semântica falhou com {semantic_analyzer.error_count} erro(s)"
            )
            print(f"{'='*60}{RESET}\n")
            sys.exit(1)

    except Exception as e:
        print(f"\n{RED}[ERRO]: {e}{RESET}\n")
        sys.exit(1)


if __name__ == "__main__":
    main()
