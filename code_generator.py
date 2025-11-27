import llvmlite.ir as ir
import llvmlite.binding as llvm
from utils import *
from gen.LiteScriptVisitor import LiteScriptVisitor
from gen.LiteScriptParser import LiteScriptParser


class CodeGenerator(LiteScriptVisitor):
    def __init__(self, debug_mode=False):
        super().__init__()
