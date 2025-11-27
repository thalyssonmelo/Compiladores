// Generated from c:/Users/iuryf/Projetos/UFPI/cmpl-final/gen/LiteScript.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class LiteScriptParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		LET=10, CONST=11, NEW=12, IF=13, ELSE=14, FOR=15, WHILE=16, BREAK=17, 
		FUNCTION=18, RETURN=19, CLASS=20, THIS=21, CONSTRUCTOR=22, PRINT=23, INPUT=24, 
		PRIMTYPE=25, VOID=26, NULL=27, INT=28, REAL=29, BOOL=30, STR=31, ID=32, 
		NOT=33, INCOP=34, ADDOP=35, MULOP=36, EXP=37, RELOP=38, LOGICOP=39, ASSIGNOP=40, 
		COMMENT=41, WS=42, NL=43;
	public static final int
		RULE_prog = 0, RULE_lineSep = 1, RULE_statBlock = 2, RULE_stat = 3, RULE_finalStat = 4, 
		RULE_vecShape = 5, RULE_type = 6, RULE_varConstDecl = 7, RULE_varConstAccess = 8, 
		RULE_vecAccess = 9, RULE_vecIndex = 10, RULE_classDecl = 11, RULE_classAttr = 12, 
		RULE_classConstructor = 13, RULE_classMethod = 14, RULE_attrAccess = 15, 
		RULE_methodCall = 16, RULE_thisAttrAccess = 17, RULE_thisMethodCall = 18, 
		RULE_newObject = 19, RULE_funcDecl = 20, RULE_funcType = 21, RULE_paramList = 22, 
		RULE_returnStat = 23, RULE_funcCall = 24, RULE_argList = 25, RULE_assignStat = 26, 
		RULE_ifStat = 27, RULE_forStat = 28, RULE_forLeftStat = 29, RULE_forRightStat = 30, 
		RULE_whileStat = 31, RULE_breakStat = 32, RULE_printStat = 33, RULE_inputStat = 34, 
		RULE_castStat = 35, RULE_expr = 36;
	private static String[] makeRuleNames() {
		return new String[] {
			"prog", "lineSep", "statBlock", "stat", "finalStat", "vecShape", "type", 
			"varConstDecl", "varConstAccess", "vecAccess", "vecIndex", "classDecl", 
			"classAttr", "classConstructor", "classMethod", "attrAccess", "methodCall", 
			"thisAttrAccess", "thisMethodCall", "newObject", "funcDecl", "funcType", 
			"paramList", "returnStat", "funcCall", "argList", "assignStat", "ifStat", 
			"forStat", "forLeftStat", "forRightStat", "whileStat", "breakStat", "printStat", 
			"inputStat", "castStat", "expr"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "';'", "'['", "']'", "','", "'{'", "'}'", "'('", "')'", "'.'", 
			"'let'", "'const'", "'new'", "'if'", "'else'", "'for'", "'while'", "'break'", 
			"'function'", "'return'", "'class'", "'this'", "'constructor'", "'print'", 
			"'input'", null, "'void'", "'null'", null, null, null, null, null, "'!'", 
			null, null, null, "'**'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, "LET", "CONST", 
			"NEW", "IF", "ELSE", "FOR", "WHILE", "BREAK", "FUNCTION", "RETURN", "CLASS", 
			"THIS", "CONSTRUCTOR", "PRINT", "INPUT", "PRIMTYPE", "VOID", "NULL", 
			"INT", "REAL", "BOOL", "STR", "ID", "NOT", "INCOP", "ADDOP", "MULOP", 
			"EXP", "RELOP", "LOGICOP", "ASSIGNOP", "COMMENT", "WS", "NL"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "LiteScript.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public LiteScriptParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgContext extends ParserRuleContext {
		public StatBlockContext statBlock() {
			return getRuleContext(StatBlockContext.class,0);
		}
		public TerminalNode EOF() { return getToken(LiteScriptParser.EOF, 0); }
		public ProgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prog; }
	}

	public final ProgContext prog() throws RecognitionException {
		ProgContext _localctx = new ProgContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_prog);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(74);
			statBlock();
			setState(75);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LineSepContext extends ParserRuleContext {
		public List<TerminalNode> NL() { return getTokens(LiteScriptParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(LiteScriptParser.NL, i);
		}
		public LineSepContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lineSep; }
	}

	public final LineSepContext lineSep() throws RecognitionException {
		LineSepContext _localctx = new LineSepContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_lineSep);
		int _la;
		try {
			setState(95);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(80);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(77);
					match(NL);
					}
					}
					setState(82);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(83);
				match(T__0);
				setState(87);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(84);
					match(NL);
					}
					}
					setState(89);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(91); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(90);
					match(NL);
					}
					}
					setState(93); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==NL );
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatBlockContext extends ParserRuleContext {
		public FinalStatContext finalStat() {
			return getRuleContext(FinalStatContext.class,0);
		}
		public List<TerminalNode> NL() { return getTokens(LiteScriptParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(LiteScriptParser.NL, i);
		}
		public List<StatContext> stat() {
			return getRuleContexts(StatContext.class);
		}
		public StatContext stat(int i) {
			return getRuleContext(StatContext.class,i);
		}
		public StatBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statBlock; }
	}

	public final StatBlockContext statBlock() throws RecognitionException {
		StatBlockContext _localctx = new StatBlockContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_statBlock);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(100);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NL) {
				{
				{
				setState(97);
				match(NL);
				}
				}
				setState(102);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(106);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(103);
					stat();
					}
					} 
				}
				setState(108);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,5,_ctx);
			}
			setState(109);
			finalStat();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatContext extends ParserRuleContext {
		public LineSepContext lineSep() {
			return getRuleContext(LineSepContext.class,0);
		}
		public VarConstDeclContext varConstDecl() {
			return getRuleContext(VarConstDeclContext.class,0);
		}
		public AssignStatContext assignStat() {
			return getRuleContext(AssignStatContext.class,0);
		}
		public FuncCallContext funcCall() {
			return getRuleContext(FuncCallContext.class,0);
		}
		public ReturnStatContext returnStat() {
			return getRuleContext(ReturnStatContext.class,0);
		}
		public BreakStatContext breakStat() {
			return getRuleContext(BreakStatContext.class,0);
		}
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public ThisMethodCallContext thisMethodCall() {
			return getRuleContext(ThisMethodCallContext.class,0);
		}
		public ClassDeclContext classDecl() {
			return getRuleContext(ClassDeclContext.class,0);
		}
		public FuncDeclContext funcDecl() {
			return getRuleContext(FuncDeclContext.class,0);
		}
		public IfStatContext ifStat() {
			return getRuleContext(IfStatContext.class,0);
		}
		public ForStatContext forStat() {
			return getRuleContext(ForStatContext.class,0);
		}
		public WhileStatContext whileStat() {
			return getRuleContext(WhileStatContext.class,0);
		}
		public StatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stat; }
	}

	public final StatContext stat() throws RecognitionException {
		StatContext _localctx = new StatContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_stat);
		int _la;
		try {
			setState(132);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LET:
			case CONST:
			case BREAK:
			case RETURN:
			case THIS:
			case PRINT:
			case INPUT:
			case PRIMTYPE:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(118);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,6,_ctx) ) {
				case 1:
					{
					setState(111);
					varConstDecl();
					}
					break;
				case 2:
					{
					setState(112);
					assignStat();
					}
					break;
				case 3:
					{
					setState(113);
					funcCall();
					}
					break;
				case 4:
					{
					setState(114);
					returnStat();
					}
					break;
				case 5:
					{
					setState(115);
					breakStat();
					}
					break;
				case 6:
					{
					setState(116);
					methodCall();
					}
					break;
				case 7:
					{
					setState(117);
					thisMethodCall();
					}
					break;
				}
				setState(120);
				lineSep();
				}
				break;
			case IF:
			case FOR:
			case WHILE:
			case FUNCTION:
			case CLASS:
				enterOuterAlt(_localctx, 2);
				{
				setState(127);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case CLASS:
					{
					setState(122);
					classDecl();
					}
					break;
				case FUNCTION:
					{
					setState(123);
					funcDecl();
					}
					break;
				case IF:
					{
					setState(124);
					ifStat();
					}
					break;
				case FOR:
					{
					setState(125);
					forStat();
					}
					break;
				case WHILE:
					{
					setState(126);
					whileStat();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(130);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==T__0 || _la==NL) {
					{
					setState(129);
					lineSep();
					}
				}

				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FinalStatContext extends ParserRuleContext {
		public VarConstDeclContext varConstDecl() {
			return getRuleContext(VarConstDeclContext.class,0);
		}
		public AssignStatContext assignStat() {
			return getRuleContext(AssignStatContext.class,0);
		}
		public FuncCallContext funcCall() {
			return getRuleContext(FuncCallContext.class,0);
		}
		public ReturnStatContext returnStat() {
			return getRuleContext(ReturnStatContext.class,0);
		}
		public BreakStatContext breakStat() {
			return getRuleContext(BreakStatContext.class,0);
		}
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public ThisMethodCallContext thisMethodCall() {
			return getRuleContext(ThisMethodCallContext.class,0);
		}
		public ClassDeclContext classDecl() {
			return getRuleContext(ClassDeclContext.class,0);
		}
		public FuncDeclContext funcDecl() {
			return getRuleContext(FuncDeclContext.class,0);
		}
		public IfStatContext ifStat() {
			return getRuleContext(IfStatContext.class,0);
		}
		public ForStatContext forStat() {
			return getRuleContext(ForStatContext.class,0);
		}
		public WhileStatContext whileStat() {
			return getRuleContext(WhileStatContext.class,0);
		}
		public LineSepContext lineSep() {
			return getRuleContext(LineSepContext.class,0);
		}
		public FinalStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_finalStat; }
	}

	public final FinalStatContext finalStat() throws RecognitionException {
		FinalStatContext _localctx = new FinalStatContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_finalStat);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(146);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				{
				setState(134);
				varConstDecl();
				}
				break;
			case 2:
				{
				setState(135);
				assignStat();
				}
				break;
			case 3:
				{
				setState(136);
				funcCall();
				}
				break;
			case 4:
				{
				setState(137);
				returnStat();
				}
				break;
			case 5:
				{
				setState(138);
				breakStat();
				}
				break;
			case 6:
				{
				setState(139);
				methodCall();
				}
				break;
			case 7:
				{
				setState(140);
				thisMethodCall();
				}
				break;
			case 8:
				{
				setState(141);
				classDecl();
				}
				break;
			case 9:
				{
				setState(142);
				funcDecl();
				}
				break;
			case 10:
				{
				setState(143);
				ifStat();
				}
				break;
			case 11:
				{
				setState(144);
				forStat();
				}
				break;
			case 12:
				{
				setState(145);
				whileStat();
				}
				break;
			}
			setState(149);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__0 || _la==NL) {
				{
				setState(148);
				lineSep();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VecShapeContext extends ParserRuleContext {
		public List<TerminalNode> INT() { return getTokens(LiteScriptParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(LiteScriptParser.INT, i);
		}
		public VecShapeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vecShape; }
	}

	public final VecShapeContext vecShape() throws RecognitionException {
		VecShapeContext _localctx = new VecShapeContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_vecShape);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(154); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(151);
				match(T__1);
				setState(152);
				match(INT);
				setState(153);
				match(T__2);
				}
				}
				setState(156); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==T__1 );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public TerminalNode PRIMTYPE() { return getToken(LiteScriptParser.PRIMTYPE, 0); }
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public VecShapeContext vecShape() {
			return getRuleContext(VecShapeContext.class,0);
		}
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(158);
			_la = _input.LA(1);
			if ( !(_la==PRIMTYPE || _la==ID) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(160);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__1) {
				{
				setState(159);
				vecShape();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarConstDeclContext extends ParserRuleContext {
		public VarConstDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varConstDecl; }
	 
		public VarConstDeclContext() { }
		public void copyFrom(VarConstDeclContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarListDeclContext extends VarConstDeclContext {
		public TerminalNode LET() { return getToken(LiteScriptParser.LET, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<TerminalNode> ID() { return getTokens(LiteScriptParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(LiteScriptParser.ID, i);
		}
		public VarListDeclContext(VarConstDeclContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConstDeclContext extends VarConstDeclContext {
		public TerminalNode CONST() { return getToken(LiteScriptParser.CONST, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public TerminalNode ASSIGNOP() { return getToken(LiteScriptParser.ASSIGNOP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public ConstDeclContext(VarConstDeclContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarDeclContext extends VarConstDeclContext {
		public TerminalNode LET() { return getToken(LiteScriptParser.LET, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public TerminalNode ASSIGNOP() { return getToken(LiteScriptParser.ASSIGNOP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public VarDeclContext(VarConstDeclContext ctx) { copyFrom(ctx); }
	}

	public final VarConstDeclContext varConstDecl() throws RecognitionException {
		VarConstDeclContext _localctx = new VarConstDeclContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_varConstDecl);
		int _la;
		try {
			setState(185);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				_localctx = new VarDeclContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(162);
				match(LET);
				setState(163);
				type();
				setState(164);
				match(ID);
				setState(167);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ASSIGNOP) {
					{
					setState(165);
					match(ASSIGNOP);
					setState(166);
					expr(0);
					}
				}

				}
				break;
			case 2:
				_localctx = new VarListDeclContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(169);
				match(LET);
				setState(170);
				type();
				setState(171);
				match(ID);
				setState(176);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__3) {
					{
					{
					setState(172);
					match(T__3);
					setState(173);
					match(ID);
					}
					}
					setState(178);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 3:
				_localctx = new ConstDeclContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(179);
				match(CONST);
				setState(180);
				type();
				setState(181);
				match(ID);
				setState(182);
				match(ASSIGNOP);
				setState(183);
				expr(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarConstAccessContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public VecAccessContext vecAccess() {
			return getRuleContext(VecAccessContext.class,0);
		}
		public VarConstAccessContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varConstAccess; }
	}

	public final VarConstAccessContext varConstAccess() throws RecognitionException {
		VarConstAccessContext _localctx = new VarConstAccessContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_varConstAccess);
		try {
			setState(189);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(187);
				match(ID);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(188);
				vecAccess();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VecAccessContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public List<VecIndexContext> vecIndex() {
			return getRuleContexts(VecIndexContext.class);
		}
		public VecIndexContext vecIndex(int i) {
			return getRuleContext(VecIndexContext.class,i);
		}
		public VecAccessContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vecAccess; }
	}

	public final VecAccessContext vecAccess() throws RecognitionException {
		VecAccessContext _localctx = new VecAccessContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_vecAccess);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(191);
			match(ID);
			setState(196); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(192);
					match(T__1);
					setState(193);
					vecIndex();
					setState(194);
					match(T__2);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(198); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,18,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VecIndexContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(LiteScriptParser.INT, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public VecIndexContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vecIndex; }
	}

	public final VecIndexContext vecIndex() throws RecognitionException {
		VecIndexContext _localctx = new VecIndexContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_vecIndex);
		try {
			setState(202);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(200);
				match(INT);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(201);
				expr(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(LiteScriptParser.CLASS, 0); }
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public ClassConstructorContext classConstructor() {
			return getRuleContext(ClassConstructorContext.class,0);
		}
		public TerminalNode NL() { return getToken(LiteScriptParser.NL, 0); }
		public List<ClassAttrContext> classAttr() {
			return getRuleContexts(ClassAttrContext.class);
		}
		public ClassAttrContext classAttr(int i) {
			return getRuleContext(ClassAttrContext.class,i);
		}
		public List<ClassMethodContext> classMethod() {
			return getRuleContexts(ClassMethodContext.class);
		}
		public ClassMethodContext classMethod(int i) {
			return getRuleContext(ClassMethodContext.class,i);
		}
		public ClassDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classDecl; }
	}

	public final ClassDeclContext classDecl() throws RecognitionException {
		ClassDeclContext _localctx = new ClassDeclContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_classDecl);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(204);
			match(CLASS);
			setState(205);
			match(ID);
			setState(206);
			match(T__4);
			setState(208);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==NL) {
				{
				setState(207);
				match(NL);
				}
			}

			setState(211); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(210);
					classAttr();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(213); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			setState(215);
			classConstructor();
			setState(219);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4395630592L) != 0)) {
				{
				{
				setState(216);
				classMethod();
				}
				}
				setState(221);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(222);
			match(T__5);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassAttrContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public LineSepContext lineSep() {
			return getRuleContext(LineSepContext.class,0);
		}
		public ClassAttrContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classAttr; }
	}

	public final ClassAttrContext classAttr() throws RecognitionException {
		ClassAttrContext _localctx = new ClassAttrContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_classAttr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(224);
			type();
			setState(225);
			match(ID);
			setState(226);
			lineSep();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassConstructorContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public TerminalNode CONSTRUCTOR() { return getToken(LiteScriptParser.CONSTRUCTOR, 0); }
		public StatBlockContext statBlock() {
			return getRuleContext(StatBlockContext.class,0);
		}
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public LineSepContext lineSep() {
			return getRuleContext(LineSepContext.class,0);
		}
		public ClassConstructorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classConstructor; }
	}

	public final ClassConstructorContext classConstructor() throws RecognitionException {
		ClassConstructorContext _localctx = new ClassConstructorContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_classConstructor);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(228);
			match(ID);
			setState(229);
			match(CONSTRUCTOR);
			setState(230);
			match(T__6);
			setState(232);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIMTYPE || _la==ID) {
				{
				setState(231);
				paramList();
				}
			}

			setState(234);
			match(T__7);
			setState(235);
			match(T__4);
			setState(236);
			statBlock();
			setState(237);
			match(T__5);
			setState(239);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__0 || _la==NL) {
				{
				setState(238);
				lineSep();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassMethodContext extends ParserRuleContext {
		public FuncTypeContext funcType() {
			return getRuleContext(FuncTypeContext.class,0);
		}
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public StatBlockContext statBlock() {
			return getRuleContext(StatBlockContext.class,0);
		}
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public LineSepContext lineSep() {
			return getRuleContext(LineSepContext.class,0);
		}
		public ClassMethodContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classMethod; }
	}

	public final ClassMethodContext classMethod() throws RecognitionException {
		ClassMethodContext _localctx = new ClassMethodContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_classMethod);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(241);
			funcType();
			setState(242);
			match(ID);
			setState(243);
			match(T__6);
			setState(245);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIMTYPE || _la==ID) {
				{
				setState(244);
				paramList();
				}
			}

			setState(247);
			match(T__7);
			setState(248);
			match(T__4);
			setState(249);
			statBlock();
			setState(250);
			match(T__5);
			setState(252);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__0 || _la==NL) {
				{
				setState(251);
				lineSep();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttrAccessContext extends ParserRuleContext {
		public List<VarConstAccessContext> varConstAccess() {
			return getRuleContexts(VarConstAccessContext.class);
		}
		public VarConstAccessContext varConstAccess(int i) {
			return getRuleContext(VarConstAccessContext.class,i);
		}
		public AttrAccessContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attrAccess; }
	}

	public final AttrAccessContext attrAccess() throws RecognitionException {
		AttrAccessContext _localctx = new AttrAccessContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_attrAccess);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(254);
			varConstAccess();
			setState(257); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(255);
					match(T__8);
					setState(256);
					varConstAccess();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(259); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,27,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodCallContext extends ParserRuleContext {
		public AttrAccessContext attrAccess() {
			return getRuleContext(AttrAccessContext.class,0);
		}
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public MethodCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodCall; }
	}

	public final MethodCallContext methodCall() throws RecognitionException {
		MethodCallContext _localctx = new MethodCallContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_methodCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(261);
			attrAccess();
			setState(262);
			match(T__6);
			setState(264);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68646080640L) != 0)) {
				{
				setState(263);
				argList();
				}
			}

			setState(266);
			match(T__7);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ThisAttrAccessContext extends ParserRuleContext {
		public TerminalNode THIS() { return getToken(LiteScriptParser.THIS, 0); }
		public List<VarConstAccessContext> varConstAccess() {
			return getRuleContexts(VarConstAccessContext.class);
		}
		public VarConstAccessContext varConstAccess(int i) {
			return getRuleContext(VarConstAccessContext.class,i);
		}
		public ThisAttrAccessContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_thisAttrAccess; }
	}

	public final ThisAttrAccessContext thisAttrAccess() throws RecognitionException {
		ThisAttrAccessContext _localctx = new ThisAttrAccessContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_thisAttrAccess);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(268);
			match(THIS);
			setState(271); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(269);
					match(T__8);
					setState(270);
					varConstAccess();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(273); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,29,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ThisMethodCallContext extends ParserRuleContext {
		public ThisAttrAccessContext thisAttrAccess() {
			return getRuleContext(ThisAttrAccessContext.class,0);
		}
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public ThisMethodCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_thisMethodCall; }
	}

	public final ThisMethodCallContext thisMethodCall() throws RecognitionException {
		ThisMethodCallContext _localctx = new ThisMethodCallContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_thisMethodCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(275);
			thisAttrAccess();
			setState(276);
			match(T__6);
			setState(278);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68646080640L) != 0)) {
				{
				setState(277);
				argList();
				}
			}

			setState(280);
			match(T__7);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NewObjectContext extends ParserRuleContext {
		public TerminalNode NEW() { return getToken(LiteScriptParser.NEW, 0); }
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public NewObjectContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_newObject; }
	}

	public final NewObjectContext newObject() throws RecognitionException {
		NewObjectContext _localctx = new NewObjectContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_newObject);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(282);
			match(NEW);
			setState(283);
			match(ID);
			setState(284);
			match(T__6);
			setState(286);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68646080640L) != 0)) {
				{
				setState(285);
				argList();
				}
			}

			setState(288);
			match(T__7);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FuncDeclContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(LiteScriptParser.FUNCTION, 0); }
		public FuncTypeContext funcType() {
			return getRuleContext(FuncTypeContext.class,0);
		}
		public StatBlockContext statBlock() {
			return getRuleContext(StatBlockContext.class,0);
		}
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public ParamListContext paramList() {
			return getRuleContext(ParamListContext.class,0);
		}
		public FuncDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcDecl; }
	}

	public final FuncDeclContext funcDecl() throws RecognitionException {
		FuncDeclContext _localctx = new FuncDeclContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_funcDecl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(290);
			match(FUNCTION);
			setState(291);
			funcType();
			{
			setState(292);
			match(ID);
			}
			setState(293);
			match(T__6);
			setState(295);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==PRIMTYPE || _la==ID) {
				{
				setState(294);
				paramList();
				}
			}

			setState(297);
			match(T__7);
			setState(298);
			match(T__4);
			setState(299);
			statBlock();
			setState(300);
			match(T__5);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FuncTypeContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public TerminalNode VOID() { return getToken(LiteScriptParser.VOID, 0); }
		public FuncTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcType; }
	}

	public final FuncTypeContext funcType() throws RecognitionException {
		FuncTypeContext _localctx = new FuncTypeContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_funcType);
		try {
			setState(304);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PRIMTYPE:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(302);
				type();
				}
				break;
			case VOID:
				enterOuterAlt(_localctx, 2);
				{
				setState(303);
				match(VOID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParamListContext extends ParserRuleContext {
		public List<TypeContext> type() {
			return getRuleContexts(TypeContext.class);
		}
		public TypeContext type(int i) {
			return getRuleContext(TypeContext.class,i);
		}
		public List<TerminalNode> ID() { return getTokens(LiteScriptParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(LiteScriptParser.ID, i);
		}
		public ParamListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paramList; }
	}

	public final ParamListContext paramList() throws RecognitionException {
		ParamListContext _localctx = new ParamListContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_paramList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(306);
			type();
			setState(307);
			match(ID);
			setState(314);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__3) {
				{
				{
				setState(308);
				match(T__3);
				setState(309);
				type();
				setState(310);
				match(ID);
				}
				}
				setState(316);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(LiteScriptParser.RETURN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public ReturnStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStat; }
	}

	public final ReturnStatContext returnStat() throws RecognitionException {
		ReturnStatContext _localctx = new ReturnStatContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_returnStat);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(317);
			match(RETURN);
			setState(319);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68646080640L) != 0)) {
				{
				setState(318);
				expr(0);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FuncCallContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public ArgListContext argList() {
			return getRuleContext(ArgListContext.class,0);
		}
		public PrintStatContext printStat() {
			return getRuleContext(PrintStatContext.class,0);
		}
		public InputStatContext inputStat() {
			return getRuleContext(InputStatContext.class,0);
		}
		public CastStatContext castStat() {
			return getRuleContext(CastStatContext.class,0);
		}
		public FuncCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcCall; }
	}

	public final FuncCallContext funcCall() throws RecognitionException {
		FuncCallContext _localctx = new FuncCallContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_funcCall);
		int _la;
		try {
			setState(330);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(321);
				match(ID);
				setState(322);
				match(T__6);
				setState(324);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68646080640L) != 0)) {
					{
					setState(323);
					argList();
					}
				}

				setState(326);
				match(T__7);
				}
				break;
			case PRINT:
				enterOuterAlt(_localctx, 2);
				{
				setState(327);
				printStat();
				}
				break;
			case INPUT:
				enterOuterAlt(_localctx, 3);
				{
				setState(328);
				inputStat();
				}
				break;
			case PRIMTYPE:
				enterOuterAlt(_localctx, 4);
				{
				setState(329);
				castStat();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgListContext extends ParserRuleContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public ArgListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argList; }
	}

	public final ArgListContext argList() throws RecognitionException {
		ArgListContext _localctx = new ArgListContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_argList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(332);
			expr(0);
			setState(337);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__3) {
				{
				{
				setState(333);
				match(T__3);
				setState(334);
				expr(0);
				}
				}
				setState(339);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignStatContext extends ParserRuleContext {
		public AssignStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignStat; }
	 
		public AssignStatContext() { }
		public void copyFrom(AssignStatContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisAttrAssignContext extends AssignStatContext {
		public ThisAttrAccessContext thisAttrAccess() {
			return getRuleContext(ThisAttrAccessContext.class,0);
		}
		public TerminalNode ASSIGNOP() { return getToken(LiteScriptParser.ASSIGNOP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public ThisAttrAssignContext(AssignStatContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AttrAssignContext extends AssignStatContext {
		public AttrAccessContext attrAccess() {
			return getRuleContext(AttrAccessContext.class,0);
		}
		public TerminalNode ASSIGNOP() { return getToken(LiteScriptParser.ASSIGNOP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public AttrAssignContext(AssignStatContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarAssignContext extends AssignStatContext {
		public VarConstAccessContext varConstAccess() {
			return getRuleContext(VarConstAccessContext.class,0);
		}
		public TerminalNode ASSIGNOP() { return getToken(LiteScriptParser.ASSIGNOP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public VarAssignContext(AssignStatContext ctx) { copyFrom(ctx); }
	}

	public final AssignStatContext assignStat() throws RecognitionException {
		AssignStatContext _localctx = new AssignStatContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_assignStat);
		try {
			setState(352);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,39,_ctx) ) {
			case 1:
				_localctx = new VarAssignContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(340);
				varConstAccess();
				setState(341);
				match(ASSIGNOP);
				setState(342);
				expr(0);
				}
				break;
			case 2:
				_localctx = new AttrAssignContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(344);
				attrAccess();
				setState(345);
				match(ASSIGNOP);
				setState(346);
				expr(0);
				}
				break;
			case 3:
				_localctx = new ThisAttrAssignContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(348);
				thisAttrAccess();
				setState(349);
				match(ASSIGNOP);
				setState(350);
				expr(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatContext extends ParserRuleContext {
		public List<TerminalNode> IF() { return getTokens(LiteScriptParser.IF); }
		public TerminalNode IF(int i) {
			return getToken(LiteScriptParser.IF, i);
		}
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<StatBlockContext> statBlock() {
			return getRuleContexts(StatBlockContext.class);
		}
		public StatBlockContext statBlock(int i) {
			return getRuleContext(StatBlockContext.class,i);
		}
		public List<TerminalNode> NL() { return getTokens(LiteScriptParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(LiteScriptParser.NL, i);
		}
		public List<TerminalNode> ELSE() { return getTokens(LiteScriptParser.ELSE); }
		public TerminalNode ELSE(int i) {
			return getToken(LiteScriptParser.ELSE, i);
		}
		public IfStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStat; }
	}

	public final IfStatContext ifStat() throws RecognitionException {
		IfStatContext _localctx = new IfStatContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_ifStat);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(354);
			match(IF);
			setState(355);
			match(T__6);
			setState(356);
			expr(0);
			setState(357);
			match(T__7);
			setState(358);
			match(T__4);
			setState(359);
			statBlock();
			setState(360);
			match(T__5);
			setState(364);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,40,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(361);
					match(NL);
					}
					} 
				}
				setState(366);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,40,_ctx);
			}
			setState(383);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,42,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(367);
					match(ELSE);
					setState(368);
					match(IF);
					setState(369);
					match(T__6);
					setState(370);
					expr(0);
					setState(371);
					match(T__7);
					setState(372);
					match(T__4);
					setState(373);
					statBlock();
					setState(374);
					match(T__5);
					setState(378);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,41,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(375);
							match(NL);
							}
							} 
						}
						setState(380);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,41,_ctx);
					}
					}
					} 
				}
				setState(385);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,42,_ctx);
			}
			setState(391);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(386);
				match(ELSE);
				setState(387);
				match(T__4);
				setState(388);
				statBlock();
				setState(389);
				match(T__5);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForStatContext extends ParserRuleContext {
		public TerminalNode FOR() { return getToken(LiteScriptParser.FOR, 0); }
		public StatBlockContext statBlock() {
			return getRuleContext(StatBlockContext.class,0);
		}
		public ForLeftStatContext forLeftStat() {
			return getRuleContext(ForLeftStatContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public ForRightStatContext forRightStat() {
			return getRuleContext(ForRightStatContext.class,0);
		}
		public ForStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStat; }
	}

	public final ForStatContext forStat() throws RecognitionException {
		ForStatContext _localctx = new ForStatContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_forStat);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(393);
			match(FOR);
			setState(394);
			match(T__6);
			setState(396);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68646083712L) != 0)) {
				{
				setState(395);
				forLeftStat();
				}
			}

			setState(398);
			match(T__0);
			setState(400);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68646080640L) != 0)) {
				{
				setState(399);
				expr(0);
				}
			}

			setState(402);
			match(T__0);
			setState(404);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 68646080640L) != 0)) {
				{
				setState(403);
				forRightStat();
				}
			}

			setState(406);
			match(T__7);
			setState(407);
			match(T__4);
			setState(408);
			statBlock();
			setState(409);
			match(T__5);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForLeftStatContext extends ParserRuleContext {
		public VarConstDeclContext varConstDecl() {
			return getRuleContext(VarConstDeclContext.class,0);
		}
		public AssignStatContext assignStat() {
			return getRuleContext(AssignStatContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public ForLeftStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forLeftStat; }
	}

	public final ForLeftStatContext forLeftStat() throws RecognitionException {
		ForLeftStatContext _localctx = new ForLeftStatContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_forLeftStat);
		try {
			setState(414);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,47,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(411);
				varConstDecl();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(412);
				assignStat();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(413);
				expr(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForRightStatContext extends ParserRuleContext {
		public AssignStatContext assignStat() {
			return getRuleContext(AssignStatContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public ForRightStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forRightStat; }
	}

	public final ForRightStatContext forRightStat() throws RecognitionException {
		ForRightStatContext _localctx = new ForRightStatContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_forRightStat);
		try {
			setState(418);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,48,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(416);
				assignStat();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(417);
				expr(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileStatContext extends ParserRuleContext {
		public TerminalNode WHILE() { return getToken(LiteScriptParser.WHILE, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public StatBlockContext statBlock() {
			return getRuleContext(StatBlockContext.class,0);
		}
		public WhileStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStat; }
	}

	public final WhileStatContext whileStat() throws RecognitionException {
		WhileStatContext _localctx = new WhileStatContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_whileStat);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(420);
			match(WHILE);
			setState(421);
			match(T__6);
			setState(422);
			expr(0);
			setState(423);
			match(T__7);
			setState(424);
			match(T__4);
			setState(425);
			statBlock();
			setState(426);
			match(T__5);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BreakStatContext extends ParserRuleContext {
		public TerminalNode BREAK() { return getToken(LiteScriptParser.BREAK, 0); }
		public BreakStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_breakStat; }
	}

	public final BreakStatContext breakStat() throws RecognitionException {
		BreakStatContext _localctx = new BreakStatContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_breakStat);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(428);
			match(BREAK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrintStatContext extends ParserRuleContext {
		public TerminalNode PRINT() { return getToken(LiteScriptParser.PRINT, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public PrintStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_printStat; }
	}

	public final PrintStatContext printStat() throws RecognitionException {
		PrintStatContext _localctx = new PrintStatContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_printStat);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(430);
			match(PRINT);
			setState(431);
			match(T__6);
			setState(432);
			expr(0);
			setState(437);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__3) {
				{
				{
				setState(433);
				match(T__3);
				setState(434);
				expr(0);
				}
				}
				setState(439);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(440);
			match(T__7);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InputStatContext extends ParserRuleContext {
		public TerminalNode INPUT() { return getToken(LiteScriptParser.INPUT, 0); }
		public List<TerminalNode> ID() { return getTokens(LiteScriptParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(LiteScriptParser.ID, i);
		}
		public InputStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_inputStat; }
	}

	public final InputStatContext inputStat() throws RecognitionException {
		InputStatContext _localctx = new InputStatContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_inputStat);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(442);
			match(INPUT);
			setState(443);
			match(T__6);
			setState(444);
			match(ID);
			setState(449);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__3) {
				{
				{
				setState(445);
				match(T__3);
				setState(446);
				match(ID);
				}
				}
				setState(451);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(452);
			match(T__7);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CastStatContext extends ParserRuleContext {
		public TerminalNode PRIMTYPE() { return getToken(LiteScriptParser.PRIMTYPE, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public CastStatContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_castStat; }
	}

	public final CastStatContext castStat() throws RecognitionException {
		CastStatContext _localctx = new CastStatContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_castStat);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(454);
			match(PRIMTYPE);
			setState(455);
			match(T__6);
			setState(456);
			expr(0);
			setState(457);
			match(T__7);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprContext extends ParserRuleContext {
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
	 
		public ExprContext() { }
		public void copyFrom(ExprContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StrExprContext extends ExprContext {
		public TerminalNode STR() { return getToken(LiteScriptParser.STR, 0); }
		public StrExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NewExprContext extends ExprContext {
		public NewObjectContext newObject() {
			return getRuleContext(NewObjectContext.class,0);
		}
		public NewExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IncOpExprContext extends ExprContext {
		public TerminalNode INCOP() { return getToken(LiteScriptParser.INCOP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public IncOpExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IntExprContext extends ExprContext {
		public TerminalNode INT() { return getToken(LiteScriptParser.INT, 0); }
		public IntExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FuncExprContext extends ExprContext {
		public FuncCallContext funcCall() {
			return getRuleContext(FuncCallContext.class,0);
		}
		public FuncExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NullExprContext extends ExprContext {
		public TerminalNode NULL() { return getToken(LiteScriptParser.NULL, 0); }
		public NullExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RelOpExprContext extends ExprContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode RELOP() { return getToken(LiteScriptParser.RELOP, 0); }
		public RelOpExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class RealExprContext extends ExprContext {
		public TerminalNode REAL() { return getToken(LiteScriptParser.REAL, 0); }
		public RealExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VarConstExprContext extends ExprContext {
		public VarConstAccessContext varConstAccess() {
			return getRuleContext(VarConstAccessContext.class,0);
		}
		public VarConstExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ParensExprContext extends ExprContext {
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public ParensExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LogicOpExprContext extends ExprContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode LOGICOP() { return getToken(LiteScriptParser.LOGICOP, 0); }
		public LogicOpExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UnaryOpExprContext extends ExprContext {
		public TerminalNode ADDOP() { return getToken(LiteScriptParser.ADDOP, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public UnaryOpExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisMethodExprContext extends ExprContext {
		public ThisMethodCallContext thisMethodCall() {
			return getRuleContext(ThisMethodCallContext.class,0);
		}
		public ThisMethodExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MulOpExprContext extends ExprContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode MULOP() { return getToken(LiteScriptParser.MULOP, 0); }
		public MulOpExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpOpExprContext extends ExprContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> EXP() { return getTokens(LiteScriptParser.EXP); }
		public TerminalNode EXP(int i) {
			return getToken(LiteScriptParser.EXP, i);
		}
		public ExpOpExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class MethodExprContext extends ExprContext {
		public MethodCallContext methodCall() {
			return getRuleContext(MethodCallContext.class,0);
		}
		public MethodExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AttrExprContext extends ExprContext {
		public AttrAccessContext attrAccess() {
			return getRuleContext(AttrAccessContext.class,0);
		}
		public AttrExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThisAttrExprContext extends ExprContext {
		public ThisAttrAccessContext thisAttrAccess() {
			return getRuleContext(ThisAttrAccessContext.class,0);
		}
		public ThisAttrExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AddOpExprContext extends ExprContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode ADDOP() { return getToken(LiteScriptParser.ADDOP, 0); }
		public AddOpExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BoolExprContext extends ExprContext {
		public TerminalNode BOOL() { return getToken(LiteScriptParser.BOOL, 0); }
		public BoolExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NotOpExprContext extends ExprContext {
		public TerminalNode NOT() { return getToken(LiteScriptParser.NOT, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public NotOpExprContext(ExprContext ctx) { copyFrom(ctx); }
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdExprContext extends ExprContext {
		public TerminalNode ID() { return getToken(LiteScriptParser.ID, 0); }
		public IdExprContext(ExprContext ctx) { copyFrom(ctx); }
	}

	public final ExprContext expr() throws RecognitionException {
		return expr(0);
	}

	private ExprContext expr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExprContext _localctx = new ExprContext(_ctx, _parentState);
		ExprContext _prevctx = _localctx;
		int _startState = 72;
		enterRecursionRule(_localctx, 72, RULE_expr, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(483);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,51,_ctx) ) {
			case 1:
				{
				_localctx = new NotOpExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;

				setState(460);
				match(NOT);
				setState(461);
				expr(22);
				}
				break;
			case 2:
				{
				_localctx = new UnaryOpExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(462);
				match(ADDOP);
				setState(463);
				expr(21);
				}
				break;
			case 3:
				{
				_localctx = new IncOpExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(464);
				match(INCOP);
				setState(465);
				expr(20);
				}
				break;
			case 4:
				{
				_localctx = new IntExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(466);
				match(INT);
				}
				break;
			case 5:
				{
				_localctx = new RealExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(467);
				match(REAL);
				}
				break;
			case 6:
				{
				_localctx = new BoolExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(468);
				match(BOOL);
				}
				break;
			case 7:
				{
				_localctx = new StrExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(469);
				match(STR);
				}
				break;
			case 8:
				{
				_localctx = new IdExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(470);
				match(ID);
				}
				break;
			case 9:
				{
				_localctx = new NullExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(471);
				match(NULL);
				}
				break;
			case 10:
				{
				_localctx = new VarConstExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(472);
				varConstAccess();
				}
				break;
			case 11:
				{
				_localctx = new AttrExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(473);
				attrAccess();
				}
				break;
			case 12:
				{
				_localctx = new MethodExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(474);
				methodCall();
				}
				break;
			case 13:
				{
				_localctx = new ThisAttrExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(475);
				thisAttrAccess();
				}
				break;
			case 14:
				{
				_localctx = new NewExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(476);
				newObject();
				}
				break;
			case 15:
				{
				_localctx = new ThisMethodExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(477);
				thisMethodCall();
				}
				break;
			case 16:
				{
				_localctx = new FuncExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(478);
				funcCall();
				}
				break;
			case 17:
				{
				_localctx = new ParensExprContext(_localctx);
				_ctx = _localctx;
				_prevctx = _localctx;
				setState(479);
				match(T__6);
				setState(480);
				expr(0);
				setState(481);
				match(T__7);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(506);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,54,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(504);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,53,_ctx) ) {
					case 1:
						{
						_localctx = new MulOpExprContext(new ExprContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(485);
						if (!(precpred(_ctx, 18))) throw new FailedPredicateException(this, "precpred(_ctx, 18)");
						setState(486);
						match(MULOP);
						setState(487);
						expr(19);
						}
						break;
					case 2:
						{
						_localctx = new AddOpExprContext(new ExprContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(488);
						if (!(precpred(_ctx, 17))) throw new FailedPredicateException(this, "precpred(_ctx, 17)");
						setState(489);
						match(ADDOP);
						setState(490);
						expr(18);
						}
						break;
					case 3:
						{
						_localctx = new RelOpExprContext(new ExprContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(491);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(492);
						match(RELOP);
						setState(493);
						expr(17);
						}
						break;
					case 4:
						{
						_localctx = new LogicOpExprContext(new ExprContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(494);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(495);
						match(LOGICOP);
						setState(496);
						expr(16);
						}
						break;
					case 5:
						{
						_localctx = new ExpOpExprContext(new ExprContext(_parentctx, _parentState));
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(497);
						if (!(precpred(_ctx, 19))) throw new FailedPredicateException(this, "precpred(_ctx, 19)");
						setState(500); 
						_errHandler.sync(this);
						_alt = 1;
						do {
							switch (_alt) {
							case 1:
								{
								{
								setState(498);
								match(EXP);
								setState(499);
								expr(0);
								}
								}
								break;
							default:
								throw new NoViableAltException(this);
							}
							setState(502); 
							_errHandler.sync(this);
							_alt = getInterpreter().adaptivePredict(_input,52,_ctx);
						} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
						}
						break;
					}
					} 
				}
				setState(508);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,54,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 36:
			return expr_sempred((ExprContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expr_sempred(ExprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 18);
		case 1:
			return precpred(_ctx, 17);
		case 2:
			return precpred(_ctx, 16);
		case 3:
			return precpred(_ctx, 15);
		case 4:
			return precpred(_ctx, 19);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001+\u01fe\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0005\u0001O\b\u0001\n\u0001\f\u0001R\t\u0001\u0001\u0001\u0001\u0001"+
		"\u0005\u0001V\b\u0001\n\u0001\f\u0001Y\t\u0001\u0001\u0001\u0004\u0001"+
		"\\\b\u0001\u000b\u0001\f\u0001]\u0003\u0001`\b\u0001\u0001\u0002\u0005"+
		"\u0002c\b\u0002\n\u0002\f\u0002f\t\u0002\u0001\u0002\u0005\u0002i\b\u0002"+
		"\n\u0002\f\u0002l\t\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003"+
		"w\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0003\u0003\u0080\b\u0003\u0001\u0003\u0003\u0003"+
		"\u0083\b\u0003\u0003\u0003\u0085\b\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u0093\b\u0004\u0001"+
		"\u0004\u0003\u0004\u0096\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0004"+
		"\u0005\u009b\b\u0005\u000b\u0005\f\u0005\u009c\u0001\u0006\u0001\u0006"+
		"\u0003\u0006\u00a1\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0003\u0007\u00a8\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0005\u0007\u00af\b\u0007\n\u0007\f\u0007\u00b2"+
		"\t\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0003\u0007\u00ba\b\u0007\u0001\b\u0001\b\u0003\b\u00be\b\b\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0004\t\u00c5\b\t\u000b\t\f\t\u00c6"+
		"\u0001\n\u0001\n\u0003\n\u00cb\b\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0003\u000b\u00d1\b\u000b\u0001\u000b\u0004\u000b\u00d4\b"+
		"\u000b\u000b\u000b\f\u000b\u00d5\u0001\u000b\u0001\u000b\u0005\u000b\u00da"+
		"\b\u000b\n\u000b\f\u000b\u00dd\t\u000b\u0001\u000b\u0001\u000b\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u00e9"+
		"\b\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u00f0\b\r\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00f6\b\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00fd\b\u000e"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0004\u000f\u0102\b\u000f\u000b\u000f"+
		"\f\u000f\u0103\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u0109\b"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0004"+
		"\u0011\u0110\b\u0011\u000b\u0011\f\u0011\u0111\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0003\u0012\u0117\b\u0012\u0001\u0012\u0001\u0012\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u011f\b\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0003\u0014\u0128\b\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0015\u0001\u0015\u0003\u0015\u0131\b\u0015\u0001\u0016"+
		"\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0005\u0016"+
		"\u0139\b\u0016\n\u0016\f\u0016\u013c\t\u0016\u0001\u0017\u0001\u0017\u0003"+
		"\u0017\u0140\b\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u0145"+
		"\b\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u014b"+
		"\b\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0005\u0019\u0150\b\u0019"+
		"\n\u0019\f\u0019\u0153\t\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0001\u001a\u0003\u001a\u0161\b\u001a\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0005\u001b\u016b\b\u001b\n\u001b\f\u001b\u016e\t\u001b\u0001\u001b"+
		"\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b"+
		"\u0001\u001b\u0001\u001b\u0005\u001b\u0179\b\u001b\n\u001b\f\u001b\u017c"+
		"\t\u001b\u0005\u001b\u017e\b\u001b\n\u001b\f\u001b\u0181\t\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0003\u001b\u0188"+
		"\b\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u018d\b\u001c"+
		"\u0001\u001c\u0001\u001c\u0003\u001c\u0191\b\u001c\u0001\u001c\u0001\u001c"+
		"\u0003\u001c\u0195\b\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0003\u001d\u019f\b\u001d"+
		"\u0001\u001e\u0001\u001e\u0003\u001e\u01a3\b\u001e\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0001 \u0001 \u0001!\u0001!\u0001!\u0001!\u0001!\u0005!\u01b4\b!\n!\f"+
		"!\u01b7\t!\u0001!\u0001!\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0005"+
		"\"\u01c0\b\"\n\"\f\"\u01c3\t\"\u0001\"\u0001\"\u0001#\u0001#\u0001#\u0001"+
		"#\u0001#\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0001$\u0001$\u0003$\u01e4\b$\u0001$\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001"+
		"$\u0001$\u0001$\u0004$\u01f5\b$\u000b$\f$\u01f6\u0005$\u01f9\b$\n$\f$"+
		"\u01fc\t$\u0001$\u0000\u0001H%\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010"+
		"\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDFH\u0000"+
		"\u0001\u0002\u0000\u0019\u0019  \u0238\u0000J\u0001\u0000\u0000\u0000"+
		"\u0002_\u0001\u0000\u0000\u0000\u0004d\u0001\u0000\u0000\u0000\u0006\u0084"+
		"\u0001\u0000\u0000\u0000\b\u0092\u0001\u0000\u0000\u0000\n\u009a\u0001"+
		"\u0000\u0000\u0000\f\u009e\u0001\u0000\u0000\u0000\u000e\u00b9\u0001\u0000"+
		"\u0000\u0000\u0010\u00bd\u0001\u0000\u0000\u0000\u0012\u00bf\u0001\u0000"+
		"\u0000\u0000\u0014\u00ca\u0001\u0000\u0000\u0000\u0016\u00cc\u0001\u0000"+
		"\u0000\u0000\u0018\u00e0\u0001\u0000\u0000\u0000\u001a\u00e4\u0001\u0000"+
		"\u0000\u0000\u001c\u00f1\u0001\u0000\u0000\u0000\u001e\u00fe\u0001\u0000"+
		"\u0000\u0000 \u0105\u0001\u0000\u0000\u0000\"\u010c\u0001\u0000\u0000"+
		"\u0000$\u0113\u0001\u0000\u0000\u0000&\u011a\u0001\u0000\u0000\u0000("+
		"\u0122\u0001\u0000\u0000\u0000*\u0130\u0001\u0000\u0000\u0000,\u0132\u0001"+
		"\u0000\u0000\u0000.\u013d\u0001\u0000\u0000\u00000\u014a\u0001\u0000\u0000"+
		"\u00002\u014c\u0001\u0000\u0000\u00004\u0160\u0001\u0000\u0000\u00006"+
		"\u0162\u0001\u0000\u0000\u00008\u0189\u0001\u0000\u0000\u0000:\u019e\u0001"+
		"\u0000\u0000\u0000<\u01a2\u0001\u0000\u0000\u0000>\u01a4\u0001\u0000\u0000"+
		"\u0000@\u01ac\u0001\u0000\u0000\u0000B\u01ae\u0001\u0000\u0000\u0000D"+
		"\u01ba\u0001\u0000\u0000\u0000F\u01c6\u0001\u0000\u0000\u0000H\u01e3\u0001"+
		"\u0000\u0000\u0000JK\u0003\u0004\u0002\u0000KL\u0005\u0000\u0000\u0001"+
		"L\u0001\u0001\u0000\u0000\u0000MO\u0005+\u0000\u0000NM\u0001\u0000\u0000"+
		"\u0000OR\u0001\u0000\u0000\u0000PN\u0001\u0000\u0000\u0000PQ\u0001\u0000"+
		"\u0000\u0000QS\u0001\u0000\u0000\u0000RP\u0001\u0000\u0000\u0000SW\u0005"+
		"\u0001\u0000\u0000TV\u0005+\u0000\u0000UT\u0001\u0000\u0000\u0000VY\u0001"+
		"\u0000\u0000\u0000WU\u0001\u0000\u0000\u0000WX\u0001\u0000\u0000\u0000"+
		"X`\u0001\u0000\u0000\u0000YW\u0001\u0000\u0000\u0000Z\\\u0005+\u0000\u0000"+
		"[Z\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000\u0000][\u0001\u0000\u0000"+
		"\u0000]^\u0001\u0000\u0000\u0000^`\u0001\u0000\u0000\u0000_P\u0001\u0000"+
		"\u0000\u0000_[\u0001\u0000\u0000\u0000`\u0003\u0001\u0000\u0000\u0000"+
		"ac\u0005+\u0000\u0000ba\u0001\u0000\u0000\u0000cf\u0001\u0000\u0000\u0000"+
		"db\u0001\u0000\u0000\u0000de\u0001\u0000\u0000\u0000ej\u0001\u0000\u0000"+
		"\u0000fd\u0001\u0000\u0000\u0000gi\u0003\u0006\u0003\u0000hg\u0001\u0000"+
		"\u0000\u0000il\u0001\u0000\u0000\u0000jh\u0001\u0000\u0000\u0000jk\u0001"+
		"\u0000\u0000\u0000km\u0001\u0000\u0000\u0000lj\u0001\u0000\u0000\u0000"+
		"mn\u0003\b\u0004\u0000n\u0005\u0001\u0000\u0000\u0000ow\u0003\u000e\u0007"+
		"\u0000pw\u00034\u001a\u0000qw\u00030\u0018\u0000rw\u0003.\u0017\u0000"+
		"sw\u0003@ \u0000tw\u0003 \u0010\u0000uw\u0003$\u0012\u0000vo\u0001\u0000"+
		"\u0000\u0000vp\u0001\u0000\u0000\u0000vq\u0001\u0000\u0000\u0000vr\u0001"+
		"\u0000\u0000\u0000vs\u0001\u0000\u0000\u0000vt\u0001\u0000\u0000\u0000"+
		"vu\u0001\u0000\u0000\u0000wx\u0001\u0000\u0000\u0000xy\u0003\u0002\u0001"+
		"\u0000y\u0085\u0001\u0000\u0000\u0000z\u0080\u0003\u0016\u000b\u0000{"+
		"\u0080\u0003(\u0014\u0000|\u0080\u00036\u001b\u0000}\u0080\u00038\u001c"+
		"\u0000~\u0080\u0003>\u001f\u0000\u007fz\u0001\u0000\u0000\u0000\u007f"+
		"{\u0001\u0000\u0000\u0000\u007f|\u0001\u0000\u0000\u0000\u007f}\u0001"+
		"\u0000\u0000\u0000\u007f~\u0001\u0000\u0000\u0000\u0080\u0082\u0001\u0000"+
		"\u0000\u0000\u0081\u0083\u0003\u0002\u0001\u0000\u0082\u0081\u0001\u0000"+
		"\u0000\u0000\u0082\u0083\u0001\u0000\u0000\u0000\u0083\u0085\u0001\u0000"+
		"\u0000\u0000\u0084v\u0001\u0000\u0000\u0000\u0084\u007f\u0001\u0000\u0000"+
		"\u0000\u0085\u0007\u0001\u0000\u0000\u0000\u0086\u0093\u0003\u000e\u0007"+
		"\u0000\u0087\u0093\u00034\u001a\u0000\u0088\u0093\u00030\u0018\u0000\u0089"+
		"\u0093\u0003.\u0017\u0000\u008a\u0093\u0003@ \u0000\u008b\u0093\u0003"+
		" \u0010\u0000\u008c\u0093\u0003$\u0012\u0000\u008d\u0093\u0003\u0016\u000b"+
		"\u0000\u008e\u0093\u0003(\u0014\u0000\u008f\u0093\u00036\u001b\u0000\u0090"+
		"\u0093\u00038\u001c\u0000\u0091\u0093\u0003>\u001f\u0000\u0092\u0086\u0001"+
		"\u0000\u0000\u0000\u0092\u0087\u0001\u0000\u0000\u0000\u0092\u0088\u0001"+
		"\u0000\u0000\u0000\u0092\u0089\u0001\u0000\u0000\u0000\u0092\u008a\u0001"+
		"\u0000\u0000\u0000\u0092\u008b\u0001\u0000\u0000\u0000\u0092\u008c\u0001"+
		"\u0000\u0000\u0000\u0092\u008d\u0001\u0000\u0000\u0000\u0092\u008e\u0001"+
		"\u0000\u0000\u0000\u0092\u008f\u0001\u0000\u0000\u0000\u0092\u0090\u0001"+
		"\u0000\u0000\u0000\u0092\u0091\u0001\u0000\u0000\u0000\u0093\u0095\u0001"+
		"\u0000\u0000\u0000\u0094\u0096\u0003\u0002\u0001\u0000\u0095\u0094\u0001"+
		"\u0000\u0000\u0000\u0095\u0096\u0001\u0000\u0000\u0000\u0096\t\u0001\u0000"+
		"\u0000\u0000\u0097\u0098\u0005\u0002\u0000\u0000\u0098\u0099\u0005\u001c"+
		"\u0000\u0000\u0099\u009b\u0005\u0003\u0000\u0000\u009a\u0097\u0001\u0000"+
		"\u0000\u0000\u009b\u009c\u0001\u0000\u0000\u0000\u009c\u009a\u0001\u0000"+
		"\u0000\u0000\u009c\u009d\u0001\u0000\u0000\u0000\u009d\u000b\u0001\u0000"+
		"\u0000\u0000\u009e\u00a0\u0007\u0000\u0000\u0000\u009f\u00a1\u0003\n\u0005"+
		"\u0000\u00a0\u009f\u0001\u0000\u0000\u0000\u00a0\u00a1\u0001\u0000\u0000"+
		"\u0000\u00a1\r\u0001\u0000\u0000\u0000\u00a2\u00a3\u0005\n\u0000\u0000"+
		"\u00a3\u00a4\u0003\f\u0006\u0000\u00a4\u00a7\u0005 \u0000\u0000\u00a5"+
		"\u00a6\u0005(\u0000\u0000\u00a6\u00a8\u0003H$\u0000\u00a7\u00a5\u0001"+
		"\u0000\u0000\u0000\u00a7\u00a8\u0001\u0000\u0000\u0000\u00a8\u00ba\u0001"+
		"\u0000\u0000\u0000\u00a9\u00aa\u0005\n\u0000\u0000\u00aa\u00ab\u0003\f"+
		"\u0006\u0000\u00ab\u00b0\u0005 \u0000\u0000\u00ac\u00ad\u0005\u0004\u0000"+
		"\u0000\u00ad\u00af\u0005 \u0000\u0000\u00ae\u00ac\u0001\u0000\u0000\u0000"+
		"\u00af\u00b2\u0001\u0000\u0000\u0000\u00b0\u00ae\u0001\u0000\u0000\u0000"+
		"\u00b0\u00b1\u0001\u0000\u0000\u0000\u00b1\u00ba\u0001\u0000\u0000\u0000"+
		"\u00b2\u00b0\u0001\u0000\u0000\u0000\u00b3\u00b4\u0005\u000b\u0000\u0000"+
		"\u00b4\u00b5\u0003\f\u0006\u0000\u00b5\u00b6\u0005 \u0000\u0000\u00b6"+
		"\u00b7\u0005(\u0000\u0000\u00b7\u00b8\u0003H$\u0000\u00b8\u00ba\u0001"+
		"\u0000\u0000\u0000\u00b9\u00a2\u0001\u0000\u0000\u0000\u00b9\u00a9\u0001"+
		"\u0000\u0000\u0000\u00b9\u00b3\u0001\u0000\u0000\u0000\u00ba\u000f\u0001"+
		"\u0000\u0000\u0000\u00bb\u00be\u0005 \u0000\u0000\u00bc\u00be\u0003\u0012"+
		"\t\u0000\u00bd\u00bb\u0001\u0000\u0000\u0000\u00bd\u00bc\u0001\u0000\u0000"+
		"\u0000\u00be\u0011\u0001\u0000\u0000\u0000\u00bf\u00c4\u0005 \u0000\u0000"+
		"\u00c0\u00c1\u0005\u0002\u0000\u0000\u00c1\u00c2\u0003\u0014\n\u0000\u00c2"+
		"\u00c3\u0005\u0003\u0000\u0000\u00c3\u00c5\u0001\u0000\u0000\u0000\u00c4"+
		"\u00c0\u0001\u0000\u0000\u0000\u00c5\u00c6\u0001\u0000\u0000\u0000\u00c6"+
		"\u00c4\u0001\u0000\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000\u0000\u00c7"+
		"\u0013\u0001\u0000\u0000\u0000\u00c8\u00cb\u0005\u001c\u0000\u0000\u00c9"+
		"\u00cb\u0003H$\u0000\u00ca\u00c8\u0001\u0000\u0000\u0000\u00ca\u00c9\u0001"+
		"\u0000\u0000\u0000\u00cb\u0015\u0001\u0000\u0000\u0000\u00cc\u00cd\u0005"+
		"\u0014\u0000\u0000\u00cd\u00ce\u0005 \u0000\u0000\u00ce\u00d0\u0005\u0005"+
		"\u0000\u0000\u00cf\u00d1\u0005+\u0000\u0000\u00d0\u00cf\u0001\u0000\u0000"+
		"\u0000\u00d0\u00d1\u0001\u0000\u0000\u0000\u00d1\u00d3\u0001\u0000\u0000"+
		"\u0000\u00d2\u00d4\u0003\u0018\f\u0000\u00d3\u00d2\u0001\u0000\u0000\u0000"+
		"\u00d4\u00d5\u0001\u0000\u0000\u0000\u00d5\u00d3\u0001\u0000\u0000\u0000"+
		"\u00d5\u00d6\u0001\u0000\u0000\u0000\u00d6\u00d7\u0001\u0000\u0000\u0000"+
		"\u00d7\u00db\u0003\u001a\r\u0000\u00d8\u00da\u0003\u001c\u000e\u0000\u00d9"+
		"\u00d8\u0001\u0000\u0000\u0000\u00da\u00dd\u0001\u0000\u0000\u0000\u00db"+
		"\u00d9\u0001\u0000\u0000\u0000\u00db\u00dc\u0001\u0000\u0000\u0000\u00dc"+
		"\u00de\u0001\u0000\u0000\u0000\u00dd\u00db\u0001\u0000\u0000\u0000\u00de"+
		"\u00df\u0005\u0006\u0000\u0000\u00df\u0017\u0001\u0000\u0000\u0000\u00e0"+
		"\u00e1\u0003\f\u0006\u0000\u00e1\u00e2\u0005 \u0000\u0000\u00e2\u00e3"+
		"\u0003\u0002\u0001\u0000\u00e3\u0019\u0001\u0000\u0000\u0000\u00e4\u00e5"+
		"\u0005 \u0000\u0000\u00e5\u00e6\u0005\u0016\u0000\u0000\u00e6\u00e8\u0005"+
		"\u0007\u0000\u0000\u00e7\u00e9\u0003,\u0016\u0000\u00e8\u00e7\u0001\u0000"+
		"\u0000\u0000\u00e8\u00e9\u0001\u0000\u0000\u0000\u00e9\u00ea\u0001\u0000"+
		"\u0000\u0000\u00ea\u00eb\u0005\b\u0000\u0000\u00eb\u00ec\u0005\u0005\u0000"+
		"\u0000\u00ec\u00ed\u0003\u0004\u0002\u0000\u00ed\u00ef\u0005\u0006\u0000"+
		"\u0000\u00ee\u00f0\u0003\u0002\u0001\u0000\u00ef\u00ee\u0001\u0000\u0000"+
		"\u0000\u00ef\u00f0\u0001\u0000\u0000\u0000\u00f0\u001b\u0001\u0000\u0000"+
		"\u0000\u00f1\u00f2\u0003*\u0015\u0000\u00f2\u00f3\u0005 \u0000\u0000\u00f3"+
		"\u00f5\u0005\u0007\u0000\u0000\u00f4\u00f6\u0003,\u0016\u0000\u00f5\u00f4"+
		"\u0001\u0000\u0000\u0000\u00f5\u00f6\u0001\u0000\u0000\u0000\u00f6\u00f7"+
		"\u0001\u0000\u0000\u0000\u00f7\u00f8\u0005\b\u0000\u0000\u00f8\u00f9\u0005"+
		"\u0005\u0000\u0000\u00f9\u00fa\u0003\u0004\u0002\u0000\u00fa\u00fc\u0005"+
		"\u0006\u0000\u0000\u00fb\u00fd\u0003\u0002\u0001\u0000\u00fc\u00fb\u0001"+
		"\u0000\u0000\u0000\u00fc\u00fd\u0001\u0000\u0000\u0000\u00fd\u001d\u0001"+
		"\u0000\u0000\u0000\u00fe\u0101\u0003\u0010\b\u0000\u00ff\u0100\u0005\t"+
		"\u0000\u0000\u0100\u0102\u0003\u0010\b\u0000\u0101\u00ff\u0001\u0000\u0000"+
		"\u0000\u0102\u0103\u0001\u0000\u0000\u0000\u0103\u0101\u0001\u0000\u0000"+
		"\u0000\u0103\u0104\u0001\u0000\u0000\u0000\u0104\u001f\u0001\u0000\u0000"+
		"\u0000\u0105\u0106\u0003\u001e\u000f\u0000\u0106\u0108\u0005\u0007\u0000"+
		"\u0000\u0107\u0109\u00032\u0019\u0000\u0108\u0107\u0001\u0000\u0000\u0000"+
		"\u0108\u0109\u0001\u0000\u0000\u0000\u0109\u010a\u0001\u0000\u0000\u0000"+
		"\u010a\u010b\u0005\b\u0000\u0000\u010b!\u0001\u0000\u0000\u0000\u010c"+
		"\u010f\u0005\u0015\u0000\u0000\u010d\u010e\u0005\t\u0000\u0000\u010e\u0110"+
		"\u0003\u0010\b\u0000\u010f\u010d\u0001\u0000\u0000\u0000\u0110\u0111\u0001"+
		"\u0000\u0000\u0000\u0111\u010f\u0001\u0000\u0000\u0000\u0111\u0112\u0001"+
		"\u0000\u0000\u0000\u0112#\u0001\u0000\u0000\u0000\u0113\u0114\u0003\""+
		"\u0011\u0000\u0114\u0116\u0005\u0007\u0000\u0000\u0115\u0117\u00032\u0019"+
		"\u0000\u0116\u0115\u0001\u0000\u0000\u0000\u0116\u0117\u0001\u0000\u0000"+
		"\u0000\u0117\u0118\u0001\u0000\u0000\u0000\u0118\u0119\u0005\b\u0000\u0000"+
		"\u0119%\u0001\u0000\u0000\u0000\u011a\u011b\u0005\f\u0000\u0000\u011b"+
		"\u011c\u0005 \u0000\u0000\u011c\u011e\u0005\u0007\u0000\u0000\u011d\u011f"+
		"\u00032\u0019\u0000\u011e\u011d\u0001\u0000\u0000\u0000\u011e\u011f\u0001"+
		"\u0000\u0000\u0000\u011f\u0120\u0001\u0000\u0000\u0000\u0120\u0121\u0005"+
		"\b\u0000\u0000\u0121\'\u0001\u0000\u0000\u0000\u0122\u0123\u0005\u0012"+
		"\u0000\u0000\u0123\u0124\u0003*\u0015\u0000\u0124\u0125\u0005 \u0000\u0000"+
		"\u0125\u0127\u0005\u0007\u0000\u0000\u0126\u0128\u0003,\u0016\u0000\u0127"+
		"\u0126\u0001\u0000\u0000\u0000\u0127\u0128\u0001\u0000\u0000\u0000\u0128"+
		"\u0129\u0001\u0000\u0000\u0000\u0129\u012a\u0005\b\u0000\u0000\u012a\u012b"+
		"\u0005\u0005\u0000\u0000\u012b\u012c\u0003\u0004\u0002\u0000\u012c\u012d"+
		"\u0005\u0006\u0000\u0000\u012d)\u0001\u0000\u0000\u0000\u012e\u0131\u0003"+
		"\f\u0006\u0000\u012f\u0131\u0005\u001a\u0000\u0000\u0130\u012e\u0001\u0000"+
		"\u0000\u0000\u0130\u012f\u0001\u0000\u0000\u0000\u0131+\u0001\u0000\u0000"+
		"\u0000\u0132\u0133\u0003\f\u0006\u0000\u0133\u013a\u0005 \u0000\u0000"+
		"\u0134\u0135\u0005\u0004\u0000\u0000\u0135\u0136\u0003\f\u0006\u0000\u0136"+
		"\u0137\u0005 \u0000\u0000\u0137\u0139\u0001\u0000\u0000\u0000\u0138\u0134"+
		"\u0001\u0000\u0000\u0000\u0139\u013c\u0001\u0000\u0000\u0000\u013a\u0138"+
		"\u0001\u0000\u0000\u0000\u013a\u013b\u0001\u0000\u0000\u0000\u013b-\u0001"+
		"\u0000\u0000\u0000\u013c\u013a\u0001\u0000\u0000\u0000\u013d\u013f\u0005"+
		"\u0013\u0000\u0000\u013e\u0140\u0003H$\u0000\u013f\u013e\u0001\u0000\u0000"+
		"\u0000\u013f\u0140\u0001\u0000\u0000\u0000\u0140/\u0001\u0000\u0000\u0000"+
		"\u0141\u0142\u0005 \u0000\u0000\u0142\u0144\u0005\u0007\u0000\u0000\u0143"+
		"\u0145\u00032\u0019\u0000\u0144\u0143\u0001\u0000\u0000\u0000\u0144\u0145"+
		"\u0001\u0000\u0000\u0000\u0145\u0146\u0001\u0000\u0000\u0000\u0146\u014b"+
		"\u0005\b\u0000\u0000\u0147\u014b\u0003B!\u0000\u0148\u014b\u0003D\"\u0000"+
		"\u0149\u014b\u0003F#\u0000\u014a\u0141\u0001\u0000\u0000\u0000\u014a\u0147"+
		"\u0001\u0000\u0000\u0000\u014a\u0148\u0001\u0000\u0000\u0000\u014a\u0149"+
		"\u0001\u0000\u0000\u0000\u014b1\u0001\u0000\u0000\u0000\u014c\u0151\u0003"+
		"H$\u0000\u014d\u014e\u0005\u0004\u0000\u0000\u014e\u0150\u0003H$\u0000"+
		"\u014f\u014d\u0001\u0000\u0000\u0000\u0150\u0153\u0001\u0000\u0000\u0000"+
		"\u0151\u014f\u0001\u0000\u0000\u0000\u0151\u0152\u0001\u0000\u0000\u0000"+
		"\u01523\u0001\u0000\u0000\u0000\u0153\u0151\u0001\u0000\u0000\u0000\u0154"+
		"\u0155\u0003\u0010\b\u0000\u0155\u0156\u0005(\u0000\u0000\u0156\u0157"+
		"\u0003H$\u0000\u0157\u0161\u0001\u0000\u0000\u0000\u0158\u0159\u0003\u001e"+
		"\u000f\u0000\u0159\u015a\u0005(\u0000\u0000\u015a\u015b\u0003H$\u0000"+
		"\u015b\u0161\u0001\u0000\u0000\u0000\u015c\u015d\u0003\"\u0011\u0000\u015d"+
		"\u015e\u0005(\u0000\u0000\u015e\u015f\u0003H$\u0000\u015f\u0161\u0001"+
		"\u0000\u0000\u0000\u0160\u0154\u0001\u0000\u0000\u0000\u0160\u0158\u0001"+
		"\u0000\u0000\u0000\u0160\u015c\u0001\u0000\u0000\u0000\u01615\u0001\u0000"+
		"\u0000\u0000\u0162\u0163\u0005\r\u0000\u0000\u0163\u0164\u0005\u0007\u0000"+
		"\u0000\u0164\u0165\u0003H$\u0000\u0165\u0166\u0005\b\u0000\u0000\u0166"+
		"\u0167\u0005\u0005\u0000\u0000\u0167\u0168\u0003\u0004\u0002\u0000\u0168"+
		"\u016c\u0005\u0006\u0000\u0000\u0169\u016b\u0005+\u0000\u0000\u016a\u0169"+
		"\u0001\u0000\u0000\u0000\u016b\u016e\u0001\u0000\u0000\u0000\u016c\u016a"+
		"\u0001\u0000\u0000\u0000\u016c\u016d\u0001\u0000\u0000\u0000\u016d\u017f"+
		"\u0001\u0000\u0000\u0000\u016e\u016c\u0001\u0000\u0000\u0000\u016f\u0170"+
		"\u0005\u000e\u0000\u0000\u0170\u0171\u0005\r\u0000\u0000\u0171\u0172\u0005"+
		"\u0007\u0000\u0000\u0172\u0173\u0003H$\u0000\u0173\u0174\u0005\b\u0000"+
		"\u0000\u0174\u0175\u0005\u0005\u0000\u0000\u0175\u0176\u0003\u0004\u0002"+
		"\u0000\u0176\u017a\u0005\u0006\u0000\u0000\u0177\u0179\u0005+\u0000\u0000"+
		"\u0178\u0177\u0001\u0000\u0000\u0000\u0179\u017c\u0001\u0000\u0000\u0000"+
		"\u017a\u0178\u0001\u0000\u0000\u0000\u017a\u017b\u0001\u0000\u0000\u0000"+
		"\u017b\u017e\u0001\u0000\u0000\u0000\u017c\u017a\u0001\u0000\u0000\u0000"+
		"\u017d\u016f\u0001\u0000\u0000\u0000\u017e\u0181\u0001\u0000\u0000\u0000"+
		"\u017f\u017d\u0001\u0000\u0000\u0000\u017f\u0180\u0001\u0000\u0000\u0000"+
		"\u0180\u0187\u0001\u0000\u0000\u0000\u0181\u017f\u0001\u0000\u0000\u0000"+
		"\u0182\u0183\u0005\u000e\u0000\u0000\u0183\u0184\u0005\u0005\u0000\u0000"+
		"\u0184\u0185\u0003\u0004\u0002\u0000\u0185\u0186\u0005\u0006\u0000\u0000"+
		"\u0186\u0188\u0001\u0000\u0000\u0000\u0187\u0182\u0001\u0000\u0000\u0000"+
		"\u0187\u0188\u0001\u0000\u0000\u0000\u01887\u0001\u0000\u0000\u0000\u0189"+
		"\u018a\u0005\u000f\u0000\u0000\u018a\u018c\u0005\u0007\u0000\u0000\u018b"+
		"\u018d\u0003:\u001d\u0000\u018c\u018b\u0001\u0000\u0000\u0000\u018c\u018d"+
		"\u0001\u0000\u0000\u0000\u018d\u018e\u0001\u0000\u0000\u0000\u018e\u0190"+
		"\u0005\u0001\u0000\u0000\u018f\u0191\u0003H$\u0000\u0190\u018f\u0001\u0000"+
		"\u0000\u0000\u0190\u0191\u0001\u0000\u0000\u0000\u0191\u0192\u0001\u0000"+
		"\u0000\u0000\u0192\u0194\u0005\u0001\u0000\u0000\u0193\u0195\u0003<\u001e"+
		"\u0000\u0194\u0193\u0001\u0000\u0000\u0000\u0194\u0195\u0001\u0000\u0000"+
		"\u0000\u0195\u0196\u0001\u0000\u0000\u0000\u0196\u0197\u0005\b\u0000\u0000"+
		"\u0197\u0198\u0005\u0005\u0000\u0000\u0198\u0199\u0003\u0004\u0002\u0000"+
		"\u0199\u019a\u0005\u0006\u0000\u0000\u019a9\u0001\u0000\u0000\u0000\u019b"+
		"\u019f\u0003\u000e\u0007\u0000\u019c\u019f\u00034\u001a\u0000\u019d\u019f"+
		"\u0003H$\u0000\u019e\u019b\u0001\u0000\u0000\u0000\u019e\u019c\u0001\u0000"+
		"\u0000\u0000\u019e\u019d\u0001\u0000\u0000\u0000\u019f;\u0001\u0000\u0000"+
		"\u0000\u01a0\u01a3\u00034\u001a\u0000\u01a1\u01a3\u0003H$\u0000\u01a2"+
		"\u01a0\u0001\u0000\u0000\u0000\u01a2\u01a1\u0001\u0000\u0000\u0000\u01a3"+
		"=\u0001\u0000\u0000\u0000\u01a4\u01a5\u0005\u0010\u0000\u0000\u01a5\u01a6"+
		"\u0005\u0007\u0000\u0000\u01a6\u01a7\u0003H$\u0000\u01a7\u01a8\u0005\b"+
		"\u0000\u0000\u01a8\u01a9\u0005\u0005\u0000\u0000\u01a9\u01aa\u0003\u0004"+
		"\u0002\u0000\u01aa\u01ab\u0005\u0006\u0000\u0000\u01ab?\u0001\u0000\u0000"+
		"\u0000\u01ac\u01ad\u0005\u0011\u0000\u0000\u01adA\u0001\u0000\u0000\u0000"+
		"\u01ae\u01af\u0005\u0017\u0000\u0000\u01af\u01b0\u0005\u0007\u0000\u0000"+
		"\u01b0\u01b5\u0003H$\u0000\u01b1\u01b2\u0005\u0004\u0000\u0000\u01b2\u01b4"+
		"\u0003H$\u0000\u01b3\u01b1\u0001\u0000\u0000\u0000\u01b4\u01b7\u0001\u0000"+
		"\u0000\u0000\u01b5\u01b3\u0001\u0000\u0000\u0000\u01b5\u01b6\u0001\u0000"+
		"\u0000\u0000\u01b6\u01b8\u0001\u0000\u0000\u0000\u01b7\u01b5\u0001\u0000"+
		"\u0000\u0000\u01b8\u01b9\u0005\b\u0000\u0000\u01b9C\u0001\u0000\u0000"+
		"\u0000\u01ba\u01bb\u0005\u0018\u0000\u0000\u01bb\u01bc\u0005\u0007\u0000"+
		"\u0000\u01bc\u01c1\u0005 \u0000\u0000\u01bd\u01be\u0005\u0004\u0000\u0000"+
		"\u01be\u01c0\u0005 \u0000\u0000\u01bf\u01bd\u0001\u0000\u0000\u0000\u01c0"+
		"\u01c3\u0001\u0000\u0000\u0000\u01c1\u01bf\u0001\u0000\u0000\u0000\u01c1"+
		"\u01c2\u0001\u0000\u0000\u0000\u01c2\u01c4\u0001\u0000\u0000\u0000\u01c3"+
		"\u01c1\u0001\u0000\u0000\u0000\u01c4\u01c5\u0005\b\u0000\u0000\u01c5E"+
		"\u0001\u0000\u0000\u0000\u01c6\u01c7\u0005\u0019\u0000\u0000\u01c7\u01c8"+
		"\u0005\u0007\u0000\u0000\u01c8\u01c9\u0003H$\u0000\u01c9\u01ca\u0005\b"+
		"\u0000\u0000\u01caG\u0001\u0000\u0000\u0000\u01cb\u01cc\u0006$\uffff\uffff"+
		"\u0000\u01cc\u01cd\u0005!\u0000\u0000\u01cd\u01e4\u0003H$\u0016\u01ce"+
		"\u01cf\u0005#\u0000\u0000\u01cf\u01e4\u0003H$\u0015\u01d0\u01d1\u0005"+
		"\"\u0000\u0000\u01d1\u01e4\u0003H$\u0014\u01d2\u01e4\u0005\u001c\u0000"+
		"\u0000\u01d3\u01e4\u0005\u001d\u0000\u0000\u01d4\u01e4\u0005\u001e\u0000"+
		"\u0000\u01d5\u01e4\u0005\u001f\u0000\u0000\u01d6\u01e4\u0005 \u0000\u0000"+
		"\u01d7\u01e4\u0005\u001b\u0000\u0000\u01d8\u01e4\u0003\u0010\b\u0000\u01d9"+
		"\u01e4\u0003\u001e\u000f\u0000\u01da\u01e4\u0003 \u0010\u0000\u01db\u01e4"+
		"\u0003\"\u0011\u0000\u01dc\u01e4\u0003&\u0013\u0000\u01dd\u01e4\u0003"+
		"$\u0012\u0000\u01de\u01e4\u00030\u0018\u0000\u01df\u01e0\u0005\u0007\u0000"+
		"\u0000\u01e0\u01e1\u0003H$\u0000\u01e1\u01e2\u0005\b\u0000\u0000\u01e2"+
		"\u01e4\u0001\u0000\u0000\u0000\u01e3\u01cb\u0001\u0000\u0000\u0000\u01e3"+
		"\u01ce\u0001\u0000\u0000\u0000\u01e3\u01d0\u0001\u0000\u0000\u0000\u01e3"+
		"\u01d2\u0001\u0000\u0000\u0000\u01e3\u01d3\u0001\u0000\u0000\u0000\u01e3"+
		"\u01d4\u0001\u0000\u0000\u0000\u01e3\u01d5\u0001\u0000\u0000\u0000\u01e3"+
		"\u01d6\u0001\u0000\u0000\u0000\u01e3\u01d7\u0001\u0000\u0000\u0000\u01e3"+
		"\u01d8\u0001\u0000\u0000\u0000\u01e3\u01d9\u0001\u0000\u0000\u0000\u01e3"+
		"\u01da\u0001\u0000\u0000\u0000\u01e3\u01db\u0001\u0000\u0000\u0000\u01e3"+
		"\u01dc\u0001\u0000\u0000\u0000\u01e3\u01dd\u0001\u0000\u0000\u0000\u01e3"+
		"\u01de\u0001\u0000\u0000\u0000\u01e3\u01df\u0001\u0000\u0000\u0000\u01e4"+
		"\u01fa\u0001\u0000\u0000\u0000\u01e5\u01e6\n\u0012\u0000\u0000\u01e6\u01e7"+
		"\u0005$\u0000\u0000\u01e7\u01f9\u0003H$\u0013\u01e8\u01e9\n\u0011\u0000"+
		"\u0000\u01e9\u01ea\u0005#\u0000\u0000\u01ea\u01f9\u0003H$\u0012\u01eb"+
		"\u01ec\n\u0010\u0000\u0000\u01ec\u01ed\u0005&\u0000\u0000\u01ed\u01f9"+
		"\u0003H$\u0011\u01ee\u01ef\n\u000f\u0000\u0000\u01ef\u01f0\u0005\'\u0000"+
		"\u0000\u01f0\u01f9\u0003H$\u0010\u01f1\u01f4\n\u0013\u0000\u0000\u01f2"+
		"\u01f3\u0005%\u0000\u0000\u01f3\u01f5\u0003H$\u0000\u01f4\u01f2\u0001"+
		"\u0000\u0000\u0000\u01f5\u01f6\u0001\u0000\u0000\u0000\u01f6\u01f4\u0001"+
		"\u0000\u0000\u0000\u01f6\u01f7\u0001\u0000\u0000\u0000\u01f7\u01f9\u0001"+
		"\u0000\u0000\u0000\u01f8\u01e5\u0001\u0000\u0000\u0000\u01f8\u01e8\u0001"+
		"\u0000\u0000\u0000\u01f8\u01eb\u0001\u0000\u0000\u0000\u01f8\u01ee\u0001"+
		"\u0000\u0000\u0000\u01f8\u01f1\u0001\u0000\u0000\u0000\u01f9\u01fc\u0001"+
		"\u0000\u0000\u0000\u01fa\u01f8\u0001\u0000\u0000\u0000\u01fa\u01fb\u0001"+
		"\u0000\u0000\u0000\u01fbI\u0001\u0000\u0000\u0000\u01fc\u01fa\u0001\u0000"+
		"\u0000\u00007PW]_djv\u007f\u0082\u0084\u0092\u0095\u009c\u00a0\u00a7\u00b0"+
		"\u00b9\u00bd\u00c6\u00ca\u00d0\u00d5\u00db\u00e8\u00ef\u00f5\u00fc\u0103"+
		"\u0108\u0111\u0116\u011e\u0127\u0130\u013a\u013f\u0144\u014a\u0151\u0160"+
		"\u016c\u017a\u017f\u0187\u018c\u0190\u0194\u019e\u01a2\u01b5\u01c1\u01e3"+
		"\u01f6\u01f8\u01fa";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}