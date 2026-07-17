// Generated from C:/Users/leenr/Downloads/compiler-code/compiler-code/src/Antlr/angularParser.g4 by ANTLR 4.13.2
package Antlr;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class angularParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		IMPORT=1, FROM=2, COMPONENT=3, SELECTOR=4, IMPORTS=5, TEMPLATE=6, STYLES=7, 
		INPUT=8, OUTPUT=9, PLACEHOLDER=10, EXPORT=11, CLASS=12, CLASSNAME=13, 
		EXTENDS=14, NEW=15, ANY=16, PARA=17, PUBLIC=18, PRIVATE=19, NGIF=20, NGFOR=21, 
		NGMODEL=22, CLICK=23, EventEmitter=24, STRING=25, STAR=26, MARGIN=27, 
		PADDING=28, FLEX_GROW=29, HEIGHT=30, WIDTH=31, BORDER_RADIUS=32, BOX_SHADOW=33, 
		DISPLAY=34, FLEX_DIRECTION=35, JUSTIFY_CONTENT=36, OBJECT_FIT=37, FONT_SIZE=38, 
		FONT_WEIGHT=39, POSITION=40, RIGHT=41, LEFT=42, TOP=43, BOTTOM=44, LIST_STYLE=45, 
		CURSOR=46, TEXT_ALIGN=47, ALIGN_ITEMS=48, BACKGROUND_COLOR=49, INSET=50, 
		GAP=51, FLEX=52, BORDER=53, SOLID=54, BLOCK=55, INLINE_BLOCK=56, NONE=57, 
		INLINE=58, AUTO=59, PX=60, EM=61, REM=62, VH=63, VW=64, PERCENT=65, MINUS=66, 
		WHITE=67, BLACK=68, GRAY=69, GREEN=70, BLUE=71, RED=72, COLUMN=73, ROW=74, 
		ROW_REVERSE=75, COLUMN_REVERSE=76, CENTER=77, FLEX_START=78, FLEX_END=79, 
		SPACE_BETWEEN=80, SPACE_AROUND=81, FILL=82, CONTAIN=83, COVER=84, NORMAL=85, 
		BOLD=86, STATIC=87, RELATIVE=88, FIXED=89, ABSOLUTE=90, DEFAULT=91, POINTER=92, 
		MOVE=93, CIRCLE=94, SQUARE=95, START=96, END=97, OPEN_CURLY=98, CLOSE_CURLY=99, 
		OPEN_PAREN=100, CLOSE_PAREN=101, OPEN_BRACK=102, CLOSE_BRACK=103, SEMICOLON=104, 
		COLON=105, COMMA=106, DOT=107, EQ=108, ARROW=109, LT=110, GT=111, BACKTICK=112, 
		D=113, TRUE=114, FALSE=115, NULL=116, SIDEBAR=117, PRODUCT=118, UL=119, 
		LI=120, MAIN=121, DIV=122, BUTTON=123, INPUTITEM=124, TEXTAREA=125, ROUTER_OUTLET=126, 
		IMG=127, ALT=128, SRC=129, WS=130, COMMENT=131, SQ=132, NOT=133, IDENTIFIER=134, 
		STRINGQ=135, NUMBER=136, EQF=137, LET=138, OF=139, IDENT=140, QUOTE=141, 
		WSP=142;
	public static final int
		RULE_program = 0, RULE_importStatement = 1, RULE_bodyOfProgram = 2, RULE_decorator = 3, 
		RULE_componentProperty = 4, RULE_classDeclaration = 5, RULE_classBody = 6, 
		RULE_variableDefinition = 7, RULE_arrayDefinition = 8, RULE_arrayContent = 9, 
		RULE_item = 10, RULE_propertyDefinition = 11, RULE_methodDefinition = 12, 
		RULE_type = 13, RULE_parameter = 14, RULE_htmlElement = 15, RULE_htmlTwoTags = 16, 
		RULE_openTag = 17, RULE_closeTag = 18, RULE_htmlComponent = 19, RULE_selfClosingTag = 20, 
		RULE_htmlContent = 21, RULE_interpolation = 22, RULE_attributes = 23, 
		RULE_className = 24, RULE_alt = 25, RULE_src = 26, RULE_ac = 27, RULE_ifCondition = 28, 
		RULE_forLoop = 29, RULE_forEachExp = 30, RULE_functionCall = 31, RULE_placeholder = 32, 
		RULE_click = 33, RULE_htmlItem = 34, RULE_selfClosingTagItems = 35, RULE_cssContent = 36, 
		RULE_cssElement = 37, RULE_marginProperty = 38, RULE_paddingProperty = 39, 
		RULE_displayProperty = 40, RULE_displayValue = 41, RULE_flex_growProperty = 42, 
		RULE_hieghtProperty = 43, RULE_widthProperty = 44, RULE_border_radiusProperty = 45, 
		RULE_box_shodowProperty = 46, RULE_flex_directionProperty = 47, RULE_justify_contentProperty = 48, 
		RULE_object_fitProperty = 49, RULE_font_sizeProperty = 50, RULE_font_weightProperty = 51, 
		RULE_positionProperty = 52, RULE_rightProperty = 53, RULE_leftProperty = 54, 
		RULE_topProperty = 55, RULE_bottomProperty = 56, RULE_list_styleProperty = 57, 
		RULE_cursorProperty = 58, RULE_text_alignProperty = 59, RULE_align_itemsProperty = 60, 
		RULE_background_colorProperty = 61, RULE_insetProperty = 62, RULE_gapProperty = 63, 
		RULE_borderProperty = 64, RULE_align_itemsValue = 65, RULE_dimension = 66, 
		RULE_color = 67, RULE_flex_directionValue = 68, RULE_justify_contentValue = 69, 
		RULE_object_fitValue = 70, RULE_font_weightValue = 71, RULE_positionValue = 72, 
		RULE_list_styleValue = 73, RULE_cursorValue = 74, RULE_text_alignValue = 75, 
		RULE_value = 76, RULE_unit = 77;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "importStatement", "bodyOfProgram", "decorator", "componentProperty", 
			"classDeclaration", "classBody", "variableDefinition", "arrayDefinition", 
			"arrayContent", "item", "propertyDefinition", "methodDefinition", "type", 
			"parameter", "htmlElement", "htmlTwoTags", "openTag", "closeTag", "htmlComponent", 
			"selfClosingTag", "htmlContent", "interpolation", "attributes", "className", 
			"alt", "src", "ac", "ifCondition", "forLoop", "forEachExp", "functionCall", 
			"placeholder", "click", "htmlItem", "selfClosingTagItems", "cssContent", 
			"cssElement", "marginProperty", "paddingProperty", "displayProperty", 
			"displayValue", "flex_growProperty", "hieghtProperty", "widthProperty", 
			"border_radiusProperty", "box_shodowProperty", "flex_directionProperty", 
			"justify_contentProperty", "object_fitProperty", "font_sizeProperty", 
			"font_weightProperty", "positionProperty", "rightProperty", "leftProperty", 
			"topProperty", "bottomProperty", "list_styleProperty", "cursorProperty", 
			"text_alignProperty", "align_itemsProperty", "background_colorProperty", 
			"insetProperty", "gapProperty", "borderProperty", "align_itemsValue", 
			"dimension", "color", "flex_directionValue", "justify_contentValue", 
			"object_fitValue", "font_weightValue", "positionValue", "list_styleValue", 
			"cursorValue", "text_alignValue", "value", "unit"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, "'@Component'", null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, "'%'", "'-'", null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, "'('", "')'", "'['", "']'", "';'", 
			"':'", "','", "'.'", null, "'=>'", "'<'", "'>'", "'`'", null, "'true'", 
			"'false'", "'null'", null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, "'''", "'!'", null, null, null, 
			null, null, null, null, "'\"'", "' '"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "IMPORT", "FROM", "COMPONENT", "SELECTOR", "IMPORTS", "TEMPLATE", 
			"STYLES", "INPUT", "OUTPUT", "PLACEHOLDER", "EXPORT", "CLASS", "CLASSNAME", 
			"EXTENDS", "NEW", "ANY", "PARA", "PUBLIC", "PRIVATE", "NGIF", "NGFOR", 
			"NGMODEL", "CLICK", "EventEmitter", "STRING", "STAR", "MARGIN", "PADDING", 
			"FLEX_GROW", "HEIGHT", "WIDTH", "BORDER_RADIUS", "BOX_SHADOW", "DISPLAY", 
			"FLEX_DIRECTION", "JUSTIFY_CONTENT", "OBJECT_FIT", "FONT_SIZE", "FONT_WEIGHT", 
			"POSITION", "RIGHT", "LEFT", "TOP", "BOTTOM", "LIST_STYLE", "CURSOR", 
			"TEXT_ALIGN", "ALIGN_ITEMS", "BACKGROUND_COLOR", "INSET", "GAP", "FLEX", 
			"BORDER", "SOLID", "BLOCK", "INLINE_BLOCK", "NONE", "INLINE", "AUTO", 
			"PX", "EM", "REM", "VH", "VW", "PERCENT", "MINUS", "WHITE", "BLACK", 
			"GRAY", "GREEN", "BLUE", "RED", "COLUMN", "ROW", "ROW_REVERSE", "COLUMN_REVERSE", 
			"CENTER", "FLEX_START", "FLEX_END", "SPACE_BETWEEN", "SPACE_AROUND", 
			"FILL", "CONTAIN", "COVER", "NORMAL", "BOLD", "STATIC", "RELATIVE", "FIXED", 
			"ABSOLUTE", "DEFAULT", "POINTER", "MOVE", "CIRCLE", "SQUARE", "START", 
			"END", "OPEN_CURLY", "CLOSE_CURLY", "OPEN_PAREN", "CLOSE_PAREN", "OPEN_BRACK", 
			"CLOSE_BRACK", "SEMICOLON", "COLON", "COMMA", "DOT", "EQ", "ARROW", "LT", 
			"GT", "BACKTICK", "D", "TRUE", "FALSE", "NULL", "SIDEBAR", "PRODUCT", 
			"UL", "LI", "MAIN", "DIV", "BUTTON", "INPUTITEM", "TEXTAREA", "ROUTER_OUTLET", 
			"IMG", "ALT", "SRC", "WS", "COMMENT", "SQ", "NOT", "IDENTIFIER", "STRINGQ", 
			"NUMBER", "EQF", "LET", "OF", "IDENT", "QUOTE", "WSP"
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
	public String getGrammarFileName() { return "angularParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public angularParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(angularParser.EOF, 0); }
		public List<ImportStatementContext> importStatement() {
			return getRuleContexts(ImportStatementContext.class);
		}
		public ImportStatementContext importStatement(int i) {
			return getRuleContext(ImportStatementContext.class,i);
		}
		public List<BodyOfProgramContext> bodyOfProgram() {
			return getRuleContexts(BodyOfProgramContext.class);
		}
		public BodyOfProgramContext bodyOfProgram(int i) {
			return getRuleContext(BodyOfProgramContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(159);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IMPORT) {
				{
				{
				setState(156);
				importStatement();
				}
				}
				setState(161);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(165);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMPONENT || _la==EXPORT) {
				{
				{
				setState(162);
				bodyOfProgram();
				}
				}
				setState(167);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(168);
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
	public static class ImportStatementContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(angularParser.IMPORT, 0); }
		public TerminalNode OPEN_CURLY() { return getToken(angularParser.OPEN_CURLY, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(angularParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(angularParser.IDENTIFIER, i);
		}
		public TerminalNode CLOSE_CURLY() { return getToken(angularParser.CLOSE_CURLY, 0); }
		public TerminalNode FROM() { return getToken(angularParser.FROM, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public List<TerminalNode> COMMA() { return getTokens(angularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(angularParser.COMMA, i);
		}
		public ImportStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterImportStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitImportStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitImportStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportStatementContext importStatement() throws RecognitionException {
		ImportStatementContext _localctx = new ImportStatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_importStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(170);
			match(IMPORT);
			setState(171);
			match(OPEN_CURLY);
			setState(172);
			match(IDENTIFIER);
			setState(177);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(173);
				match(COMMA);
				setState(174);
				match(IDENTIFIER);
				}
				}
				setState(179);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(180);
			match(CLOSE_CURLY);
			setState(181);
			match(FROM);
			setState(182);
			match(STRINGQ);
			setState(183);
			match(SEMICOLON);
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
	public static class BodyOfProgramContext extends ParserRuleContext {
		public ClassDeclarationContext classDeclaration() {
			return getRuleContext(ClassDeclarationContext.class,0);
		}
		public DecoratorContext decorator() {
			return getRuleContext(DecoratorContext.class,0);
		}
		public BodyOfProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bodyOfProgram; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterBodyOfProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitBodyOfProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitBodyOfProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BodyOfProgramContext bodyOfProgram() throws RecognitionException {
		BodyOfProgramContext _localctx = new BodyOfProgramContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_bodyOfProgram);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(186);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMPONENT) {
				{
				setState(185);
				decorator();
				}
			}

			setState(188);
			classDeclaration();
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
	public static class DecoratorContext extends ParserRuleContext {
		public TerminalNode COMPONENT() { return getToken(angularParser.COMPONENT, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(angularParser.OPEN_PAREN, 0); }
		public TerminalNode OPEN_CURLY() { return getToken(angularParser.OPEN_CURLY, 0); }
		public List<ComponentPropertyContext> componentProperty() {
			return getRuleContexts(ComponentPropertyContext.class);
		}
		public ComponentPropertyContext componentProperty(int i) {
			return getRuleContext(ComponentPropertyContext.class,i);
		}
		public TerminalNode CLOSE_CURLY() { return getToken(angularParser.CLOSE_CURLY, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(angularParser.CLOSE_PAREN, 0); }
		public List<TerminalNode> COMMA() { return getTokens(angularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(angularParser.COMMA, i);
		}
		public DecoratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_decorator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterDecorator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitDecorator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitDecorator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DecoratorContext decorator() throws RecognitionException {
		DecoratorContext _localctx = new DecoratorContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_decorator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(190);
			match(COMPONENT);
			setState(191);
			match(OPEN_PAREN);
			setState(192);
			match(OPEN_CURLY);
			setState(193);
			componentProperty();
			setState(198);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(194);
				match(COMMA);
				setState(195);
				componentProperty();
				}
				}
				setState(200);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(201);
			match(CLOSE_CURLY);
			setState(202);
			match(CLOSE_PAREN);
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
	public static class ComponentPropertyContext extends ParserRuleContext {
		public ComponentPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentProperty; }
	 
		public ComponentPropertyContext() { }
		public void copyFrom(ComponentPropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SelectorComponentPropertyContext extends ComponentPropertyContext {
		public TerminalNode SELECTOR() { return getToken(angularParser.SELECTOR, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public TerminalNode COMMA() { return getToken(angularParser.COMMA, 0); }
		public SelectorComponentPropertyContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterSelectorComponentProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitSelectorComponentProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitSelectorComponentProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ImportsComponentPropertyContext extends ComponentPropertyContext {
		public TerminalNode IMPORTS() { return getToken(angularParser.IMPORTS, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public TerminalNode OPEN_BRACK() { return getToken(angularParser.OPEN_BRACK, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(angularParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(angularParser.IDENTIFIER, i);
		}
		public TerminalNode CLOSE_BRACK() { return getToken(angularParser.CLOSE_BRACK, 0); }
		public List<TerminalNode> COMMA() { return getTokens(angularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(angularParser.COMMA, i);
		}
		public ImportsComponentPropertyContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterImportsComponentProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitImportsComponentProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitImportsComponentProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TemplateComponentPropertyContext extends ComponentPropertyContext {
		public TerminalNode TEMPLATE() { return getToken(angularParser.TEMPLATE, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public List<TerminalNode> BACKTICK() { return getTokens(angularParser.BACKTICK); }
		public TerminalNode BACKTICK(int i) {
			return getToken(angularParser.BACKTICK, i);
		}
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(angularParser.COMMA, 0); }
		public TemplateComponentPropertyContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterTemplateComponentProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitTemplateComponentProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitTemplateComponentProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StylesComponentPropertyContext extends ComponentPropertyContext {
		public TerminalNode STYLES() { return getToken(angularParser.STYLES, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public List<TerminalNode> BACKTICK() { return getTokens(angularParser.BACKTICK); }
		public TerminalNode BACKTICK(int i) {
			return getToken(angularParser.BACKTICK, i);
		}
		public List<CssContentContext> cssContent() {
			return getRuleContexts(CssContentContext.class);
		}
		public CssContentContext cssContent(int i) {
			return getRuleContext(CssContentContext.class,i);
		}
		public TerminalNode COMMA() { return getToken(angularParser.COMMA, 0); }
		public StylesComponentPropertyContext(ComponentPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterStylesComponentProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitStylesComponentProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitStylesComponentProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentPropertyContext componentProperty() throws RecognitionException {
		ComponentPropertyContext _localctx = new ComponentPropertyContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_componentProperty);
		int _la;
		try {
			int _alt;
			setState(254);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SELECTOR:
				_localctx = new SelectorComponentPropertyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(204);
				match(SELECTOR);
				setState(205);
				match(COLON);
				setState(206);
				match(STRINGQ);
				setState(208);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
				case 1:
					{
					setState(207);
					match(COMMA);
					}
					break;
				}
				}
				break;
			case TEMPLATE:
				_localctx = new TemplateComponentPropertyContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(210);
				match(TEMPLATE);
				setState(211);
				match(COLON);
				setState(212);
				match(BACKTICK);
				setState(216);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==LT) {
					{
					{
					setState(213);
					htmlElement();
					}
					}
					setState(218);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(219);
				match(BACKTICK);
				setState(221);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
				case 1:
					{
					setState(220);
					match(COMMA);
					}
					break;
				}
				}
				break;
			case IMPORTS:
				_localctx = new ImportsComponentPropertyContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(223);
				match(IMPORTS);
				setState(224);
				match(COLON);
				setState(225);
				match(OPEN_BRACK);
				setState(226);
				match(IDENTIFIER);
				setState(231);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(227);
						match(COMMA);
						setState(228);
						match(IDENTIFIER);
						}
						} 
					}
					setState(233);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
				}
				setState(235);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(234);
					match(COMMA);
					}
				}

				setState(237);
				match(CLOSE_BRACK);
				setState(239);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
				case 1:
					{
					setState(238);
					match(COMMA);
					}
					break;
				}
				}
				break;
			case STYLES:
				_localctx = new StylesComponentPropertyContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(241);
				match(STYLES);
				setState(242);
				match(COLON);
				setState(243);
				match(BACKTICK);
				setState(247);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==PARA || _la==STAR || ((((_la - 107)) & ~0x3f) == 0 && ((1L << (_la - 107)) & 1440769L) != 0)) {
					{
					{
					setState(244);
					cssContent();
					}
					}
					setState(249);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(250);
				match(BACKTICK);
				setState(252);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
				case 1:
					{
					setState(251);
					match(COMMA);
					}
					break;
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
	public static class ClassDeclarationContext extends ParserRuleContext {
		public TerminalNode EXPORT() { return getToken(angularParser.EXPORT, 0); }
		public TerminalNode CLASS() { return getToken(angularParser.CLASS, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(angularParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(angularParser.IDENTIFIER, i);
		}
		public TerminalNode OPEN_CURLY() { return getToken(angularParser.OPEN_CURLY, 0); }
		public TerminalNode CLOSE_CURLY() { return getToken(angularParser.CLOSE_CURLY, 0); }
		public TerminalNode EXTENDS() { return getToken(angularParser.EXTENDS, 0); }
		public List<ClassBodyContext> classBody() {
			return getRuleContexts(ClassBodyContext.class);
		}
		public ClassBodyContext classBody(int i) {
			return getRuleContext(ClassBodyContext.class,i);
		}
		public ClassDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterClassDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitClassDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitClassDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassDeclarationContext classDeclaration() throws RecognitionException {
		ClassDeclarationContext _localctx = new ClassDeclarationContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_classDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(256);
			match(EXPORT);
			setState(257);
			match(CLASS);
			setState(258);
			match(IDENTIFIER);
			setState(261);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(259);
				match(EXTENDS);
				setState(260);
				match(IDENTIFIER);
				}
			}

			setState(263);
			match(OPEN_CURLY);
			setState(267);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==INPUT || _la==OUTPUT || _la==IDENTIFIER) {
				{
				{
				setState(264);
				classBody();
				}
				}
				setState(269);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(270);
			match(CLOSE_CURLY);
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
	public static class ClassBodyContext extends ParserRuleContext {
		public PropertyDefinitionContext propertyDefinition() {
			return getRuleContext(PropertyDefinitionContext.class,0);
		}
		public VariableDefinitionContext variableDefinition() {
			return getRuleContext(VariableDefinitionContext.class,0);
		}
		public ArrayDefinitionContext arrayDefinition() {
			return getRuleContext(ArrayDefinitionContext.class,0);
		}
		public MethodDefinitionContext methodDefinition() {
			return getRuleContext(MethodDefinitionContext.class,0);
		}
		public ClassBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterClassBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitClassBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitClassBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyContext classBody() throws RecognitionException {
		ClassBodyContext _localctx = new ClassBodyContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_classBody);
		try {
			setState(276);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(272);
				propertyDefinition();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(273);
				variableDefinition();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(274);
				arrayDefinition();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(275);
				methodDefinition();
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
	public static class VariableDefinitionContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(angularParser.IDENTIFIER, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public TerminalNode NUMBER() { return getToken(angularParser.NUMBER, 0); }
		public TerminalNode NULL() { return getToken(angularParser.NULL, 0); }
		public TerminalNode TRUE() { return getToken(angularParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(angularParser.FALSE, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public TerminalNode ANY() { return getToken(angularParser.ANY, 0); }
		public VariableDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterVariableDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitVariableDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitVariableDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDefinitionContext variableDefinition() throws RecognitionException {
		VariableDefinitionContext _localctx = new VariableDefinitionContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_variableDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(278);
			match(IDENTIFIER);
			setState(281);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(279);
				match(COLON);
				setState(280);
				match(ANY);
				}
			}

			setState(283);
			match(EQ);
			setState(284);
			_la = _input.LA(1);
			if ( !(((((_la - 114)) & ~0x3f) == 0 && ((1L << (_la - 114)) & 6291463L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(285);
			match(SEMICOLON);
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
	public static class ArrayDefinitionContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(angularParser.IDENTIFIER, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode OPEN_BRACK() { return getToken(angularParser.OPEN_BRACK, 0); }
		public TerminalNode CLOSE_BRACK() { return getToken(angularParser.CLOSE_BRACK, 0); }
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public List<ArrayContentContext> arrayContent() {
			return getRuleContexts(ArrayContentContext.class);
		}
		public ArrayContentContext arrayContent(int i) {
			return getRuleContext(ArrayContentContext.class,i);
		}
		public TerminalNode OPEN_CURLY() { return getToken(angularParser.OPEN_CURLY, 0); }
		public TerminalNode CLOSE_CURLY() { return getToken(angularParser.CLOSE_CURLY, 0); }
		public List<ItemContext> item() {
			return getRuleContexts(ItemContext.class);
		}
		public ItemContext item(int i) {
			return getRuleContext(ItemContext.class,i);
		}
		public ArrayDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterArrayDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitArrayDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitArrayDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayDefinitionContext arrayDefinition() throws RecognitionException {
		ArrayDefinitionContext _localctx = new ArrayDefinitionContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_arrayDefinition);
		int _la;
		try {
			setState(309);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,20,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(287);
				match(IDENTIFIER);
				setState(288);
				match(EQ);
				setState(289);
				match(OPEN_BRACK);
				setState(293);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==OPEN_CURLY) {
					{
					{
					setState(290);
					arrayContent();
					}
					}
					setState(295);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(296);
				match(CLOSE_BRACK);
				setState(297);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(298);
				match(IDENTIFIER);
				setState(299);
				match(EQ);
				setState(300);
				match(OPEN_CURLY);
				setState(304);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==IDENTIFIER) {
					{
					{
					setState(301);
					item();
					}
					}
					setState(306);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(307);
				match(CLOSE_CURLY);
				setState(308);
				match(SEMICOLON);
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
	public static class ArrayContentContext extends ParserRuleContext {
		public TerminalNode OPEN_CURLY() { return getToken(angularParser.OPEN_CURLY, 0); }
		public TerminalNode CLOSE_CURLY() { return getToken(angularParser.CLOSE_CURLY, 0); }
		public TerminalNode COMMA() { return getToken(angularParser.COMMA, 0); }
		public List<ItemContext> item() {
			return getRuleContexts(ItemContext.class);
		}
		public ItemContext item(int i) {
			return getRuleContext(ItemContext.class,i);
		}
		public ArrayContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayContent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterArrayContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitArrayContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitArrayContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayContentContext arrayContent() throws RecognitionException {
		ArrayContentContext _localctx = new ArrayContentContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_arrayContent);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(311);
			match(OPEN_CURLY);
			setState(315);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENTIFIER) {
				{
				{
				setState(312);
				item();
				}
				}
				setState(317);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(318);
			match(CLOSE_CURLY);
			setState(319);
			match(COMMA);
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
	public static class ItemContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(angularParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public TerminalNode COMMA() { return getToken(angularParser.COMMA, 0); }
		public ItemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_item; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterItem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitItem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitItem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ItemContext item() throws RecognitionException {
		ItemContext _localctx = new ItemContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_item);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(321);
			match(IDENTIFIER);
			setState(322);
			match(COLON);
			setState(323);
			match(STRINGQ);
			setState(324);
			match(COMMA);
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
	public static class PropertyDefinitionContext extends ParserRuleContext {
		public TerminalNode INPUT() { return getToken(angularParser.INPUT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(angularParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public TerminalNode OPEN_CURLY() { return getToken(angularParser.OPEN_CURLY, 0); }
		public TerminalNode CLOSE_CURLY() { return getToken(angularParser.CLOSE_CURLY, 0); }
		public List<TerminalNode> SEMICOLON() { return getTokens(angularParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(angularParser.SEMICOLON, i);
		}
		public TerminalNode NOT() { return getToken(angularParser.NOT, 0); }
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public TerminalNode OPEN_BRACK() { return getToken(angularParser.OPEN_BRACK, 0); }
		public TerminalNode CLOSE_BRACK() { return getToken(angularParser.CLOSE_BRACK, 0); }
		public TerminalNode OUTPUT() { return getToken(angularParser.OUTPUT, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode NEW() { return getToken(angularParser.NEW, 0); }
		public TerminalNode EventEmitter() { return getToken(angularParser.EventEmitter, 0); }
		public PropertyDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterPropertyDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitPropertyDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitPropertyDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyDefinitionContext propertyDefinition() throws RecognitionException {
		PropertyDefinitionContext _localctx = new PropertyDefinitionContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_propertyDefinition);
		int _la;
		try {
			setState(355);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INPUT:
				enterOuterAlt(_localctx, 1);
				{
				setState(326);
				match(INPUT);
				setState(327);
				match(IDENTIFIER);
				setState(329);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==NOT) {
					{
					setState(328);
					match(NOT);
					}
				}

				setState(331);
				match(COLON);
				setState(332);
				match(OPEN_CURLY);
				setState(341);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==IDENTIFIER) {
					{
					setState(333);
					parameter();
					setState(338);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==SEMICOLON) {
						{
						{
						setState(334);
						match(SEMICOLON);
						setState(335);
						parameter();
						}
						}
						setState(340);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(343);
				match(CLOSE_CURLY);
				setState(346);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==OPEN_BRACK) {
					{
					setState(344);
					match(OPEN_BRACK);
					setState(345);
					match(CLOSE_BRACK);
					}
				}

				setState(348);
				match(SEMICOLON);
				}
				break;
			case OUTPUT:
				enterOuterAlt(_localctx, 2);
				{
				setState(349);
				match(OUTPUT);
				setState(350);
				match(IDENTIFIER);
				setState(351);
				match(EQ);
				setState(352);
				match(NEW);
				setState(353);
				match(EventEmitter);
				setState(354);
				match(SEMICOLON);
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
	public static class MethodDefinitionContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(angularParser.IDENTIFIER, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(angularParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(angularParser.CLOSE_PAREN, 0); }
		public TerminalNode OPEN_CURLY() { return getToken(angularParser.OPEN_CURLY, 0); }
		public TerminalNode CLOSE_CURLY() { return getToken(angularParser.CLOSE_CURLY, 0); }
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<TerminalNode> COMMA() { return getTokens(angularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(angularParser.COMMA, i);
		}
		public MethodDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterMethodDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitMethodDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitMethodDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodDefinitionContext methodDefinition() throws RecognitionException {
		MethodDefinitionContext _localctx = new MethodDefinitionContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_methodDefinition);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(357);
			match(IDENTIFIER);
			setState(358);
			match(OPEN_PAREN);
			setState(367);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(359);
				parameter();
				setState(364);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(360);
					match(COMMA);
					setState(361);
					parameter();
					}
					}
					setState(366);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(369);
			match(CLOSE_PAREN);
			setState(372);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(370);
				match(COLON);
				setState(371);
				type();
				}
			}

			setState(374);
			match(OPEN_CURLY);
			setState(378);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
			while ( _alt!=1 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1+1 ) {
					{
					{
					setState(375);
					matchWildcard();
					}
					} 
				}
				setState(380);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,30,_ctx);
			}
			setState(381);
			match(CLOSE_CURLY);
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
		public TerminalNode NUMBER() { return getToken(angularParser.NUMBER, 0); }
		public TerminalNode STRING() { return getToken(angularParser.STRING, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public TerminalNode ANY() { return getToken(angularParser.ANY, 0); }
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(383);
			_la = _input.LA(1);
			if ( !(_la==ANY || _la==STRING || _la==STRINGQ || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class ParameterContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(angularParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_parameter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(385);
			match(IDENTIFIER);
			setState(386);
			match(COLON);
			setState(387);
			type();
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
	public static class HtmlElementContext extends ParserRuleContext {
		public HtmlElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlElement; }
	 
		public HtmlElementContext() { }
		public void copyFrom(HtmlElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TwoTagsHtmlElementContext extends HtmlElementContext {
		public HtmlTwoTagsContext htmlTwoTags() {
			return getRuleContext(HtmlTwoTagsContext.class,0);
		}
		public TwoTagsHtmlElementContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterTwoTagsHtmlElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitTwoTagsHtmlElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitTwoTagsHtmlElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SelfClosingTagHtmlElementContext extends HtmlElementContext {
		public SelfClosingTagContext selfClosingTag() {
			return getRuleContext(SelfClosingTagContext.class,0);
		}
		public SelfClosingTagHtmlElementContext(HtmlElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterSelfClosingTagHtmlElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitSelfClosingTagHtmlElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitSelfClosingTagHtmlElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlElementContext htmlElement() throws RecognitionException {
		HtmlElementContext _localctx = new HtmlElementContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_htmlElement);
		try {
			setState(391);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,31,_ctx) ) {
			case 1:
				_localctx = new TwoTagsHtmlElementContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(389);
				htmlTwoTags();
				}
				break;
			case 2:
				_localctx = new SelfClosingTagHtmlElementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(390);
				selfClosingTag();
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
	public static class HtmlTwoTagsContext extends ParserRuleContext {
		public OpenTagContext openTag() {
			return getRuleContext(OpenTagContext.class,0);
		}
		public CloseTagContext closeTag() {
			return getRuleContext(CloseTagContext.class,0);
		}
		public List<HtmlContentContext> htmlContent() {
			return getRuleContexts(HtmlContentContext.class);
		}
		public HtmlContentContext htmlContent(int i) {
			return getRuleContext(HtmlContentContext.class,i);
		}
		public HtmlTwoTagsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlTwoTags; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterHtmlTwoTags(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitHtmlTwoTags(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitHtmlTwoTags(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlTwoTagsContext htmlTwoTags() throws RecognitionException {
		HtmlTwoTagsContext _localctx = new HtmlTwoTagsContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_htmlTwoTags);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(393);
			openTag();
			setState(397);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,32,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(394);
					htmlContent();
					}
					} 
				}
				setState(399);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,32,_ctx);
			}
			setState(400);
			closeTag();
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
	public static class OpenTagContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(angularParser.LT, 0); }
		public HtmlComponentContext htmlComponent() {
			return getRuleContext(HtmlComponentContext.class,0);
		}
		public TerminalNode GT() { return getToken(angularParser.GT, 0); }
		public List<AttributesContext> attributes() {
			return getRuleContexts(AttributesContext.class);
		}
		public AttributesContext attributes(int i) {
			return getRuleContext(AttributesContext.class,i);
		}
		public OpenTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_openTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterOpenTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitOpenTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitOpenTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OpenTagContext openTag() throws RecognitionException {
		OpenTagContext _localctx = new OpenTagContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_openTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(402);
			match(LT);
			setState(403);
			htmlComponent();
			setState(407);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 3154944L) != 0) || ((((_la - 100)) & ~0x3f) == 0 && ((1L << (_la - 100)) & 805306373L) != 0)) {
				{
				{
				setState(404);
				attributes();
				}
				}
				setState(409);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(410);
			match(GT);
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
	public static class CloseTagContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(angularParser.LT, 0); }
		public TerminalNode D() { return getToken(angularParser.D, 0); }
		public HtmlComponentContext htmlComponent() {
			return getRuleContext(HtmlComponentContext.class,0);
		}
		public TerminalNode GT() { return getToken(angularParser.GT, 0); }
		public CloseTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_closeTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterCloseTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitCloseTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitCloseTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CloseTagContext closeTag() throws RecognitionException {
		CloseTagContext _localctx = new CloseTagContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_closeTag);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(412);
			match(LT);
			setState(413);
			match(D);
			setState(414);
			htmlComponent();
			setState(415);
			match(GT);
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
	public static class HtmlComponentContext extends ParserRuleContext {
		public HtmlItemContext htmlItem() {
			return getRuleContext(HtmlItemContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(angularParser.IDENTIFIER, 0); }
		public HtmlComponentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlComponent; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterHtmlComponent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitHtmlComponent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitHtmlComponent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlComponentContext htmlComponent() throws RecognitionException {
		HtmlComponentContext _localctx = new HtmlComponentContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_htmlComponent);
		try {
			setState(419);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PARA:
			case SIDEBAR:
			case PRODUCT:
			case UL:
			case LI:
			case MAIN:
			case DIV:
			case BUTTON:
			case TEXTAREA:
			case IMG:
				enterOuterAlt(_localctx, 1);
				{
				setState(417);
				htmlItem();
				}
				break;
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(418);
				match(IDENTIFIER);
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
	public static class SelfClosingTagContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(angularParser.LT, 0); }
		public SelfClosingTagItemsContext selfClosingTagItems() {
			return getRuleContext(SelfClosingTagItemsContext.class,0);
		}
		public TerminalNode D() { return getToken(angularParser.D, 0); }
		public TerminalNode GT() { return getToken(angularParser.GT, 0); }
		public List<AttributesContext> attributes() {
			return getRuleContexts(AttributesContext.class);
		}
		public AttributesContext attributes(int i) {
			return getRuleContext(AttributesContext.class,i);
		}
		public SelfClosingTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selfClosingTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterSelfClosingTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitSelfClosingTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitSelfClosingTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelfClosingTagContext selfClosingTag() throws RecognitionException {
		SelfClosingTagContext _localctx = new SelfClosingTagContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_selfClosingTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(421);
			match(LT);
			setState(422);
			selfClosingTagItems();
			setState(426);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 3154944L) != 0) || ((((_la - 100)) & ~0x3f) == 0 && ((1L << (_la - 100)) & 805306373L) != 0)) {
				{
				{
				setState(423);
				attributes();
				}
				}
				setState(428);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(429);
			match(D);
			setState(430);
			match(GT);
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
	public static class HtmlContentContext extends ParserRuleContext {
		public HtmlContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlContent; }
	 
		public HtmlContentContext() { }
		public void copyFrom(HtmlContentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ElementHtmlContentContext extends HtmlContentContext {
		public HtmlElementContext htmlElement() {
			return getRuleContext(HtmlElementContext.class,0);
		}
		public ElementHtmlContentContext(HtmlContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterElementHtmlContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitElementHtmlContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitElementHtmlContent(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringHtmlContentContext extends HtmlContentContext {
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public StringHtmlContentContext(HtmlContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterStringHtmlContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitStringHtmlContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitStringHtmlContent(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class InterpolationHtmlContentContext extends HtmlContentContext {
		public InterpolationContext interpolation() {
			return getRuleContext(InterpolationContext.class,0);
		}
		public InterpolationHtmlContentContext(HtmlContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterInterpolationHtmlContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitInterpolationHtmlContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitInterpolationHtmlContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlContentContext htmlContent() throws RecognitionException {
		HtmlContentContext _localctx = new HtmlContentContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_htmlContent);
		try {
			setState(435);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LT:
				_localctx = new ElementHtmlContentContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(432);
				htmlElement();
				}
				break;
			case STRINGQ:
				_localctx = new StringHtmlContentContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(433);
				match(STRINGQ);
				}
				break;
			case OPEN_CURLY:
				_localctx = new InterpolationHtmlContentContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(434);
				interpolation();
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
	public static class InterpolationContext extends ParserRuleContext {
		public List<TerminalNode> OPEN_CURLY() { return getTokens(angularParser.OPEN_CURLY); }
		public TerminalNode OPEN_CURLY(int i) {
			return getToken(angularParser.OPEN_CURLY, i);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(angularParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(angularParser.IDENTIFIER, i);
		}
		public TerminalNode DOT() { return getToken(angularParser.DOT, 0); }
		public List<TerminalNode> CLOSE_CURLY() { return getTokens(angularParser.CLOSE_CURLY); }
		public TerminalNode CLOSE_CURLY(int i) {
			return getToken(angularParser.CLOSE_CURLY, i);
		}
		public InterpolationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interpolation; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterInterpolation(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitInterpolation(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitInterpolation(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterpolationContext interpolation() throws RecognitionException {
		InterpolationContext _localctx = new InterpolationContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_interpolation);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(437);
			match(OPEN_CURLY);
			setState(438);
			match(OPEN_CURLY);
			setState(439);
			match(IDENTIFIER);
			setState(440);
			match(DOT);
			setState(441);
			match(IDENTIFIER);
			setState(442);
			match(CLOSE_CURLY);
			setState(443);
			match(CLOSE_CURLY);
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
	public static class AttributesContext extends ParserRuleContext {
		public AttributesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attributes; }
	 
		public AttributesContext() { }
		public void copyFrom(AttributesContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClickAttributeContext extends AttributesContext {
		public ClickContext click() {
			return getRuleContext(ClickContext.class,0);
		}
		public ClickAttributeContext(AttributesContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterClickAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitClickAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitClickAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AcAttributeContext extends AttributesContext {
		public AcContext ac() {
			return getRuleContext(AcContext.class,0);
		}
		public AcAttributeContext(AttributesContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterAcAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitAcAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitAcAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassNameAttributeContext extends AttributesContext {
		public ClassNameContext className() {
			return getRuleContext(ClassNameContext.class,0);
		}
		public ClassNameAttributeContext(AttributesContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterClassNameAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitClassNameAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitClassNameAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionCallAttributeContext extends AttributesContext {
		public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}
		public FunctionCallAttributeContext(AttributesContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterFunctionCallAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitFunctionCallAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitFunctionCallAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForLoopAttributeContext extends AttributesContext {
		public ForLoopContext forLoop() {
			return getRuleContext(ForLoopContext.class,0);
		}
		public ForLoopAttributeContext(AttributesContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterForLoopAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitForLoopAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitForLoopAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SrcAttributeContext extends AttributesContext {
		public SrcContext src() {
			return getRuleContext(SrcContext.class,0);
		}
		public SrcAttributeContext(AttributesContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterSrcAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitSrcAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitSrcAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PlaceholderAttributeContext extends AttributesContext {
		public PlaceholderContext placeholder() {
			return getRuleContext(PlaceholderContext.class,0);
		}
		public PlaceholderAttributeContext(AttributesContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterPlaceholderAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitPlaceholderAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitPlaceholderAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AltAttributeContext extends AttributesContext {
		public AltContext alt() {
			return getRuleContext(AltContext.class,0);
		}
		public AltAttributeContext(AttributesContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterAltAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitAltAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitAltAttribute(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfConditionAttributeContext extends AttributesContext {
		public IfConditionContext ifCondition() {
			return getRuleContext(IfConditionContext.class,0);
		}
		public IfConditionAttributeContext(AttributesContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterIfConditionAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitIfConditionAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitIfConditionAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributesContext attributes() throws RecognitionException {
		AttributesContext _localctx = new AttributesContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_attributes);
		try {
			setState(454);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,37,_ctx) ) {
			case 1:
				_localctx = new ClassNameAttributeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(445);
				className();
				}
				break;
			case 2:
				_localctx = new AltAttributeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(446);
				alt();
				}
				break;
			case 3:
				_localctx = new AcAttributeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(447);
				ac();
				}
				break;
			case 4:
				_localctx = new SrcAttributeContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(448);
				src();
				}
				break;
			case 5:
				_localctx = new IfConditionAttributeContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(449);
				ifCondition();
				}
				break;
			case 6:
				_localctx = new ForLoopAttributeContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(450);
				forLoop();
				}
				break;
			case 7:
				_localctx = new FunctionCallAttributeContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(451);
				functionCall();
				}
				break;
			case 8:
				_localctx = new PlaceholderAttributeContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(452);
				placeholder();
				}
				break;
			case 9:
				_localctx = new ClickAttributeContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(453);
				click();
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
	public static class ClassNameContext extends ParserRuleContext {
		public TerminalNode CLASSNAME() { return getToken(angularParser.CLASSNAME, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public ClassNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_className; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterClassName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitClassName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitClassName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassNameContext className() throws RecognitionException {
		ClassNameContext _localctx = new ClassNameContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_className);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(456);
			match(CLASSNAME);
			setState(457);
			match(EQ);
			setState(458);
			match(STRINGQ);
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
	public static class AltContext extends ParserRuleContext {
		public TerminalNode ALT() { return getToken(angularParser.ALT, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public AltContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_alt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterAlt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitAlt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitAlt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AltContext alt() throws RecognitionException {
		AltContext _localctx = new AltContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_alt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(460);
			match(ALT);
			setState(461);
			match(EQ);
			setState(462);
			match(STRINGQ);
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
	public static class SrcContext extends ParserRuleContext {
		public TerminalNode SRC() { return getToken(angularParser.SRC, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public SrcContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_src; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterSrc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitSrc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitSrc(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SrcContext src() throws RecognitionException {
		SrcContext _localctx = new SrcContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_src);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(464);
			match(SRC);
			setState(465);
			match(EQ);
			setState(466);
			match(STRINGQ);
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
	public static class AcContext extends ParserRuleContext {
		public AcContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ac; }
	 
		public AcContext() { }
		public void copyFrom(AcContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AcSrcContext extends AcContext {
		public TerminalNode OPEN_BRACK() { return getToken(angularParser.OPEN_BRACK, 0); }
		public TerminalNode SRC() { return getToken(angularParser.SRC, 0); }
		public TerminalNode CLOSE_BRACK() { return getToken(angularParser.CLOSE_BRACK, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public AcSrcContext(AcContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterAcSrc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitAcSrc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitAcSrc(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AcIdenContext extends AcContext {
		public TerminalNode OPEN_BRACK() { return getToken(angularParser.OPEN_BRACK, 0); }
		public TerminalNode IDENTIFIER() { return getToken(angularParser.IDENTIFIER, 0); }
		public TerminalNode CLOSE_BRACK() { return getToken(angularParser.CLOSE_BRACK, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public AcIdenContext(AcContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterAcIden(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitAcIden(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitAcIden(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AcContext ac() throws RecognitionException {
		AcContext _localctx = new AcContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_ac);
		try {
			setState(478);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,38,_ctx) ) {
			case 1:
				_localctx = new AcIdenContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(468);
				match(OPEN_BRACK);
				setState(469);
				match(IDENTIFIER);
				setState(470);
				match(CLOSE_BRACK);
				setState(471);
				match(EQ);
				setState(472);
				match(STRINGQ);
				}
				break;
			case 2:
				_localctx = new AcSrcContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(473);
				match(OPEN_BRACK);
				setState(474);
				match(SRC);
				setState(475);
				match(CLOSE_BRACK);
				setState(476);
				match(EQ);
				setState(477);
				match(STRINGQ);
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
	public static class IfConditionContext extends ParserRuleContext {
		public TerminalNode NGIF() { return getToken(angularParser.NGIF, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public IfConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifCondition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterIfCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitIfCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitIfCondition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfConditionContext ifCondition() throws RecognitionException {
		IfConditionContext _localctx = new IfConditionContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_ifCondition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(480);
			match(NGIF);
			setState(481);
			match(EQ);
			setState(482);
			match(STRINGQ);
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
	public static class ForLoopContext extends ParserRuleContext {
		public TerminalNode NGFOR() { return getToken(angularParser.NGFOR, 0); }
		public TerminalNode EQF() { return getToken(angularParser.EQF, 0); }
		public ForEachExpContext forEachExp() {
			return getRuleContext(ForEachExpContext.class,0);
		}
		public TerminalNode OPEN_PAREN() { return getToken(angularParser.OPEN_PAREN, 0); }
		public TerminalNode CLICK() { return getToken(angularParser.CLICK, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(angularParser.CLOSE_PAREN, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public ForLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forLoop; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterForLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitForLoop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitForLoop(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForLoopContext forLoop() throws RecognitionException {
		ForLoopContext _localctx = new ForLoopContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_forLoop);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(484);
			match(NGFOR);
			setState(485);
			match(EQF);
			setState(486);
			forEachExp();
			setState(487);
			match(OPEN_PAREN);
			setState(488);
			match(CLICK);
			setState(489);
			match(CLOSE_PAREN);
			setState(490);
			match(EQ);
			setState(491);
			match(STRINGQ);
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
	public static class ForEachExpContext extends ParserRuleContext {
		public List<TerminalNode> QUOTE() { return getTokens(angularParser.QUOTE); }
		public TerminalNode QUOTE(int i) {
			return getToken(angularParser.QUOTE, i);
		}
		public TerminalNode LET() { return getToken(angularParser.LET, 0); }
		public List<TerminalNode> IDENT() { return getTokens(angularParser.IDENT); }
		public TerminalNode IDENT(int i) {
			return getToken(angularParser.IDENT, i);
		}
		public TerminalNode OF() { return getToken(angularParser.OF, 0); }
		public TerminalNode WSP() { return getToken(angularParser.WSP, 0); }
		public ForEachExpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forEachExp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterForEachExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitForEachExp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitForEachExp(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForEachExpContext forEachExp() throws RecognitionException {
		ForEachExpContext _localctx = new ForEachExpContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_forEachExp);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(493);
			match(QUOTE);
			setState(494);
			match(LET);
			setState(495);
			match(IDENT);
			setState(496);
			match(OF);
			setState(497);
			match(IDENT);
			setState(498);
			match(QUOTE);
			setState(499);
			match(WSP);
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
	public static class FunctionCallContext extends ParserRuleContext {
		public TerminalNode OPEN_PAREN() { return getToken(angularParser.OPEN_PAREN, 0); }
		public TerminalNode IDENTIFIER() { return getToken(angularParser.IDENTIFIER, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(angularParser.CLOSE_PAREN, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public FunctionCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterFunctionCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitFunctionCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionCallContext functionCall() throws RecognitionException {
		FunctionCallContext _localctx = new FunctionCallContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_functionCall);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(501);
			match(OPEN_PAREN);
			setState(502);
			match(IDENTIFIER);
			setState(503);
			match(CLOSE_PAREN);
			setState(504);
			match(EQ);
			setState(505);
			match(STRINGQ);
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
	public static class PlaceholderContext extends ParserRuleContext {
		public TerminalNode PLACEHOLDER() { return getToken(angularParser.PLACEHOLDER, 0); }
		public List<TerminalNode> EQ() { return getTokens(angularParser.EQ); }
		public TerminalNode EQ(int i) {
			return getToken(angularParser.EQ, i);
		}
		public List<TerminalNode> STRINGQ() { return getTokens(angularParser.STRINGQ); }
		public TerminalNode STRINGQ(int i) {
			return getToken(angularParser.STRINGQ, i);
		}
		public TerminalNode OPEN_BRACK() { return getToken(angularParser.OPEN_BRACK, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(angularParser.OPEN_PAREN, 0); }
		public TerminalNode NGMODEL() { return getToken(angularParser.NGMODEL, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(angularParser.CLOSE_PAREN, 0); }
		public TerminalNode CLOSE_BRACK() { return getToken(angularParser.CLOSE_BRACK, 0); }
		public PlaceholderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_placeholder; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterPlaceholder(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitPlaceholder(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitPlaceholder(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PlaceholderContext placeholder() throws RecognitionException {
		PlaceholderContext _localctx = new PlaceholderContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_placeholder);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(507);
			match(PLACEHOLDER);
			setState(508);
			match(EQ);
			setState(509);
			match(STRINGQ);
			setState(510);
			match(OPEN_BRACK);
			setState(511);
			match(OPEN_PAREN);
			setState(512);
			match(NGMODEL);
			setState(513);
			match(CLOSE_PAREN);
			setState(514);
			match(CLOSE_BRACK);
			setState(515);
			match(EQ);
			setState(516);
			match(STRINGQ);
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
	public static class ClickContext extends ParserRuleContext {
		public TerminalNode OPEN_PAREN() { return getToken(angularParser.OPEN_PAREN, 0); }
		public TerminalNode CLICK() { return getToken(angularParser.CLICK, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(angularParser.CLOSE_PAREN, 0); }
		public TerminalNode EQ() { return getToken(angularParser.EQ, 0); }
		public TerminalNode STRINGQ() { return getToken(angularParser.STRINGQ, 0); }
		public ClickContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_click; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterClick(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitClick(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitClick(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClickContext click() throws RecognitionException {
		ClickContext _localctx = new ClickContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_click);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(518);
			match(OPEN_PAREN);
			setState(519);
			match(CLICK);
			setState(520);
			match(CLOSE_PAREN);
			setState(521);
			match(EQ);
			setState(522);
			match(STRINGQ);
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
	public static class HtmlItemContext extends ParserRuleContext {
		public TerminalNode DIV() { return getToken(angularParser.DIV, 0); }
		public TerminalNode PARA() { return getToken(angularParser.PARA, 0); }
		public TerminalNode UL() { return getToken(angularParser.UL, 0); }
		public TerminalNode LI() { return getToken(angularParser.LI, 0); }
		public TerminalNode MAIN() { return getToken(angularParser.MAIN, 0); }
		public TerminalNode IMG() { return getToken(angularParser.IMG, 0); }
		public TerminalNode PRODUCT() { return getToken(angularParser.PRODUCT, 0); }
		public TerminalNode SIDEBAR() { return getToken(angularParser.SIDEBAR, 0); }
		public TerminalNode BUTTON() { return getToken(angularParser.BUTTON, 0); }
		public TerminalNode TEXTAREA() { return getToken(angularParser.TEXTAREA, 0); }
		public HtmlItemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlItem; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterHtmlItem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitHtmlItem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitHtmlItem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlItemContext htmlItem() throws RecognitionException {
		HtmlItemContext _localctx = new HtmlItemContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_htmlItem);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(524);
			_la = _input.LA(1);
			if ( !(_la==PARA || ((((_la - 117)) & ~0x3f) == 0 && ((1L << (_la - 117)) & 1407L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class SelfClosingTagItemsContext extends ParserRuleContext {
		public TerminalNode IMG() { return getToken(angularParser.IMG, 0); }
		public TerminalNode ROUTER_OUTLET() { return getToken(angularParser.ROUTER_OUTLET, 0); }
		public TerminalNode INPUTITEM() { return getToken(angularParser.INPUTITEM, 0); }
		public SelfClosingTagItemsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selfClosingTagItems; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterSelfClosingTagItems(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitSelfClosingTagItems(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitSelfClosingTagItems(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelfClosingTagItemsContext selfClosingTagItems() throws RecognitionException {
		SelfClosingTagItemsContext _localctx = new SelfClosingTagItemsContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_selfClosingTagItems);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(526);
			_la = _input.LA(1);
			if ( !(((((_la - 124)) & ~0x3f) == 0 && ((1L << (_la - 124)) & 13L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class CssContentContext extends ParserRuleContext {
		public CssContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssContent; }
	 
		public CssContentContext() { }
		public void copyFrom(CssContentContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class UniversalSelectorCssContentContext extends CssContentContext {
		public TerminalNode STAR() { return getToken(angularParser.STAR, 0); }
		public TerminalNode OPEN_CURLY() { return getToken(angularParser.OPEN_CURLY, 0); }
		public TerminalNode CLOSE_CURLY() { return getToken(angularParser.CLOSE_CURLY, 0); }
		public List<CssElementContext> cssElement() {
			return getRuleContexts(CssElementContext.class);
		}
		public CssElementContext cssElement(int i) {
			return getRuleContext(CssElementContext.class,i);
		}
		public UniversalSelectorCssContentContext(CssContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterUniversalSelectorCssContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitUniversalSelectorCssContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitUniversalSelectorCssContent(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ElementSelectorCssContentContext extends CssContentContext {
		public List<HtmlItemContext> htmlItem() {
			return getRuleContexts(HtmlItemContext.class);
		}
		public HtmlItemContext htmlItem(int i) {
			return getRuleContext(HtmlItemContext.class,i);
		}
		public TerminalNode OPEN_CURLY() { return getToken(angularParser.OPEN_CURLY, 0); }
		public TerminalNode CLOSE_CURLY() { return getToken(angularParser.CLOSE_CURLY, 0); }
		public List<CssElementContext> cssElement() {
			return getRuleContexts(CssElementContext.class);
		}
		public CssElementContext cssElement(int i) {
			return getRuleContext(CssElementContext.class,i);
		}
		public ElementSelectorCssContentContext(CssContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterElementSelectorCssContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitElementSelectorCssContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitElementSelectorCssContent(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassSelectorCssContentContext extends CssContentContext {
		public TerminalNode DOT() { return getToken(angularParser.DOT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(angularParser.IDENTIFIER, 0); }
		public TerminalNode OPEN_CURLY() { return getToken(angularParser.OPEN_CURLY, 0); }
		public TerminalNode CLOSE_CURLY() { return getToken(angularParser.CLOSE_CURLY, 0); }
		public List<HtmlItemContext> htmlItem() {
			return getRuleContexts(HtmlItemContext.class);
		}
		public HtmlItemContext htmlItem(int i) {
			return getRuleContext(HtmlItemContext.class,i);
		}
		public List<CssElementContext> cssElement() {
			return getRuleContexts(CssElementContext.class);
		}
		public CssElementContext cssElement(int i) {
			return getRuleContext(CssElementContext.class,i);
		}
		public ClassSelectorCssContentContext(CssContentContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterClassSelectorCssContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitClassSelectorCssContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitClassSelectorCssContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssContentContext cssContent() throws RecognitionException {
		CssContentContext _localctx = new CssContentContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_cssContent);
		int _la;
		try {
			setState(569);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STAR:
				_localctx = new UniversalSelectorCssContentContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(528);
				match(STAR);
				setState(529);
				match(OPEN_CURLY);
				setState(533);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 13510798747893760L) != 0)) {
					{
					{
					setState(530);
					cssElement();
					}
					}
					setState(535);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(536);
				match(CLOSE_CURLY);
				}
				break;
			case PARA:
			case SIDEBAR:
			case PRODUCT:
			case UL:
			case LI:
			case MAIN:
			case DIV:
			case BUTTON:
			case TEXTAREA:
			case IMG:
				_localctx = new ElementSelectorCssContentContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(537);
				htmlItem();
				setState(541);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==PARA || ((((_la - 117)) & ~0x3f) == 0 && ((1L << (_la - 117)) & 1407L) != 0)) {
					{
					{
					setState(538);
					htmlItem();
					}
					}
					setState(543);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(544);
				match(OPEN_CURLY);
				setState(548);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 13510798747893760L) != 0)) {
					{
					{
					setState(545);
					cssElement();
					}
					}
					setState(550);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(551);
				match(CLOSE_CURLY);
				}
				break;
			case DOT:
				_localctx = new ClassSelectorCssContentContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(553);
				match(DOT);
				setState(554);
				match(IDENTIFIER);
				setState(558);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==PARA || ((((_la - 117)) & ~0x3f) == 0 && ((1L << (_la - 117)) & 1407L) != 0)) {
					{
					{
					setState(555);
					htmlItem();
					}
					}
					setState(560);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(561);
				match(OPEN_CURLY);
				setState(565);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 13510798747893760L) != 0)) {
					{
					{
					setState(562);
					cssElement();
					}
					}
					setState(567);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(568);
				match(CLOSE_CURLY);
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
	public static class CssElementContext extends ParserRuleContext {
		public MarginPropertyContext marginProperty() {
			return getRuleContext(MarginPropertyContext.class,0);
		}
		public PaddingPropertyContext paddingProperty() {
			return getRuleContext(PaddingPropertyContext.class,0);
		}
		public DisplayPropertyContext displayProperty() {
			return getRuleContext(DisplayPropertyContext.class,0);
		}
		public Flex_growPropertyContext flex_growProperty() {
			return getRuleContext(Flex_growPropertyContext.class,0);
		}
		public HieghtPropertyContext hieghtProperty() {
			return getRuleContext(HieghtPropertyContext.class,0);
		}
		public WidthPropertyContext widthProperty() {
			return getRuleContext(WidthPropertyContext.class,0);
		}
		public Border_radiusPropertyContext border_radiusProperty() {
			return getRuleContext(Border_radiusPropertyContext.class,0);
		}
		public Box_shodowPropertyContext box_shodowProperty() {
			return getRuleContext(Box_shodowPropertyContext.class,0);
		}
		public Flex_directionPropertyContext flex_directionProperty() {
			return getRuleContext(Flex_directionPropertyContext.class,0);
		}
		public Justify_contentPropertyContext justify_contentProperty() {
			return getRuleContext(Justify_contentPropertyContext.class,0);
		}
		public Object_fitPropertyContext object_fitProperty() {
			return getRuleContext(Object_fitPropertyContext.class,0);
		}
		public Font_sizePropertyContext font_sizeProperty() {
			return getRuleContext(Font_sizePropertyContext.class,0);
		}
		public Font_weightPropertyContext font_weightProperty() {
			return getRuleContext(Font_weightPropertyContext.class,0);
		}
		public PositionPropertyContext positionProperty() {
			return getRuleContext(PositionPropertyContext.class,0);
		}
		public RightPropertyContext rightProperty() {
			return getRuleContext(RightPropertyContext.class,0);
		}
		public LeftPropertyContext leftProperty() {
			return getRuleContext(LeftPropertyContext.class,0);
		}
		public TopPropertyContext topProperty() {
			return getRuleContext(TopPropertyContext.class,0);
		}
		public BottomPropertyContext bottomProperty() {
			return getRuleContext(BottomPropertyContext.class,0);
		}
		public List_stylePropertyContext list_styleProperty() {
			return getRuleContext(List_stylePropertyContext.class,0);
		}
		public CursorPropertyContext cursorProperty() {
			return getRuleContext(CursorPropertyContext.class,0);
		}
		public Text_alignPropertyContext text_alignProperty() {
			return getRuleContext(Text_alignPropertyContext.class,0);
		}
		public Align_itemsPropertyContext align_itemsProperty() {
			return getRuleContext(Align_itemsPropertyContext.class,0);
		}
		public Background_colorPropertyContext background_colorProperty() {
			return getRuleContext(Background_colorPropertyContext.class,0);
		}
		public InsetPropertyContext insetProperty() {
			return getRuleContext(InsetPropertyContext.class,0);
		}
		public GapPropertyContext gapProperty() {
			return getRuleContext(GapPropertyContext.class,0);
		}
		public BorderPropertyContext borderProperty() {
			return getRuleContext(BorderPropertyContext.class,0);
		}
		public CssElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterCssElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitCssElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitCssElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssElementContext cssElement() throws RecognitionException {
		CssElementContext _localctx = new CssElementContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_cssElement);
		try {
			setState(597);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MARGIN:
				enterOuterAlt(_localctx, 1);
				{
				setState(571);
				marginProperty();
				}
				break;
			case PADDING:
				enterOuterAlt(_localctx, 2);
				{
				setState(572);
				paddingProperty();
				}
				break;
			case DISPLAY:
				enterOuterAlt(_localctx, 3);
				{
				setState(573);
				displayProperty();
				}
				break;
			case FLEX_GROW:
				enterOuterAlt(_localctx, 4);
				{
				setState(574);
				flex_growProperty();
				}
				break;
			case HEIGHT:
				enterOuterAlt(_localctx, 5);
				{
				setState(575);
				hieghtProperty();
				}
				break;
			case WIDTH:
				enterOuterAlt(_localctx, 6);
				{
				setState(576);
				widthProperty();
				}
				break;
			case BORDER_RADIUS:
				enterOuterAlt(_localctx, 7);
				{
				setState(577);
				border_radiusProperty();
				}
				break;
			case BOX_SHADOW:
				enterOuterAlt(_localctx, 8);
				{
				setState(578);
				box_shodowProperty();
				}
				break;
			case FLEX_DIRECTION:
				enterOuterAlt(_localctx, 9);
				{
				setState(579);
				flex_directionProperty();
				}
				break;
			case JUSTIFY_CONTENT:
				enterOuterAlt(_localctx, 10);
				{
				setState(580);
				justify_contentProperty();
				}
				break;
			case OBJECT_FIT:
				enterOuterAlt(_localctx, 11);
				{
				setState(581);
				object_fitProperty();
				}
				break;
			case FONT_SIZE:
				enterOuterAlt(_localctx, 12);
				{
				setState(582);
				font_sizeProperty();
				}
				break;
			case FONT_WEIGHT:
				enterOuterAlt(_localctx, 13);
				{
				setState(583);
				font_weightProperty();
				}
				break;
			case POSITION:
				enterOuterAlt(_localctx, 14);
				{
				setState(584);
				positionProperty();
				}
				break;
			case RIGHT:
				enterOuterAlt(_localctx, 15);
				{
				setState(585);
				rightProperty();
				}
				break;
			case LEFT:
				enterOuterAlt(_localctx, 16);
				{
				setState(586);
				leftProperty();
				}
				break;
			case TOP:
				enterOuterAlt(_localctx, 17);
				{
				setState(587);
				topProperty();
				}
				break;
			case BOTTOM:
				enterOuterAlt(_localctx, 18);
				{
				setState(588);
				bottomProperty();
				}
				break;
			case LIST_STYLE:
				enterOuterAlt(_localctx, 19);
				{
				setState(589);
				list_styleProperty();
				}
				break;
			case CURSOR:
				enterOuterAlt(_localctx, 20);
				{
				setState(590);
				cursorProperty();
				}
				break;
			case TEXT_ALIGN:
				enterOuterAlt(_localctx, 21);
				{
				setState(591);
				text_alignProperty();
				}
				break;
			case ALIGN_ITEMS:
				enterOuterAlt(_localctx, 22);
				{
				setState(592);
				align_itemsProperty();
				}
				break;
			case BACKGROUND_COLOR:
				enterOuterAlt(_localctx, 23);
				{
				setState(593);
				background_colorProperty();
				}
				break;
			case INSET:
				enterOuterAlt(_localctx, 24);
				{
				setState(594);
				insetProperty();
				}
				break;
			case GAP:
				enterOuterAlt(_localctx, 25);
				{
				setState(595);
				gapProperty();
				}
				break;
			case BORDER:
				enterOuterAlt(_localctx, 26);
				{
				setState(596);
				borderProperty();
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
	public static class MarginPropertyContext extends ParserRuleContext {
		public TerminalNode MARGIN() { return getToken(angularParser.MARGIN, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public List<DimensionContext> dimension() {
			return getRuleContexts(DimensionContext.class);
		}
		public DimensionContext dimension(int i) {
			return getRuleContext(DimensionContext.class,i);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public MarginPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_marginProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterMarginProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitMarginProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitMarginProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MarginPropertyContext marginProperty() throws RecognitionException {
		MarginPropertyContext _localctx = new MarginPropertyContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_marginProperty);
		try {
			setState(618);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,46,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(599);
				match(MARGIN);
				setState(600);
				match(COLON);
				setState(601);
				dimension();
				setState(602);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(604);
				match(MARGIN);
				setState(605);
				match(COLON);
				setState(606);
				dimension();
				setState(607);
				dimension();
				setState(608);
				match(SEMICOLON);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(610);
				match(MARGIN);
				setState(611);
				match(COLON);
				setState(612);
				dimension();
				setState(613);
				dimension();
				setState(614);
				dimension();
				setState(615);
				dimension();
				setState(616);
				match(SEMICOLON);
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
	public static class PaddingPropertyContext extends ParserRuleContext {
		public TerminalNode PADDING() { return getToken(angularParser.PADDING, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public List<DimensionContext> dimension() {
			return getRuleContexts(DimensionContext.class);
		}
		public DimensionContext dimension(int i) {
			return getRuleContext(DimensionContext.class,i);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public PaddingPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_paddingProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterPaddingProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitPaddingProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitPaddingProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PaddingPropertyContext paddingProperty() throws RecognitionException {
		PaddingPropertyContext _localctx = new PaddingPropertyContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_paddingProperty);
		try {
			setState(639);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,47,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(620);
				match(PADDING);
				setState(621);
				match(COLON);
				setState(622);
				dimension();
				setState(623);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(625);
				match(PADDING);
				setState(626);
				match(COLON);
				setState(627);
				dimension();
				setState(628);
				dimension();
				setState(629);
				match(SEMICOLON);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(631);
				match(PADDING);
				setState(632);
				match(COLON);
				setState(633);
				dimension();
				setState(634);
				dimension();
				setState(635);
				dimension();
				setState(636);
				dimension();
				setState(637);
				match(SEMICOLON);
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
	public static class DisplayPropertyContext extends ParserRuleContext {
		public TerminalNode DISPLAY() { return getToken(angularParser.DISPLAY, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public DisplayValueContext displayValue() {
			return getRuleContext(DisplayValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public DisplayPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_displayProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterDisplayProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitDisplayProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitDisplayProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DisplayPropertyContext displayProperty() throws RecognitionException {
		DisplayPropertyContext _localctx = new DisplayPropertyContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_displayProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(641);
			match(DISPLAY);
			setState(642);
			match(COLON);
			setState(643);
			displayValue();
			setState(644);
			match(SEMICOLON);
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
	public static class DisplayValueContext extends ParserRuleContext {
		public TerminalNode FLEX() { return getToken(angularParser.FLEX, 0); }
		public TerminalNode BLOCK() { return getToken(angularParser.BLOCK, 0); }
		public TerminalNode INLINE_BLOCK() { return getToken(angularParser.INLINE_BLOCK, 0); }
		public TerminalNode NONE() { return getToken(angularParser.NONE, 0); }
		public TerminalNode INLINE() { return getToken(angularParser.INLINE, 0); }
		public DisplayValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_displayValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterDisplayValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitDisplayValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitDisplayValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DisplayValueContext displayValue() throws RecognitionException {
		DisplayValueContext _localctx = new DisplayValueContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_displayValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(646);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 544935554911830016L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class Flex_growPropertyContext extends ParserRuleContext {
		public TerminalNode FLEX_GROW() { return getToken(angularParser.FLEX_GROW, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public TerminalNode NUMBER() { return getToken(angularParser.NUMBER, 0); }
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Flex_growPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_flex_growProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterFlex_growProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitFlex_growProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitFlex_growProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Flex_growPropertyContext flex_growProperty() throws RecognitionException {
		Flex_growPropertyContext _localctx = new Flex_growPropertyContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_flex_growProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(648);
			match(FLEX_GROW);
			setState(649);
			match(COLON);
			setState(650);
			match(NUMBER);
			setState(651);
			match(SEMICOLON);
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
	public static class HieghtPropertyContext extends ParserRuleContext {
		public TerminalNode HEIGHT() { return getToken(angularParser.HEIGHT, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public DimensionContext dimension() {
			return getRuleContext(DimensionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public HieghtPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_hieghtProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterHieghtProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitHieghtProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitHieghtProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HieghtPropertyContext hieghtProperty() throws RecognitionException {
		HieghtPropertyContext _localctx = new HieghtPropertyContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_hieghtProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(653);
			match(HEIGHT);
			setState(654);
			match(COLON);
			setState(655);
			dimension();
			setState(656);
			match(SEMICOLON);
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
	public static class WidthPropertyContext extends ParserRuleContext {
		public TerminalNode WIDTH() { return getToken(angularParser.WIDTH, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public DimensionContext dimension() {
			return getRuleContext(DimensionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public WidthPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_widthProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterWidthProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitWidthProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitWidthProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WidthPropertyContext widthProperty() throws RecognitionException {
		WidthPropertyContext _localctx = new WidthPropertyContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_widthProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(658);
			match(WIDTH);
			setState(659);
			match(COLON);
			setState(660);
			dimension();
			setState(661);
			match(SEMICOLON);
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
	public static class Border_radiusPropertyContext extends ParserRuleContext {
		public TerminalNode BORDER_RADIUS() { return getToken(angularParser.BORDER_RADIUS, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Border_radiusPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_border_radiusProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterBorder_radiusProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitBorder_radiusProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitBorder_radiusProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Border_radiusPropertyContext border_radiusProperty() throws RecognitionException {
		Border_radiusPropertyContext _localctx = new Border_radiusPropertyContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_border_radiusProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(663);
			match(BORDER_RADIUS);
			setState(664);
			match(COLON);
			setState(665);
			value();
			setState(666);
			match(SEMICOLON);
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
	public static class Box_shodowPropertyContext extends ParserRuleContext {
		public TerminalNode BOX_SHADOW() { return getToken(angularParser.BOX_SHADOW, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public ColorContext color() {
			return getRuleContext(ColorContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Box_shodowPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_box_shodowProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterBox_shodowProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitBox_shodowProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitBox_shodowProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Box_shodowPropertyContext box_shodowProperty() throws RecognitionException {
		Box_shodowPropertyContext _localctx = new Box_shodowPropertyContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_box_shodowProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(668);
			match(BOX_SHADOW);
			setState(669);
			match(COLON);
			setState(670);
			value();
			setState(671);
			value();
			setState(672);
			value();
			setState(673);
			color();
			setState(674);
			match(SEMICOLON);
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
	public static class Flex_directionPropertyContext extends ParserRuleContext {
		public TerminalNode FLEX_DIRECTION() { return getToken(angularParser.FLEX_DIRECTION, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public Flex_directionValueContext flex_directionValue() {
			return getRuleContext(Flex_directionValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Flex_directionPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_flex_directionProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterFlex_directionProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitFlex_directionProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitFlex_directionProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Flex_directionPropertyContext flex_directionProperty() throws RecognitionException {
		Flex_directionPropertyContext _localctx = new Flex_directionPropertyContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_flex_directionProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(676);
			match(FLEX_DIRECTION);
			setState(677);
			match(COLON);
			setState(678);
			flex_directionValue();
			setState(679);
			match(SEMICOLON);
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
	public static class Justify_contentPropertyContext extends ParserRuleContext {
		public TerminalNode JUSTIFY_CONTENT() { return getToken(angularParser.JUSTIFY_CONTENT, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public Justify_contentValueContext justify_contentValue() {
			return getRuleContext(Justify_contentValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Justify_contentPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_justify_contentProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterJustify_contentProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitJustify_contentProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitJustify_contentProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Justify_contentPropertyContext justify_contentProperty() throws RecognitionException {
		Justify_contentPropertyContext _localctx = new Justify_contentPropertyContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_justify_contentProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(681);
			match(JUSTIFY_CONTENT);
			setState(682);
			match(COLON);
			setState(683);
			justify_contentValue();
			setState(684);
			match(SEMICOLON);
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
	public static class Object_fitPropertyContext extends ParserRuleContext {
		public TerminalNode OBJECT_FIT() { return getToken(angularParser.OBJECT_FIT, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public Object_fitValueContext object_fitValue() {
			return getRuleContext(Object_fitValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Object_fitPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_object_fitProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterObject_fitProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitObject_fitProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitObject_fitProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Object_fitPropertyContext object_fitProperty() throws RecognitionException {
		Object_fitPropertyContext _localctx = new Object_fitPropertyContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_object_fitProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(686);
			match(OBJECT_FIT);
			setState(687);
			match(COLON);
			setState(688);
			object_fitValue();
			setState(689);
			match(SEMICOLON);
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
	public static class Font_sizePropertyContext extends ParserRuleContext {
		public TerminalNode FONT_SIZE() { return getToken(angularParser.FONT_SIZE, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Font_sizePropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_font_sizeProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterFont_sizeProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitFont_sizeProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitFont_sizeProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Font_sizePropertyContext font_sizeProperty() throws RecognitionException {
		Font_sizePropertyContext _localctx = new Font_sizePropertyContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_font_sizeProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(691);
			match(FONT_SIZE);
			setState(692);
			match(COLON);
			setState(693);
			value();
			setState(694);
			match(SEMICOLON);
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
	public static class Font_weightPropertyContext extends ParserRuleContext {
		public TerminalNode FONT_WEIGHT() { return getToken(angularParser.FONT_WEIGHT, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public Font_weightValueContext font_weightValue() {
			return getRuleContext(Font_weightValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Font_weightPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_font_weightProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterFont_weightProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitFont_weightProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitFont_weightProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Font_weightPropertyContext font_weightProperty() throws RecognitionException {
		Font_weightPropertyContext _localctx = new Font_weightPropertyContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_font_weightProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(696);
			match(FONT_WEIGHT);
			setState(697);
			match(COLON);
			setState(698);
			font_weightValue();
			setState(699);
			match(SEMICOLON);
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
	public static class PositionPropertyContext extends ParserRuleContext {
		public TerminalNode POSITION() { return getToken(angularParser.POSITION, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public PositionValueContext positionValue() {
			return getRuleContext(PositionValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public PositionPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_positionProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterPositionProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitPositionProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitPositionProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PositionPropertyContext positionProperty() throws RecognitionException {
		PositionPropertyContext _localctx = new PositionPropertyContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_positionProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(701);
			match(POSITION);
			setState(702);
			match(COLON);
			setState(703);
			positionValue();
			setState(704);
			match(SEMICOLON);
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
	public static class RightPropertyContext extends ParserRuleContext {
		public TerminalNode RIGHT() { return getToken(angularParser.RIGHT, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public RightPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rightProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterRightProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitRightProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitRightProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RightPropertyContext rightProperty() throws RecognitionException {
		RightPropertyContext _localctx = new RightPropertyContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_rightProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(706);
			match(RIGHT);
			setState(707);
			match(COLON);
			setState(708);
			value();
			setState(709);
			match(SEMICOLON);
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
	public static class LeftPropertyContext extends ParserRuleContext {
		public TerminalNode LEFT() { return getToken(angularParser.LEFT, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public LeftPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_leftProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterLeftProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitLeftProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitLeftProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LeftPropertyContext leftProperty() throws RecognitionException {
		LeftPropertyContext _localctx = new LeftPropertyContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_leftProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(711);
			match(LEFT);
			setState(712);
			match(COLON);
			setState(713);
			value();
			setState(714);
			match(SEMICOLON);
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
	public static class TopPropertyContext extends ParserRuleContext {
		public TerminalNode TOP() { return getToken(angularParser.TOP, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public TopPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_topProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterTopProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitTopProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitTopProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TopPropertyContext topProperty() throws RecognitionException {
		TopPropertyContext _localctx = new TopPropertyContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_topProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(716);
			match(TOP);
			setState(717);
			match(COLON);
			setState(718);
			value();
			setState(719);
			match(SEMICOLON);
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
	public static class BottomPropertyContext extends ParserRuleContext {
		public TerminalNode BOTTOM() { return getToken(angularParser.BOTTOM, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public BottomPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bottomProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterBottomProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitBottomProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitBottomProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BottomPropertyContext bottomProperty() throws RecognitionException {
		BottomPropertyContext _localctx = new BottomPropertyContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_bottomProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(721);
			match(BOTTOM);
			setState(722);
			match(COLON);
			setState(723);
			value();
			setState(724);
			match(SEMICOLON);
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
	public static class List_stylePropertyContext extends ParserRuleContext {
		public TerminalNode LIST_STYLE() { return getToken(angularParser.LIST_STYLE, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public List_styleValueContext list_styleValue() {
			return getRuleContext(List_styleValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public List_stylePropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_styleProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterList_styleProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitList_styleProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitList_styleProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_stylePropertyContext list_styleProperty() throws RecognitionException {
		List_stylePropertyContext _localctx = new List_stylePropertyContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_list_styleProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(726);
			match(LIST_STYLE);
			setState(727);
			match(COLON);
			setState(728);
			list_styleValue();
			setState(729);
			match(SEMICOLON);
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
	public static class CursorPropertyContext extends ParserRuleContext {
		public TerminalNode CURSOR() { return getToken(angularParser.CURSOR, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public CursorValueContext cursorValue() {
			return getRuleContext(CursorValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public CursorPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cursorProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterCursorProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitCursorProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitCursorProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CursorPropertyContext cursorProperty() throws RecognitionException {
		CursorPropertyContext _localctx = new CursorPropertyContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_cursorProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(731);
			match(CURSOR);
			setState(732);
			match(COLON);
			setState(733);
			cursorValue();
			setState(734);
			match(SEMICOLON);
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
	public static class Text_alignPropertyContext extends ParserRuleContext {
		public TerminalNode TEXT_ALIGN() { return getToken(angularParser.TEXT_ALIGN, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public Text_alignValueContext text_alignValue() {
			return getRuleContext(Text_alignValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Text_alignPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_text_alignProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterText_alignProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitText_alignProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitText_alignProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Text_alignPropertyContext text_alignProperty() throws RecognitionException {
		Text_alignPropertyContext _localctx = new Text_alignPropertyContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_text_alignProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(736);
			match(TEXT_ALIGN);
			setState(737);
			match(COLON);
			setState(738);
			text_alignValue();
			setState(739);
			match(SEMICOLON);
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
	public static class Align_itemsPropertyContext extends ParserRuleContext {
		public TerminalNode ALIGN_ITEMS() { return getToken(angularParser.ALIGN_ITEMS, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public Align_itemsValueContext align_itemsValue() {
			return getRuleContext(Align_itemsValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Align_itemsPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_align_itemsProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterAlign_itemsProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitAlign_itemsProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitAlign_itemsProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Align_itemsPropertyContext align_itemsProperty() throws RecognitionException {
		Align_itemsPropertyContext _localctx = new Align_itemsPropertyContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_align_itemsProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(741);
			match(ALIGN_ITEMS);
			setState(742);
			match(COLON);
			setState(743);
			align_itemsValue();
			setState(744);
			match(SEMICOLON);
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
	public static class Background_colorPropertyContext extends ParserRuleContext {
		public TerminalNode BACKGROUND_COLOR() { return getToken(angularParser.BACKGROUND_COLOR, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public ColorContext color() {
			return getRuleContext(ColorContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public Background_colorPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_background_colorProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterBackground_colorProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitBackground_colorProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitBackground_colorProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Background_colorPropertyContext background_colorProperty() throws RecognitionException {
		Background_colorPropertyContext _localctx = new Background_colorPropertyContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_background_colorProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(746);
			match(BACKGROUND_COLOR);
			setState(747);
			match(COLON);
			setState(748);
			color();
			setState(749);
			match(SEMICOLON);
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
	public static class InsetPropertyContext extends ParserRuleContext {
		public TerminalNode INSET() { return getToken(angularParser.INSET, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public TerminalNode NUMBER() { return getToken(angularParser.NUMBER, 0); }
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public InsetPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_insetProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterInsetProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitInsetProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitInsetProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InsetPropertyContext insetProperty() throws RecognitionException {
		InsetPropertyContext _localctx = new InsetPropertyContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_insetProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(751);
			match(INSET);
			setState(752);
			match(COLON);
			setState(753);
			match(NUMBER);
			setState(754);
			match(SEMICOLON);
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
	public static class GapPropertyContext extends ParserRuleContext {
		public TerminalNode GAP() { return getToken(angularParser.GAP, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public GapPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_gapProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterGapProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitGapProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitGapProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GapPropertyContext gapProperty() throws RecognitionException {
		GapPropertyContext _localctx = new GapPropertyContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_gapProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(756);
			match(GAP);
			setState(757);
			match(COLON);
			setState(758);
			value();
			setState(759);
			match(SEMICOLON);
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
	public static class BorderPropertyContext extends ParserRuleContext {
		public TerminalNode BORDER() { return getToken(angularParser.BORDER, 0); }
		public TerminalNode COLON() { return getToken(angularParser.COLON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode SOLID() { return getToken(angularParser.SOLID, 0); }
		public ColorContext color() {
			return getRuleContext(ColorContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(angularParser.SEMICOLON, 0); }
		public BorderPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_borderProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterBorderProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitBorderProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitBorderProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BorderPropertyContext borderProperty() throws RecognitionException {
		BorderPropertyContext _localctx = new BorderPropertyContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_borderProperty);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(761);
			match(BORDER);
			setState(762);
			match(COLON);
			setState(763);
			value();
			setState(764);
			match(SOLID);
			setState(765);
			color();
			setState(766);
			match(SEMICOLON);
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
	public static class Align_itemsValueContext extends ParserRuleContext {
		public TerminalNode FLEX_START() { return getToken(angularParser.FLEX_START, 0); }
		public TerminalNode FLEX_END() { return getToken(angularParser.FLEX_END, 0); }
		public TerminalNode CENTER() { return getToken(angularParser.CENTER, 0); }
		public TerminalNode START() { return getToken(angularParser.START, 0); }
		public TerminalNode END() { return getToken(angularParser.END, 0); }
		public Align_itemsValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_align_itemsValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterAlign_itemsValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitAlign_itemsValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitAlign_itemsValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Align_itemsValueContext align_itemsValue() throws RecognitionException {
		Align_itemsValueContext _localctx = new Align_itemsValueContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_align_itemsValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(768);
			_la = _input.LA(1);
			if ( !(((((_la - 77)) & ~0x3f) == 0 && ((1L << (_la - 77)) & 1572871L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class DimensionContext extends ParserRuleContext {
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public TerminalNode AUTO() { return getToken(angularParser.AUTO, 0); }
		public DimensionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dimension; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterDimension(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitDimension(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitDimension(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DimensionContext dimension() throws RecognitionException {
		DimensionContext _localctx = new DimensionContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_dimension);
		try {
			setState(772);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				enterOuterAlt(_localctx, 1);
				{
				setState(770);
				value();
				}
				break;
			case AUTO:
				enterOuterAlt(_localctx, 2);
				{
				setState(771);
				match(AUTO);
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
	public static class ColorContext extends ParserRuleContext {
		public TerminalNode WHITE() { return getToken(angularParser.WHITE, 0); }
		public TerminalNode BLACK() { return getToken(angularParser.BLACK, 0); }
		public TerminalNode GRAY() { return getToken(angularParser.GRAY, 0); }
		public TerminalNode GREEN() { return getToken(angularParser.GREEN, 0); }
		public TerminalNode BLUE() { return getToken(angularParser.BLUE, 0); }
		public TerminalNode RED() { return getToken(angularParser.RED, 0); }
		public ColorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_color; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterColor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitColor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitColor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ColorContext color() throws RecognitionException {
		ColorContext _localctx = new ColorContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_color);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(774);
			_la = _input.LA(1);
			if ( !(((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 63L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class Flex_directionValueContext extends ParserRuleContext {
		public TerminalNode COLUMN() { return getToken(angularParser.COLUMN, 0); }
		public TerminalNode ROW() { return getToken(angularParser.ROW, 0); }
		public TerminalNode ROW_REVERSE() { return getToken(angularParser.ROW_REVERSE, 0); }
		public TerminalNode COLUMN_REVERSE() { return getToken(angularParser.COLUMN_REVERSE, 0); }
		public Flex_directionValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_flex_directionValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterFlex_directionValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitFlex_directionValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitFlex_directionValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Flex_directionValueContext flex_directionValue() throws RecognitionException {
		Flex_directionValueContext _localctx = new Flex_directionValueContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_flex_directionValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(776);
			_la = _input.LA(1);
			if ( !(((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 15L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class Justify_contentValueContext extends ParserRuleContext {
		public TerminalNode CENTER() { return getToken(angularParser.CENTER, 0); }
		public TerminalNode FLEX_START() { return getToken(angularParser.FLEX_START, 0); }
		public TerminalNode FLEX_END() { return getToken(angularParser.FLEX_END, 0); }
		public TerminalNode SPACE_BETWEEN() { return getToken(angularParser.SPACE_BETWEEN, 0); }
		public TerminalNode SPACE_AROUND() { return getToken(angularParser.SPACE_AROUND, 0); }
		public Justify_contentValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_justify_contentValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterJustify_contentValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitJustify_contentValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitJustify_contentValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Justify_contentValueContext justify_contentValue() throws RecognitionException {
		Justify_contentValueContext _localctx = new Justify_contentValueContext(_ctx, getState());
		enterRule(_localctx, 138, RULE_justify_contentValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(778);
			_la = _input.LA(1);
			if ( !(((((_la - 77)) & ~0x3f) == 0 && ((1L << (_la - 77)) & 31L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class Object_fitValueContext extends ParserRuleContext {
		public TerminalNode FILL() { return getToken(angularParser.FILL, 0); }
		public TerminalNode CONTAIN() { return getToken(angularParser.CONTAIN, 0); }
		public TerminalNode COVER() { return getToken(angularParser.COVER, 0); }
		public TerminalNode NONE() { return getToken(angularParser.NONE, 0); }
		public Object_fitValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_object_fitValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterObject_fitValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitObject_fitValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitObject_fitValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Object_fitValueContext object_fitValue() throws RecognitionException {
		Object_fitValueContext _localctx = new Object_fitValueContext(_ctx, getState());
		enterRule(_localctx, 140, RULE_object_fitValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(780);
			_la = _input.LA(1);
			if ( !(((((_la - 57)) & ~0x3f) == 0 && ((1L << (_la - 57)) & 234881025L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class Font_weightValueContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(angularParser.NUMBER, 0); }
		public TerminalNode NORMAL() { return getToken(angularParser.NORMAL, 0); }
		public TerminalNode BOLD() { return getToken(angularParser.BOLD, 0); }
		public Font_weightValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_font_weightValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterFont_weightValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitFont_weightValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitFont_weightValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Font_weightValueContext font_weightValue() throws RecognitionException {
		Font_weightValueContext _localctx = new Font_weightValueContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_font_weightValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(782);
			_la = _input.LA(1);
			if ( !(((((_la - 85)) & ~0x3f) == 0 && ((1L << (_la - 85)) & 2251799813685251L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class PositionValueContext extends ParserRuleContext {
		public TerminalNode STATIC() { return getToken(angularParser.STATIC, 0); }
		public TerminalNode RELATIVE() { return getToken(angularParser.RELATIVE, 0); }
		public TerminalNode FIXED() { return getToken(angularParser.FIXED, 0); }
		public TerminalNode ABSOLUTE() { return getToken(angularParser.ABSOLUTE, 0); }
		public PositionValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_positionValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterPositionValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitPositionValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitPositionValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PositionValueContext positionValue() throws RecognitionException {
		PositionValueContext _localctx = new PositionValueContext(_ctx, getState());
		enterRule(_localctx, 144, RULE_positionValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(784);
			_la = _input.LA(1);
			if ( !(((((_la - 87)) & ~0x3f) == 0 && ((1L << (_la - 87)) & 15L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class List_styleValueContext extends ParserRuleContext {
		public TerminalNode NONE() { return getToken(angularParser.NONE, 0); }
		public TerminalNode CIRCLE() { return getToken(angularParser.CIRCLE, 0); }
		public TerminalNode SQUARE() { return getToken(angularParser.SQUARE, 0); }
		public List_styleValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_list_styleValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterList_styleValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitList_styleValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitList_styleValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final List_styleValueContext list_styleValue() throws RecognitionException {
		List_styleValueContext _localctx = new List_styleValueContext(_ctx, getState());
		enterRule(_localctx, 146, RULE_list_styleValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(786);
			_la = _input.LA(1);
			if ( !(((((_la - 57)) & ~0x3f) == 0 && ((1L << (_la - 57)) & 412316860417L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class CursorValueContext extends ParserRuleContext {
		public TerminalNode AUTO() { return getToken(angularParser.AUTO, 0); }
		public TerminalNode DEFAULT() { return getToken(angularParser.DEFAULT, 0); }
		public TerminalNode POINTER() { return getToken(angularParser.POINTER, 0); }
		public TerminalNode MOVE() { return getToken(angularParser.MOVE, 0); }
		public CursorValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cursorValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterCursorValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitCursorValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitCursorValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CursorValueContext cursorValue() throws RecognitionException {
		CursorValueContext _localctx = new CursorValueContext(_ctx, getState());
		enterRule(_localctx, 148, RULE_cursorValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(788);
			_la = _input.LA(1);
			if ( !(((((_la - 59)) & ~0x3f) == 0 && ((1L << (_la - 59)) & 30064771073L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class Text_alignValueContext extends ParserRuleContext {
		public TerminalNode LEFT() { return getToken(angularParser.LEFT, 0); }
		public TerminalNode RIGHT() { return getToken(angularParser.RIGHT, 0); }
		public TerminalNode CENTER() { return getToken(angularParser.CENTER, 0); }
		public TerminalNode START() { return getToken(angularParser.START, 0); }
		public TerminalNode END() { return getToken(angularParser.END, 0); }
		public Text_alignValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_text_alignValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterText_alignValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitText_alignValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitText_alignValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Text_alignValueContext text_alignValue() throws RecognitionException {
		Text_alignValueContext _localctx = new Text_alignValueContext(_ctx, getState());
		enterRule(_localctx, 150, RULE_text_alignValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(790);
			_la = _input.LA(1);
			if ( !(((((_la - 41)) & ~0x3f) == 0 && ((1L << (_la - 41)) & 108086459776368643L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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
	public static class ValueContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(angularParser.NUMBER, 0); }
		public UnitContext unit() {
			return getRuleContext(UnitContext.class,0);
		}
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 152, RULE_value);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(792);
			match(NUMBER);
			setState(794);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 60)) & ~0x3f) == 0 && ((1L << (_la - 60)) & 63L) != 0)) {
				{
				setState(793);
				unit();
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
	public static class UnitContext extends ParserRuleContext {
		public TerminalNode PX() { return getToken(angularParser.PX, 0); }
		public TerminalNode EM() { return getToken(angularParser.EM, 0); }
		public TerminalNode REM() { return getToken(angularParser.REM, 0); }
		public TerminalNode VH() { return getToken(angularParser.VH, 0); }
		public TerminalNode VW() { return getToken(angularParser.VW, 0); }
		public TerminalNode PERCENT() { return getToken(angularParser.PERCENT, 0); }
		public UnitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).enterUnit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof angularParserListener ) ((angularParserListener)listener).exitUnit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof angularParserVisitor ) return ((angularParserVisitor<? extends T>)visitor).visitUnit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnitContext unit() throws RecognitionException {
		UnitContext _localctx = new UnitContext(_ctx, getState());
		enterRule(_localctx, 154, RULE_unit);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(796);
			_la = _input.LA(1);
			if ( !(((((_la - 60)) & ~0x3f) == 0 && ((1L << (_la - 60)) & 63L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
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

	public static final String _serializedATN =
		"\u0004\u0001\u008e\u031f\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007"+
		"\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007"+
		"\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007"+
		"\u0018\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007"+
		"\u001b\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007"+
		"\u001e\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007"+
		"\"\u0002#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007"+
		"\'\u0002(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007"+
		",\u0002-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u0007"+
		"1\u00022\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u0007"+
		"6\u00027\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007"+
		";\u0002<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007"+
		"@\u0002A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0002E\u0007"+
		"E\u0002F\u0007F\u0002G\u0007G\u0002H\u0007H\u0002I\u0007I\u0002J\u0007"+
		"J\u0002K\u0007K\u0002L\u0007L\u0002M\u0007M\u0001\u0000\u0005\u0000\u009e"+
		"\b\u0000\n\u0000\f\u0000\u00a1\t\u0000\u0001\u0000\u0005\u0000\u00a4\b"+
		"\u0000\n\u0000\f\u0000\u00a7\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001\u00b0\b\u0001"+
		"\n\u0001\f\u0001\u00b3\t\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0002\u0003\u0002\u00bb\b\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0005\u0003\u00c5\b\u0003\n\u0003\f\u0003\u00c8\t\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0003\u0004\u00d1\b\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0005\u0004\u00d7\b\u0004\n\u0004\f\u0004\u00da\t\u0004\u0001\u0004\u0001"+
		"\u0004\u0003\u0004\u00de\b\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0005\u0004\u00e6\b\u0004\n\u0004\f\u0004"+
		"\u00e9\t\u0004\u0001\u0004\u0003\u0004\u00ec\b\u0004\u0001\u0004\u0001"+
		"\u0004\u0003\u0004\u00f0\b\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0005\u0004\u00f6\b\u0004\n\u0004\f\u0004\u00f9\t\u0004\u0001\u0004"+
		"\u0001\u0004\u0003\u0004\u00fd\b\u0004\u0003\u0004\u00ff\b\u0004\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u0106"+
		"\b\u0005\u0001\u0005\u0001\u0005\u0005\u0005\u010a\b\u0005\n\u0005\f\u0005"+
		"\u010d\t\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0003\u0006\u0115\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u011a\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b\u0124\b\b\n\b\f\b\u0127\t\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b\u012f\b\b\n\b\f\b\u0132"+
		"\t\b\u0001\b\u0001\b\u0003\b\u0136\b\b\u0001\t\u0001\t\u0005\t\u013a\b"+
		"\t\n\t\f\t\u013d\t\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u014a\b\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b"+
		"\u0151\b\u000b\n\u000b\f\u000b\u0154\t\u000b\u0003\u000b\u0156\b\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u015b\b\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0003\u000b\u0164\b\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0005"+
		"\f\u016b\b\f\n\f\f\f\u016e\t\f\u0003\f\u0170\b\f\u0001\f\u0001\f\u0001"+
		"\f\u0003\f\u0175\b\f\u0001\f\u0001\f\u0005\f\u0179\b\f\n\f\f\f\u017c\t"+
		"\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000f\u0001\u000f\u0003\u000f\u0188\b\u000f\u0001\u0010"+
		"\u0001\u0010\u0005\u0010\u018c\b\u0010\n\u0010\f\u0010\u018f\t\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0005\u0011\u0196"+
		"\b\u0011\n\u0011\f\u0011\u0199\t\u0011\u0001\u0011\u0001\u0011\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013"+
		"\u0003\u0013\u01a4\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0005\u0014"+
		"\u01a9\b\u0014\n\u0014\f\u0014\u01ac\t\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u01b4\b\u0015\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0003\u0017\u01c7"+
		"\b\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0003\u001b\u01df"+
		"\b\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001"+
		"\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001 \u0001"+
		" \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001\"\u0001\"\u0001#\u0001#\u0001$\u0001$\u0001"+
		"$\u0005$\u0214\b$\n$\f$\u0217\t$\u0001$\u0001$\u0001$\u0005$\u021c\b$"+
		"\n$\f$\u021f\t$\u0001$\u0001$\u0005$\u0223\b$\n$\f$\u0226\t$\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0005$\u022d\b$\n$\f$\u0230\t$\u0001$\u0001$\u0005"+
		"$\u0234\b$\n$\f$\u0237\t$\u0001$\u0003$\u023a\b$\u0001%\u0001%\u0001%"+
		"\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0003%\u0256\b%\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0001&\u0001&\u0003&\u026b\b&\u0001\'\u0001\'\u0001\'"+
		"\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0003\'\u0280"+
		"\b\'\u0001(\u0001(\u0001(\u0001(\u0001(\u0001)\u0001)\u0001*\u0001*\u0001"+
		"*\u0001*\u0001*\u0001+\u0001+\u0001+\u0001+\u0001+\u0001,\u0001,\u0001"+
		",\u0001,\u0001,\u0001-\u0001-\u0001-\u0001-\u0001-\u0001.\u0001.\u0001"+
		".\u0001.\u0001.\u0001.\u0001.\u0001.\u0001/\u0001/\u0001/\u0001/\u0001"+
		"/\u00010\u00010\u00010\u00010\u00010\u00011\u00011\u00011\u00011\u0001"+
		"1\u00012\u00012\u00012\u00012\u00012\u00013\u00013\u00013\u00013\u0001"+
		"3\u00014\u00014\u00014\u00014\u00014\u00015\u00015\u00015\u00015\u0001"+
		"5\u00016\u00016\u00016\u00016\u00016\u00017\u00017\u00017\u00017\u0001"+
		"7\u00018\u00018\u00018\u00018\u00018\u00019\u00019\u00019\u00019\u0001"+
		"9\u0001:\u0001:\u0001:\u0001:\u0001:\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001<\u0001<\u0001<\u0001<\u0001<\u0001=\u0001=\u0001=\u0001=\u0001"+
		"=\u0001>\u0001>\u0001>\u0001>\u0001>\u0001?\u0001?\u0001?\u0001?\u0001"+
		"?\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001A\u0001A\u0001"+
		"B\u0001B\u0003B\u0305\bB\u0001C\u0001C\u0001D\u0001D\u0001E\u0001E\u0001"+
		"F\u0001F\u0001G\u0001G\u0001H\u0001H\u0001I\u0001I\u0001J\u0001J\u0001"+
		"K\u0001K\u0001L\u0001L\u0003L\u031b\bL\u0001M\u0001M\u0001M\u0001\u017a"+
		"\u0000N\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018"+
		"\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080"+
		"\u0082\u0084\u0086\u0088\u008a\u008c\u008e\u0090\u0092\u0094\u0096\u0098"+
		"\u009a\u0000\u0010\u0002\u0000rt\u0087\u0088\u0003\u0000\u0010\u0010\u0019"+
		"\u0019\u0087\u0088\u0004\u0000\u0011\u0011u{}}\u007f\u007f\u0002\u0000"+
		"||~\u007f\u0002\u0000447:\u0002\u0000MO`a\u0001\u0000CH\u0001\u0000IL"+
		"\u0001\u0000MQ\u0002\u000099RT\u0002\u0000UV\u0088\u0088\u0001\u0000W"+
		"Z\u0002\u000099^_\u0002\u0000;;[]\u0003\u0000)*MM`a\u0001\u0000<A\u0329"+
		"\u0000\u009f\u0001\u0000\u0000\u0000\u0002\u00aa\u0001\u0000\u0000\u0000"+
		"\u0004\u00ba\u0001\u0000\u0000\u0000\u0006\u00be\u0001\u0000\u0000\u0000"+
		"\b\u00fe\u0001\u0000\u0000\u0000\n\u0100\u0001\u0000\u0000\u0000\f\u0114"+
		"\u0001\u0000\u0000\u0000\u000e\u0116\u0001\u0000\u0000\u0000\u0010\u0135"+
		"\u0001\u0000\u0000\u0000\u0012\u0137\u0001\u0000\u0000\u0000\u0014\u0141"+
		"\u0001\u0000\u0000\u0000\u0016\u0163\u0001\u0000\u0000\u0000\u0018\u0165"+
		"\u0001\u0000\u0000\u0000\u001a\u017f\u0001\u0000\u0000\u0000\u001c\u0181"+
		"\u0001\u0000\u0000\u0000\u001e\u0187\u0001\u0000\u0000\u0000 \u0189\u0001"+
		"\u0000\u0000\u0000\"\u0192\u0001\u0000\u0000\u0000$\u019c\u0001\u0000"+
		"\u0000\u0000&\u01a3\u0001\u0000\u0000\u0000(\u01a5\u0001\u0000\u0000\u0000"+
		"*\u01b3\u0001\u0000\u0000\u0000,\u01b5\u0001\u0000\u0000\u0000.\u01c6"+
		"\u0001\u0000\u0000\u00000\u01c8\u0001\u0000\u0000\u00002\u01cc\u0001\u0000"+
		"\u0000\u00004\u01d0\u0001\u0000\u0000\u00006\u01de\u0001\u0000\u0000\u0000"+
		"8\u01e0\u0001\u0000\u0000\u0000:\u01e4\u0001\u0000\u0000\u0000<\u01ed"+
		"\u0001\u0000\u0000\u0000>\u01f5\u0001\u0000\u0000\u0000@\u01fb\u0001\u0000"+
		"\u0000\u0000B\u0206\u0001\u0000\u0000\u0000D\u020c\u0001\u0000\u0000\u0000"+
		"F\u020e\u0001\u0000\u0000\u0000H\u0239\u0001\u0000\u0000\u0000J\u0255"+
		"\u0001\u0000\u0000\u0000L\u026a\u0001\u0000\u0000\u0000N\u027f\u0001\u0000"+
		"\u0000\u0000P\u0281\u0001\u0000\u0000\u0000R\u0286\u0001\u0000\u0000\u0000"+
		"T\u0288\u0001\u0000\u0000\u0000V\u028d\u0001\u0000\u0000\u0000X\u0292"+
		"\u0001\u0000\u0000\u0000Z\u0297\u0001\u0000\u0000\u0000\\\u029c\u0001"+
		"\u0000\u0000\u0000^\u02a4\u0001\u0000\u0000\u0000`\u02a9\u0001\u0000\u0000"+
		"\u0000b\u02ae\u0001\u0000\u0000\u0000d\u02b3\u0001\u0000\u0000\u0000f"+
		"\u02b8\u0001\u0000\u0000\u0000h\u02bd\u0001\u0000\u0000\u0000j\u02c2\u0001"+
		"\u0000\u0000\u0000l\u02c7\u0001\u0000\u0000\u0000n\u02cc\u0001\u0000\u0000"+
		"\u0000p\u02d1\u0001\u0000\u0000\u0000r\u02d6\u0001\u0000\u0000\u0000t"+
		"\u02db\u0001\u0000\u0000\u0000v\u02e0\u0001\u0000\u0000\u0000x\u02e5\u0001"+
		"\u0000\u0000\u0000z\u02ea\u0001\u0000\u0000\u0000|\u02ef\u0001\u0000\u0000"+
		"\u0000~\u02f4\u0001\u0000\u0000\u0000\u0080\u02f9\u0001\u0000\u0000\u0000"+
		"\u0082\u0300\u0001\u0000\u0000\u0000\u0084\u0304\u0001\u0000\u0000\u0000"+
		"\u0086\u0306\u0001\u0000\u0000\u0000\u0088\u0308\u0001\u0000\u0000\u0000"+
		"\u008a\u030a\u0001\u0000\u0000\u0000\u008c\u030c\u0001\u0000\u0000\u0000"+
		"\u008e\u030e\u0001\u0000\u0000\u0000\u0090\u0310\u0001\u0000\u0000\u0000"+
		"\u0092\u0312\u0001\u0000\u0000\u0000\u0094\u0314\u0001\u0000\u0000\u0000"+
		"\u0096\u0316\u0001\u0000\u0000\u0000\u0098\u0318\u0001\u0000\u0000\u0000"+
		"\u009a\u031c\u0001\u0000\u0000\u0000\u009c\u009e\u0003\u0002\u0001\u0000"+
		"\u009d\u009c\u0001\u0000\u0000\u0000\u009e\u00a1\u0001\u0000\u0000\u0000"+
		"\u009f\u009d\u0001\u0000\u0000\u0000\u009f\u00a0\u0001\u0000\u0000\u0000"+
		"\u00a0\u00a5\u0001\u0000\u0000\u0000\u00a1\u009f\u0001\u0000\u0000\u0000"+
		"\u00a2\u00a4\u0003\u0004\u0002\u0000\u00a3\u00a2\u0001\u0000\u0000\u0000"+
		"\u00a4\u00a7\u0001\u0000\u0000\u0000\u00a5\u00a3\u0001\u0000\u0000\u0000"+
		"\u00a5\u00a6\u0001\u0000\u0000\u0000\u00a6\u00a8\u0001\u0000\u0000\u0000"+
		"\u00a7\u00a5\u0001\u0000\u0000\u0000\u00a8\u00a9\u0005\u0000\u0000\u0001"+
		"\u00a9\u0001\u0001\u0000\u0000\u0000\u00aa\u00ab\u0005\u0001\u0000\u0000"+
		"\u00ab\u00ac\u0005b\u0000\u0000\u00ac\u00b1\u0005\u0086\u0000\u0000\u00ad"+
		"\u00ae\u0005j\u0000\u0000\u00ae\u00b0\u0005\u0086\u0000\u0000\u00af\u00ad"+
		"\u0001\u0000\u0000\u0000\u00b0\u00b3\u0001\u0000\u0000\u0000\u00b1\u00af"+
		"\u0001\u0000\u0000\u0000\u00b1\u00b2\u0001\u0000\u0000\u0000\u00b2\u00b4"+
		"\u0001\u0000\u0000\u0000\u00b3\u00b1\u0001\u0000\u0000\u0000\u00b4\u00b5"+
		"\u0005c\u0000\u0000\u00b5\u00b6\u0005\u0002\u0000\u0000\u00b6\u00b7\u0005"+
		"\u0087\u0000\u0000\u00b7\u00b8\u0005h\u0000\u0000\u00b8\u0003\u0001\u0000"+
		"\u0000\u0000\u00b9\u00bb\u0003\u0006\u0003\u0000\u00ba\u00b9\u0001\u0000"+
		"\u0000\u0000\u00ba\u00bb\u0001\u0000\u0000\u0000\u00bb\u00bc\u0001\u0000"+
		"\u0000\u0000\u00bc\u00bd\u0003\n\u0005\u0000\u00bd\u0005\u0001\u0000\u0000"+
		"\u0000\u00be\u00bf\u0005\u0003\u0000\u0000\u00bf\u00c0\u0005d\u0000\u0000"+
		"\u00c0\u00c1\u0005b\u0000\u0000\u00c1\u00c6\u0003\b\u0004\u0000\u00c2"+
		"\u00c3\u0005j\u0000\u0000\u00c3\u00c5\u0003\b\u0004\u0000\u00c4\u00c2"+
		"\u0001\u0000\u0000\u0000\u00c5\u00c8\u0001\u0000\u0000\u0000\u00c6\u00c4"+
		"\u0001\u0000\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000\u0000\u00c7\u00c9"+
		"\u0001\u0000\u0000\u0000\u00c8\u00c6\u0001\u0000\u0000\u0000\u00c9\u00ca"+
		"\u0005c\u0000\u0000\u00ca\u00cb\u0005e\u0000\u0000\u00cb\u0007\u0001\u0000"+
		"\u0000\u0000\u00cc\u00cd\u0005\u0004\u0000\u0000\u00cd\u00ce\u0005i\u0000"+
		"\u0000\u00ce\u00d0\u0005\u0087\u0000\u0000\u00cf\u00d1\u0005j\u0000\u0000"+
		"\u00d0\u00cf\u0001\u0000\u0000\u0000\u00d0\u00d1\u0001\u0000\u0000\u0000"+
		"\u00d1\u00ff\u0001\u0000\u0000\u0000\u00d2\u00d3\u0005\u0006\u0000\u0000"+
		"\u00d3\u00d4\u0005i\u0000\u0000\u00d4\u00d8\u0005p\u0000\u0000\u00d5\u00d7"+
		"\u0003\u001e\u000f\u0000\u00d6\u00d5\u0001\u0000\u0000\u0000\u00d7\u00da"+
		"\u0001\u0000\u0000\u0000\u00d8\u00d6\u0001\u0000\u0000\u0000\u00d8\u00d9"+
		"\u0001\u0000\u0000\u0000\u00d9\u00db\u0001\u0000\u0000\u0000\u00da\u00d8"+
		"\u0001\u0000\u0000\u0000\u00db\u00dd\u0005p\u0000\u0000\u00dc\u00de\u0005"+
		"j\u0000\u0000\u00dd\u00dc\u0001\u0000\u0000\u0000\u00dd\u00de\u0001\u0000"+
		"\u0000\u0000\u00de\u00ff\u0001\u0000\u0000\u0000\u00df\u00e0\u0005\u0005"+
		"\u0000\u0000\u00e0\u00e1\u0005i\u0000\u0000\u00e1\u00e2\u0005f\u0000\u0000"+
		"\u00e2\u00e7\u0005\u0086\u0000\u0000\u00e3\u00e4\u0005j\u0000\u0000\u00e4"+
		"\u00e6\u0005\u0086\u0000\u0000\u00e5\u00e3\u0001\u0000\u0000\u0000\u00e6"+
		"\u00e9\u0001\u0000\u0000\u0000\u00e7\u00e5\u0001\u0000\u0000\u0000\u00e7"+
		"\u00e8\u0001\u0000\u0000\u0000\u00e8\u00eb\u0001\u0000\u0000\u0000\u00e9"+
		"\u00e7\u0001\u0000\u0000\u0000\u00ea\u00ec\u0005j\u0000\u0000\u00eb\u00ea"+
		"\u0001\u0000\u0000\u0000\u00eb\u00ec\u0001\u0000\u0000\u0000\u00ec\u00ed"+
		"\u0001\u0000\u0000\u0000\u00ed\u00ef\u0005g\u0000\u0000\u00ee\u00f0\u0005"+
		"j\u0000\u0000\u00ef\u00ee\u0001\u0000\u0000\u0000\u00ef\u00f0\u0001\u0000"+
		"\u0000\u0000\u00f0\u00ff\u0001\u0000\u0000\u0000\u00f1\u00f2\u0005\u0007"+
		"\u0000\u0000\u00f2\u00f3\u0005i\u0000\u0000\u00f3\u00f7\u0005p\u0000\u0000"+
		"\u00f4\u00f6\u0003H$\u0000\u00f5\u00f4\u0001\u0000\u0000\u0000\u00f6\u00f9"+
		"\u0001\u0000\u0000\u0000\u00f7\u00f5\u0001\u0000\u0000\u0000\u00f7\u00f8"+
		"\u0001\u0000\u0000\u0000\u00f8\u00fa\u0001\u0000\u0000\u0000\u00f9\u00f7"+
		"\u0001\u0000\u0000\u0000\u00fa\u00fc\u0005p\u0000\u0000\u00fb\u00fd\u0005"+
		"j\u0000\u0000\u00fc\u00fb\u0001\u0000\u0000\u0000\u00fc\u00fd\u0001\u0000"+
		"\u0000\u0000\u00fd\u00ff\u0001\u0000\u0000\u0000\u00fe\u00cc\u0001\u0000"+
		"\u0000\u0000\u00fe\u00d2\u0001\u0000\u0000\u0000\u00fe\u00df\u0001\u0000"+
		"\u0000\u0000\u00fe\u00f1\u0001\u0000\u0000\u0000\u00ff\t\u0001\u0000\u0000"+
		"\u0000\u0100\u0101\u0005\u000b\u0000\u0000\u0101\u0102\u0005\f\u0000\u0000"+
		"\u0102\u0105\u0005\u0086\u0000\u0000\u0103\u0104\u0005\u000e\u0000\u0000"+
		"\u0104\u0106\u0005\u0086\u0000\u0000\u0105\u0103\u0001\u0000\u0000\u0000"+
		"\u0105\u0106\u0001\u0000\u0000\u0000\u0106\u0107\u0001\u0000\u0000\u0000"+
		"\u0107\u010b\u0005b\u0000\u0000\u0108\u010a\u0003\f\u0006\u0000\u0109"+
		"\u0108\u0001\u0000\u0000\u0000\u010a\u010d\u0001\u0000\u0000\u0000\u010b"+
		"\u0109\u0001\u0000\u0000\u0000\u010b\u010c\u0001\u0000\u0000\u0000\u010c"+
		"\u010e\u0001\u0000\u0000\u0000\u010d\u010b\u0001\u0000\u0000\u0000\u010e"+
		"\u010f\u0005c\u0000\u0000\u010f\u000b\u0001\u0000\u0000\u0000\u0110\u0115"+
		"\u0003\u0016\u000b\u0000\u0111\u0115\u0003\u000e\u0007\u0000\u0112\u0115"+
		"\u0003\u0010\b\u0000\u0113\u0115\u0003\u0018\f\u0000\u0114\u0110\u0001"+
		"\u0000\u0000\u0000\u0114\u0111\u0001\u0000\u0000\u0000\u0114\u0112\u0001"+
		"\u0000\u0000\u0000\u0114\u0113\u0001\u0000\u0000\u0000\u0115\r\u0001\u0000"+
		"\u0000\u0000\u0116\u0119\u0005\u0086\u0000\u0000\u0117\u0118\u0005i\u0000"+
		"\u0000\u0118\u011a\u0005\u0010\u0000\u0000\u0119\u0117\u0001\u0000\u0000"+
		"\u0000\u0119\u011a\u0001\u0000\u0000\u0000\u011a\u011b\u0001\u0000\u0000"+
		"\u0000\u011b\u011c\u0005l\u0000\u0000\u011c\u011d\u0007\u0000\u0000\u0000"+
		"\u011d\u011e\u0005h\u0000\u0000\u011e\u000f\u0001\u0000\u0000\u0000\u011f"+
		"\u0120\u0005\u0086\u0000\u0000\u0120\u0121\u0005l\u0000\u0000\u0121\u0125"+
		"\u0005f\u0000\u0000\u0122\u0124\u0003\u0012\t\u0000\u0123\u0122\u0001"+
		"\u0000\u0000\u0000\u0124\u0127\u0001\u0000\u0000\u0000\u0125\u0123\u0001"+
		"\u0000\u0000\u0000\u0125\u0126\u0001\u0000\u0000\u0000\u0126\u0128\u0001"+
		"\u0000\u0000\u0000\u0127\u0125\u0001\u0000\u0000\u0000\u0128\u0129\u0005"+
		"g\u0000\u0000\u0129\u0136\u0005h\u0000\u0000\u012a\u012b\u0005\u0086\u0000"+
		"\u0000\u012b\u012c\u0005l\u0000\u0000\u012c\u0130\u0005b\u0000\u0000\u012d"+
		"\u012f\u0003\u0014\n\u0000\u012e\u012d\u0001\u0000\u0000\u0000\u012f\u0132"+
		"\u0001\u0000\u0000\u0000\u0130\u012e\u0001\u0000\u0000\u0000\u0130\u0131"+
		"\u0001\u0000\u0000\u0000\u0131\u0133\u0001\u0000\u0000\u0000\u0132\u0130"+
		"\u0001\u0000\u0000\u0000\u0133\u0134\u0005c\u0000\u0000\u0134\u0136\u0005"+
		"h\u0000\u0000\u0135\u011f\u0001\u0000\u0000\u0000\u0135\u012a\u0001\u0000"+
		"\u0000\u0000\u0136\u0011\u0001\u0000\u0000\u0000\u0137\u013b\u0005b\u0000"+
		"\u0000\u0138\u013a\u0003\u0014\n\u0000\u0139\u0138\u0001\u0000\u0000\u0000"+
		"\u013a\u013d\u0001\u0000\u0000\u0000\u013b\u0139\u0001\u0000\u0000\u0000"+
		"\u013b\u013c\u0001\u0000\u0000\u0000\u013c\u013e\u0001\u0000\u0000\u0000"+
		"\u013d\u013b\u0001\u0000\u0000\u0000\u013e\u013f\u0005c\u0000\u0000\u013f"+
		"\u0140\u0005j\u0000\u0000\u0140\u0013\u0001\u0000\u0000\u0000\u0141\u0142"+
		"\u0005\u0086\u0000\u0000\u0142\u0143\u0005i\u0000\u0000\u0143\u0144\u0005"+
		"\u0087\u0000\u0000\u0144\u0145\u0005j\u0000\u0000\u0145\u0015\u0001\u0000"+
		"\u0000\u0000\u0146\u0147\u0005\b\u0000\u0000\u0147\u0149\u0005\u0086\u0000"+
		"\u0000\u0148\u014a\u0005\u0085\u0000\u0000\u0149\u0148\u0001\u0000\u0000"+
		"\u0000\u0149\u014a\u0001\u0000\u0000\u0000\u014a\u014b\u0001\u0000\u0000"+
		"\u0000\u014b\u014c\u0005i\u0000\u0000\u014c\u0155\u0005b\u0000\u0000\u014d"+
		"\u0152\u0003\u001c\u000e\u0000\u014e\u014f\u0005h\u0000\u0000\u014f\u0151"+
		"\u0003\u001c\u000e\u0000\u0150\u014e\u0001\u0000\u0000\u0000\u0151\u0154"+
		"\u0001\u0000\u0000\u0000\u0152\u0150\u0001\u0000\u0000\u0000\u0152\u0153"+
		"\u0001\u0000\u0000\u0000\u0153\u0156\u0001\u0000\u0000\u0000\u0154\u0152"+
		"\u0001\u0000\u0000\u0000\u0155\u014d\u0001\u0000\u0000\u0000\u0155\u0156"+
		"\u0001\u0000\u0000\u0000\u0156\u0157\u0001\u0000\u0000\u0000\u0157\u015a"+
		"\u0005c\u0000\u0000\u0158\u0159\u0005f\u0000\u0000\u0159\u015b\u0005g"+
		"\u0000\u0000\u015a\u0158\u0001\u0000\u0000\u0000\u015a\u015b\u0001\u0000"+
		"\u0000\u0000\u015b\u015c\u0001\u0000\u0000\u0000\u015c\u0164\u0005h\u0000"+
		"\u0000\u015d\u015e\u0005\t\u0000\u0000\u015e\u015f\u0005\u0086\u0000\u0000"+
		"\u015f\u0160\u0005l\u0000\u0000\u0160\u0161\u0005\u000f\u0000\u0000\u0161"+
		"\u0162\u0005\u0018\u0000\u0000\u0162\u0164\u0005h\u0000\u0000\u0163\u0146"+
		"\u0001\u0000\u0000\u0000\u0163\u015d\u0001\u0000\u0000\u0000\u0164\u0017"+
		"\u0001\u0000\u0000\u0000\u0165\u0166\u0005\u0086\u0000\u0000\u0166\u016f"+
		"\u0005d\u0000\u0000\u0167\u016c\u0003\u001c\u000e\u0000\u0168\u0169\u0005"+
		"j\u0000\u0000\u0169\u016b\u0003\u001c\u000e\u0000\u016a\u0168\u0001\u0000"+
		"\u0000\u0000\u016b\u016e\u0001\u0000\u0000\u0000\u016c\u016a\u0001\u0000"+
		"\u0000\u0000\u016c\u016d\u0001\u0000\u0000\u0000\u016d\u0170\u0001\u0000"+
		"\u0000\u0000\u016e\u016c\u0001\u0000\u0000\u0000\u016f\u0167\u0001\u0000"+
		"\u0000\u0000\u016f\u0170\u0001\u0000\u0000\u0000\u0170\u0171\u0001\u0000"+
		"\u0000\u0000\u0171\u0174\u0005e\u0000\u0000\u0172\u0173\u0005i\u0000\u0000"+
		"\u0173\u0175\u0003\u001a\r\u0000\u0174\u0172\u0001\u0000\u0000\u0000\u0174"+
		"\u0175\u0001\u0000\u0000\u0000\u0175\u0176\u0001\u0000\u0000\u0000\u0176"+
		"\u017a\u0005b\u0000\u0000\u0177\u0179\t\u0000\u0000\u0000\u0178\u0177"+
		"\u0001\u0000\u0000\u0000\u0179\u017c\u0001\u0000\u0000\u0000\u017a\u017b"+
		"\u0001\u0000\u0000\u0000\u017a\u0178\u0001\u0000\u0000\u0000\u017b\u017d"+
		"\u0001\u0000\u0000\u0000\u017c\u017a\u0001\u0000\u0000\u0000\u017d\u017e"+
		"\u0005c\u0000\u0000\u017e\u0019\u0001\u0000\u0000\u0000\u017f\u0180\u0007"+
		"\u0001\u0000\u0000\u0180\u001b\u0001\u0000\u0000\u0000\u0181\u0182\u0005"+
		"\u0086\u0000\u0000\u0182\u0183\u0005i\u0000\u0000\u0183\u0184\u0003\u001a"+
		"\r\u0000\u0184\u001d\u0001\u0000\u0000\u0000\u0185\u0188\u0003 \u0010"+
		"\u0000\u0186\u0188\u0003(\u0014\u0000\u0187\u0185\u0001\u0000\u0000\u0000"+
		"\u0187\u0186\u0001\u0000\u0000\u0000\u0188\u001f\u0001\u0000\u0000\u0000"+
		"\u0189\u018d\u0003\"\u0011\u0000\u018a\u018c\u0003*\u0015\u0000\u018b"+
		"\u018a\u0001\u0000\u0000\u0000\u018c\u018f\u0001\u0000\u0000\u0000\u018d"+
		"\u018b\u0001\u0000\u0000\u0000\u018d\u018e\u0001\u0000\u0000\u0000\u018e"+
		"\u0190\u0001\u0000\u0000\u0000\u018f\u018d\u0001\u0000\u0000\u0000\u0190"+
		"\u0191\u0003$\u0012\u0000\u0191!\u0001\u0000\u0000\u0000\u0192\u0193\u0005"+
		"n\u0000\u0000\u0193\u0197\u0003&\u0013\u0000\u0194\u0196\u0003.\u0017"+
		"\u0000\u0195\u0194\u0001\u0000\u0000\u0000\u0196\u0199\u0001\u0000\u0000"+
		"\u0000\u0197\u0195\u0001\u0000\u0000\u0000\u0197\u0198\u0001\u0000\u0000"+
		"\u0000\u0198\u019a\u0001\u0000\u0000\u0000\u0199\u0197\u0001\u0000\u0000"+
		"\u0000\u019a\u019b\u0005o\u0000\u0000\u019b#\u0001\u0000\u0000\u0000\u019c"+
		"\u019d\u0005n\u0000\u0000\u019d\u019e\u0005q\u0000\u0000\u019e\u019f\u0003"+
		"&\u0013\u0000\u019f\u01a0\u0005o\u0000\u0000\u01a0%\u0001\u0000\u0000"+
		"\u0000\u01a1\u01a4\u0003D\"\u0000\u01a2\u01a4\u0005\u0086\u0000\u0000"+
		"\u01a3\u01a1\u0001\u0000\u0000\u0000\u01a3\u01a2\u0001\u0000\u0000\u0000"+
		"\u01a4\'\u0001\u0000\u0000\u0000\u01a5\u01a6\u0005n\u0000\u0000\u01a6"+
		"\u01aa\u0003F#\u0000\u01a7\u01a9\u0003.\u0017\u0000\u01a8\u01a7\u0001"+
		"\u0000\u0000\u0000\u01a9\u01ac\u0001\u0000\u0000\u0000\u01aa\u01a8\u0001"+
		"\u0000\u0000\u0000\u01aa\u01ab\u0001\u0000\u0000\u0000\u01ab\u01ad\u0001"+
		"\u0000\u0000\u0000\u01ac\u01aa\u0001\u0000\u0000\u0000\u01ad\u01ae\u0005"+
		"q\u0000\u0000\u01ae\u01af\u0005o\u0000\u0000\u01af)\u0001\u0000\u0000"+
		"\u0000\u01b0\u01b4\u0003\u001e\u000f\u0000\u01b1\u01b4\u0005\u0087\u0000"+
		"\u0000\u01b2\u01b4\u0003,\u0016\u0000\u01b3\u01b0\u0001\u0000\u0000\u0000"+
		"\u01b3\u01b1\u0001\u0000\u0000\u0000\u01b3\u01b2\u0001\u0000\u0000\u0000"+
		"\u01b4+\u0001\u0000\u0000\u0000\u01b5\u01b6\u0005b\u0000\u0000\u01b6\u01b7"+
		"\u0005b\u0000\u0000\u01b7\u01b8\u0005\u0086\u0000\u0000\u01b8\u01b9\u0005"+
		"k\u0000\u0000\u01b9\u01ba\u0005\u0086\u0000\u0000\u01ba\u01bb\u0005c\u0000"+
		"\u0000\u01bb\u01bc\u0005c\u0000\u0000\u01bc-\u0001\u0000\u0000\u0000\u01bd"+
		"\u01c7\u00030\u0018\u0000\u01be\u01c7\u00032\u0019\u0000\u01bf\u01c7\u0003"+
		"6\u001b\u0000\u01c0\u01c7\u00034\u001a\u0000\u01c1\u01c7\u00038\u001c"+
		"\u0000\u01c2\u01c7\u0003:\u001d\u0000\u01c3\u01c7\u0003>\u001f\u0000\u01c4"+
		"\u01c7\u0003@ \u0000\u01c5\u01c7\u0003B!\u0000\u01c6\u01bd\u0001\u0000"+
		"\u0000\u0000\u01c6\u01be\u0001\u0000\u0000\u0000\u01c6\u01bf\u0001\u0000"+
		"\u0000\u0000\u01c6\u01c0\u0001\u0000\u0000\u0000\u01c6\u01c1\u0001\u0000"+
		"\u0000\u0000\u01c6\u01c2\u0001\u0000\u0000\u0000\u01c6\u01c3\u0001\u0000"+
		"\u0000\u0000\u01c6\u01c4\u0001\u0000\u0000\u0000\u01c6\u01c5\u0001\u0000"+
		"\u0000\u0000\u01c7/\u0001\u0000\u0000\u0000\u01c8\u01c9\u0005\r\u0000"+
		"\u0000\u01c9\u01ca\u0005l\u0000\u0000\u01ca\u01cb\u0005\u0087\u0000\u0000"+
		"\u01cb1\u0001\u0000\u0000\u0000\u01cc\u01cd\u0005\u0080\u0000\u0000\u01cd"+
		"\u01ce\u0005l\u0000\u0000\u01ce\u01cf\u0005\u0087\u0000\u0000\u01cf3\u0001"+
		"\u0000\u0000\u0000\u01d0\u01d1\u0005\u0081\u0000\u0000\u01d1\u01d2\u0005"+
		"l\u0000\u0000\u01d2\u01d3\u0005\u0087\u0000\u0000\u01d35\u0001\u0000\u0000"+
		"\u0000\u01d4\u01d5\u0005f\u0000\u0000\u01d5\u01d6\u0005\u0086\u0000\u0000"+
		"\u01d6\u01d7\u0005g\u0000\u0000\u01d7\u01d8\u0005l\u0000\u0000\u01d8\u01df"+
		"\u0005\u0087\u0000\u0000\u01d9\u01da\u0005f\u0000\u0000\u01da\u01db\u0005"+
		"\u0081\u0000\u0000\u01db\u01dc\u0005g\u0000\u0000\u01dc\u01dd\u0005l\u0000"+
		"\u0000\u01dd\u01df\u0005\u0087\u0000\u0000\u01de\u01d4\u0001\u0000\u0000"+
		"\u0000\u01de\u01d9\u0001\u0000\u0000\u0000\u01df7\u0001\u0000\u0000\u0000"+
		"\u01e0\u01e1\u0005\u0014\u0000\u0000\u01e1\u01e2\u0005l\u0000\u0000\u01e2"+
		"\u01e3\u0005\u0087\u0000\u0000\u01e39\u0001\u0000\u0000\u0000\u01e4\u01e5"+
		"\u0005\u0015\u0000\u0000\u01e5\u01e6\u0005\u0089\u0000\u0000\u01e6\u01e7"+
		"\u0003<\u001e\u0000\u01e7\u01e8\u0005d\u0000\u0000\u01e8\u01e9\u0005\u0017"+
		"\u0000\u0000\u01e9\u01ea\u0005e\u0000\u0000\u01ea\u01eb\u0005l\u0000\u0000"+
		"\u01eb\u01ec\u0005\u0087\u0000\u0000\u01ec;\u0001\u0000\u0000\u0000\u01ed"+
		"\u01ee\u0005\u008d\u0000\u0000\u01ee\u01ef\u0005\u008a\u0000\u0000\u01ef"+
		"\u01f0\u0005\u008c\u0000\u0000\u01f0\u01f1\u0005\u008b\u0000\u0000\u01f1"+
		"\u01f2\u0005\u008c\u0000\u0000\u01f2\u01f3\u0005\u008d\u0000\u0000\u01f3"+
		"\u01f4\u0005\u008e\u0000\u0000\u01f4=\u0001\u0000\u0000\u0000\u01f5\u01f6"+
		"\u0005d\u0000\u0000\u01f6\u01f7\u0005\u0086\u0000\u0000\u01f7\u01f8\u0005"+
		"e\u0000\u0000\u01f8\u01f9\u0005l\u0000\u0000\u01f9\u01fa\u0005\u0087\u0000"+
		"\u0000\u01fa?\u0001\u0000\u0000\u0000\u01fb\u01fc\u0005\n\u0000\u0000"+
		"\u01fc\u01fd\u0005l\u0000\u0000\u01fd\u01fe\u0005\u0087\u0000\u0000\u01fe"+
		"\u01ff\u0005f\u0000\u0000\u01ff\u0200\u0005d\u0000\u0000\u0200\u0201\u0005"+
		"\u0016\u0000\u0000\u0201\u0202\u0005e\u0000\u0000\u0202\u0203\u0005g\u0000"+
		"\u0000\u0203\u0204\u0005l\u0000\u0000\u0204\u0205\u0005\u0087\u0000\u0000"+
		"\u0205A\u0001\u0000\u0000\u0000\u0206\u0207\u0005d\u0000\u0000\u0207\u0208"+
		"\u0005\u0017\u0000\u0000\u0208\u0209\u0005e\u0000\u0000\u0209\u020a\u0005"+
		"l\u0000\u0000\u020a\u020b\u0005\u0087\u0000\u0000\u020bC\u0001\u0000\u0000"+
		"\u0000\u020c\u020d\u0007\u0002\u0000\u0000\u020dE\u0001\u0000\u0000\u0000"+
		"\u020e\u020f\u0007\u0003\u0000\u0000\u020fG\u0001\u0000\u0000\u0000\u0210"+
		"\u0211\u0005\u001a\u0000\u0000\u0211\u0215\u0005b\u0000\u0000\u0212\u0214"+
		"\u0003J%\u0000\u0213\u0212\u0001\u0000\u0000\u0000\u0214\u0217\u0001\u0000"+
		"\u0000\u0000\u0215\u0213\u0001\u0000\u0000\u0000\u0215\u0216\u0001\u0000"+
		"\u0000\u0000\u0216\u0218\u0001\u0000\u0000\u0000\u0217\u0215\u0001\u0000"+
		"\u0000\u0000\u0218\u023a\u0005c\u0000\u0000\u0219\u021d\u0003D\"\u0000"+
		"\u021a\u021c\u0003D\"\u0000\u021b\u021a\u0001\u0000\u0000\u0000\u021c"+
		"\u021f\u0001\u0000\u0000\u0000\u021d\u021b\u0001\u0000\u0000\u0000\u021d"+
		"\u021e\u0001\u0000\u0000\u0000\u021e\u0220\u0001\u0000\u0000\u0000\u021f"+
		"\u021d\u0001\u0000\u0000\u0000\u0220\u0224\u0005b\u0000\u0000\u0221\u0223"+
		"\u0003J%\u0000\u0222\u0221\u0001\u0000\u0000\u0000\u0223\u0226\u0001\u0000"+
		"\u0000\u0000\u0224\u0222\u0001\u0000\u0000\u0000\u0224\u0225\u0001\u0000"+
		"\u0000\u0000\u0225\u0227\u0001\u0000\u0000\u0000\u0226\u0224\u0001\u0000"+
		"\u0000\u0000\u0227\u0228\u0005c\u0000\u0000\u0228\u023a\u0001\u0000\u0000"+
		"\u0000\u0229\u022a\u0005k\u0000\u0000\u022a\u022e\u0005\u0086\u0000\u0000"+
		"\u022b\u022d\u0003D\"\u0000\u022c\u022b\u0001\u0000\u0000\u0000\u022d"+
		"\u0230\u0001\u0000\u0000\u0000\u022e\u022c\u0001\u0000\u0000\u0000\u022e"+
		"\u022f\u0001\u0000\u0000\u0000\u022f\u0231\u0001\u0000\u0000\u0000\u0230"+
		"\u022e\u0001\u0000\u0000\u0000\u0231\u0235\u0005b\u0000\u0000\u0232\u0234"+
		"\u0003J%\u0000\u0233\u0232\u0001\u0000\u0000\u0000\u0234\u0237\u0001\u0000"+
		"\u0000\u0000\u0235\u0233\u0001\u0000\u0000\u0000\u0235\u0236\u0001\u0000"+
		"\u0000\u0000\u0236\u0238\u0001\u0000\u0000\u0000\u0237\u0235\u0001\u0000"+
		"\u0000\u0000\u0238\u023a\u0005c\u0000\u0000\u0239\u0210\u0001\u0000\u0000"+
		"\u0000\u0239\u0219\u0001\u0000\u0000\u0000\u0239\u0229\u0001\u0000\u0000"+
		"\u0000\u023aI\u0001\u0000\u0000\u0000\u023b\u0256\u0003L&\u0000\u023c"+
		"\u0256\u0003N\'\u0000\u023d\u0256\u0003P(\u0000\u023e\u0256\u0003T*\u0000"+
		"\u023f\u0256\u0003V+\u0000\u0240\u0256\u0003X,\u0000\u0241\u0256\u0003"+
		"Z-\u0000\u0242\u0256\u0003\\.\u0000\u0243\u0256\u0003^/\u0000\u0244\u0256"+
		"\u0003`0\u0000\u0245\u0256\u0003b1\u0000\u0246\u0256\u0003d2\u0000\u0247"+
		"\u0256\u0003f3\u0000\u0248\u0256\u0003h4\u0000\u0249\u0256\u0003j5\u0000"+
		"\u024a\u0256\u0003l6\u0000\u024b\u0256\u0003n7\u0000\u024c\u0256\u0003"+
		"p8\u0000\u024d\u0256\u0003r9\u0000\u024e\u0256\u0003t:\u0000\u024f\u0256"+
		"\u0003v;\u0000\u0250\u0256\u0003x<\u0000\u0251\u0256\u0003z=\u0000\u0252"+
		"\u0256\u0003|>\u0000\u0253\u0256\u0003~?\u0000\u0254\u0256\u0003\u0080"+
		"@\u0000\u0255\u023b\u0001\u0000\u0000\u0000\u0255\u023c\u0001\u0000\u0000"+
		"\u0000\u0255\u023d\u0001\u0000\u0000\u0000\u0255\u023e\u0001\u0000\u0000"+
		"\u0000\u0255\u023f\u0001\u0000\u0000\u0000\u0255\u0240\u0001\u0000\u0000"+
		"\u0000\u0255\u0241\u0001\u0000\u0000\u0000\u0255\u0242\u0001\u0000\u0000"+
		"\u0000\u0255\u0243\u0001\u0000\u0000\u0000\u0255\u0244\u0001\u0000\u0000"+
		"\u0000\u0255\u0245\u0001\u0000\u0000\u0000\u0255\u0246\u0001\u0000\u0000"+
		"\u0000\u0255\u0247\u0001\u0000\u0000\u0000\u0255\u0248\u0001\u0000\u0000"+
		"\u0000\u0255\u0249\u0001\u0000\u0000\u0000\u0255\u024a\u0001\u0000\u0000"+
		"\u0000\u0255\u024b\u0001\u0000\u0000\u0000\u0255\u024c\u0001\u0000\u0000"+
		"\u0000\u0255\u024d\u0001\u0000\u0000\u0000\u0255\u024e\u0001\u0000\u0000"+
		"\u0000\u0255\u024f\u0001\u0000\u0000\u0000\u0255\u0250\u0001\u0000\u0000"+
		"\u0000\u0255\u0251\u0001\u0000\u0000\u0000\u0255\u0252\u0001\u0000\u0000"+
		"\u0000\u0255\u0253\u0001\u0000\u0000\u0000\u0255\u0254\u0001\u0000\u0000"+
		"\u0000\u0256K\u0001\u0000\u0000\u0000\u0257\u0258\u0005\u001b\u0000\u0000"+
		"\u0258\u0259\u0005i\u0000\u0000\u0259\u025a\u0003\u0084B\u0000\u025a\u025b"+
		"\u0005h\u0000\u0000\u025b\u026b\u0001\u0000\u0000\u0000\u025c\u025d\u0005"+
		"\u001b\u0000\u0000\u025d\u025e\u0005i\u0000\u0000\u025e\u025f\u0003\u0084"+
		"B\u0000\u025f\u0260\u0003\u0084B\u0000\u0260\u0261\u0005h\u0000\u0000"+
		"\u0261\u026b\u0001\u0000\u0000\u0000\u0262\u0263\u0005\u001b\u0000\u0000"+
		"\u0263\u0264\u0005i\u0000\u0000\u0264\u0265\u0003\u0084B\u0000\u0265\u0266"+
		"\u0003\u0084B\u0000\u0266\u0267\u0003\u0084B\u0000\u0267\u0268\u0003\u0084"+
		"B\u0000\u0268\u0269\u0005h\u0000\u0000\u0269\u026b\u0001\u0000\u0000\u0000"+
		"\u026a\u0257\u0001\u0000\u0000\u0000\u026a\u025c\u0001\u0000\u0000\u0000"+
		"\u026a\u0262\u0001\u0000\u0000\u0000\u026bM\u0001\u0000\u0000\u0000\u026c"+
		"\u026d\u0005\u001c\u0000\u0000\u026d\u026e\u0005i\u0000\u0000\u026e\u026f"+
		"\u0003\u0084B\u0000\u026f\u0270\u0005h\u0000\u0000\u0270\u0280\u0001\u0000"+
		"\u0000\u0000\u0271\u0272\u0005\u001c\u0000\u0000\u0272\u0273\u0005i\u0000"+
		"\u0000\u0273\u0274\u0003\u0084B\u0000\u0274\u0275\u0003\u0084B\u0000\u0275"+
		"\u0276\u0005h\u0000\u0000\u0276\u0280\u0001\u0000\u0000\u0000\u0277\u0278"+
		"\u0005\u001c\u0000\u0000\u0278\u0279\u0005i\u0000\u0000\u0279\u027a\u0003"+
		"\u0084B\u0000\u027a\u027b\u0003\u0084B\u0000\u027b\u027c\u0003\u0084B"+
		"\u0000\u027c\u027d\u0003\u0084B\u0000\u027d\u027e\u0005h\u0000\u0000\u027e"+
		"\u0280\u0001\u0000\u0000\u0000\u027f\u026c\u0001\u0000\u0000\u0000\u027f"+
		"\u0271\u0001\u0000\u0000\u0000\u027f\u0277\u0001\u0000\u0000\u0000\u0280"+
		"O\u0001\u0000\u0000\u0000\u0281\u0282\u0005\"\u0000\u0000\u0282\u0283"+
		"\u0005i\u0000\u0000\u0283\u0284\u0003R)\u0000\u0284\u0285\u0005h\u0000"+
		"\u0000\u0285Q\u0001\u0000\u0000\u0000\u0286\u0287\u0007\u0004\u0000\u0000"+
		"\u0287S\u0001\u0000\u0000\u0000\u0288\u0289\u0005\u001d\u0000\u0000\u0289"+
		"\u028a\u0005i\u0000\u0000\u028a\u028b\u0005\u0088\u0000\u0000\u028b\u028c"+
		"\u0005h\u0000\u0000\u028cU\u0001\u0000\u0000\u0000\u028d\u028e\u0005\u001e"+
		"\u0000\u0000\u028e\u028f\u0005i\u0000\u0000\u028f\u0290\u0003\u0084B\u0000"+
		"\u0290\u0291\u0005h\u0000\u0000\u0291W\u0001\u0000\u0000\u0000\u0292\u0293"+
		"\u0005\u001f\u0000\u0000\u0293\u0294\u0005i\u0000\u0000\u0294\u0295\u0003"+
		"\u0084B\u0000\u0295\u0296\u0005h\u0000\u0000\u0296Y\u0001\u0000\u0000"+
		"\u0000\u0297\u0298\u0005 \u0000\u0000\u0298\u0299\u0005i\u0000\u0000\u0299"+
		"\u029a\u0003\u0098L\u0000\u029a\u029b\u0005h\u0000\u0000\u029b[\u0001"+
		"\u0000\u0000\u0000\u029c\u029d\u0005!\u0000\u0000\u029d\u029e\u0005i\u0000"+
		"\u0000\u029e\u029f\u0003\u0098L\u0000\u029f\u02a0\u0003\u0098L\u0000\u02a0"+
		"\u02a1\u0003\u0098L\u0000\u02a1\u02a2\u0003\u0086C\u0000\u02a2\u02a3\u0005"+
		"h\u0000\u0000\u02a3]\u0001\u0000\u0000\u0000\u02a4\u02a5\u0005#\u0000"+
		"\u0000\u02a5\u02a6\u0005i\u0000\u0000\u02a6\u02a7\u0003\u0088D\u0000\u02a7"+
		"\u02a8\u0005h\u0000\u0000\u02a8_\u0001\u0000\u0000\u0000\u02a9\u02aa\u0005"+
		"$\u0000\u0000\u02aa\u02ab\u0005i\u0000\u0000\u02ab\u02ac\u0003\u008aE"+
		"\u0000\u02ac\u02ad\u0005h\u0000\u0000\u02ada\u0001\u0000\u0000\u0000\u02ae"+
		"\u02af\u0005%\u0000\u0000\u02af\u02b0\u0005i\u0000\u0000\u02b0\u02b1\u0003"+
		"\u008cF\u0000\u02b1\u02b2\u0005h\u0000\u0000\u02b2c\u0001\u0000\u0000"+
		"\u0000\u02b3\u02b4\u0005&\u0000\u0000\u02b4\u02b5\u0005i\u0000\u0000\u02b5"+
		"\u02b6\u0003\u0098L\u0000\u02b6\u02b7\u0005h\u0000\u0000\u02b7e\u0001"+
		"\u0000\u0000\u0000\u02b8\u02b9\u0005\'\u0000\u0000\u02b9\u02ba\u0005i"+
		"\u0000\u0000\u02ba\u02bb\u0003\u008eG\u0000\u02bb\u02bc\u0005h\u0000\u0000"+
		"\u02bcg\u0001\u0000\u0000\u0000\u02bd\u02be\u0005(\u0000\u0000\u02be\u02bf"+
		"\u0005i\u0000\u0000\u02bf\u02c0\u0003\u0090H\u0000\u02c0\u02c1\u0005h"+
		"\u0000\u0000\u02c1i\u0001\u0000\u0000\u0000\u02c2\u02c3\u0005)\u0000\u0000"+
		"\u02c3\u02c4\u0005i\u0000\u0000\u02c4\u02c5\u0003\u0098L\u0000\u02c5\u02c6"+
		"\u0005h\u0000\u0000\u02c6k\u0001\u0000\u0000\u0000\u02c7\u02c8\u0005*"+
		"\u0000\u0000\u02c8\u02c9\u0005i\u0000\u0000\u02c9\u02ca\u0003\u0098L\u0000"+
		"\u02ca\u02cb\u0005h\u0000\u0000\u02cbm\u0001\u0000\u0000\u0000\u02cc\u02cd"+
		"\u0005+\u0000\u0000\u02cd\u02ce\u0005i\u0000\u0000\u02ce\u02cf\u0003\u0098"+
		"L\u0000\u02cf\u02d0\u0005h\u0000\u0000\u02d0o\u0001\u0000\u0000\u0000"+
		"\u02d1\u02d2\u0005,\u0000\u0000\u02d2\u02d3\u0005i\u0000\u0000\u02d3\u02d4"+
		"\u0003\u0098L\u0000\u02d4\u02d5\u0005h\u0000\u0000\u02d5q\u0001\u0000"+
		"\u0000\u0000\u02d6\u02d7\u0005-\u0000\u0000\u02d7\u02d8\u0005i\u0000\u0000"+
		"\u02d8\u02d9\u0003\u0092I\u0000\u02d9\u02da\u0005h\u0000\u0000\u02das"+
		"\u0001\u0000\u0000\u0000\u02db\u02dc\u0005.\u0000\u0000\u02dc\u02dd\u0005"+
		"i\u0000\u0000\u02dd\u02de\u0003\u0094J\u0000\u02de\u02df\u0005h\u0000"+
		"\u0000\u02dfu\u0001\u0000\u0000\u0000\u02e0\u02e1\u0005/\u0000\u0000\u02e1"+
		"\u02e2\u0005i\u0000\u0000\u02e2\u02e3\u0003\u0096K\u0000\u02e3\u02e4\u0005"+
		"h\u0000\u0000\u02e4w\u0001\u0000\u0000\u0000\u02e5\u02e6\u00050\u0000"+
		"\u0000\u02e6\u02e7\u0005i\u0000\u0000\u02e7\u02e8\u0003\u0082A\u0000\u02e8"+
		"\u02e9\u0005h\u0000\u0000\u02e9y\u0001\u0000\u0000\u0000\u02ea\u02eb\u0005"+
		"1\u0000\u0000\u02eb\u02ec\u0005i\u0000\u0000\u02ec\u02ed\u0003\u0086C"+
		"\u0000\u02ed\u02ee\u0005h\u0000\u0000\u02ee{\u0001\u0000\u0000\u0000\u02ef"+
		"\u02f0\u00052\u0000\u0000\u02f0\u02f1\u0005i\u0000\u0000\u02f1\u02f2\u0005"+
		"\u0088\u0000\u0000\u02f2\u02f3\u0005h\u0000\u0000\u02f3}\u0001\u0000\u0000"+
		"\u0000\u02f4\u02f5\u00053\u0000\u0000\u02f5\u02f6\u0005i\u0000\u0000\u02f6"+
		"\u02f7\u0003\u0098L\u0000\u02f7\u02f8\u0005h\u0000\u0000\u02f8\u007f\u0001"+
		"\u0000\u0000\u0000\u02f9\u02fa\u00055\u0000\u0000\u02fa\u02fb\u0005i\u0000"+
		"\u0000\u02fb\u02fc\u0003\u0098L\u0000\u02fc\u02fd\u00056\u0000\u0000\u02fd"+
		"\u02fe\u0003\u0086C\u0000\u02fe\u02ff\u0005h\u0000\u0000\u02ff\u0081\u0001"+
		"\u0000\u0000\u0000\u0300\u0301\u0007\u0005\u0000\u0000\u0301\u0083\u0001"+
		"\u0000\u0000\u0000\u0302\u0305\u0003\u0098L\u0000\u0303\u0305\u0005;\u0000"+
		"\u0000\u0304\u0302\u0001\u0000\u0000\u0000\u0304\u0303\u0001\u0000\u0000"+
		"\u0000\u0305\u0085\u0001\u0000\u0000\u0000\u0306\u0307\u0007\u0006\u0000"+
		"\u0000\u0307\u0087\u0001\u0000\u0000\u0000\u0308\u0309\u0007\u0007\u0000"+
		"\u0000\u0309\u0089\u0001\u0000\u0000\u0000\u030a\u030b\u0007\b\u0000\u0000"+
		"\u030b\u008b\u0001\u0000\u0000\u0000\u030c\u030d\u0007\t\u0000\u0000\u030d"+
		"\u008d\u0001\u0000\u0000\u0000\u030e\u030f\u0007\n\u0000\u0000\u030f\u008f"+
		"\u0001\u0000\u0000\u0000\u0310\u0311\u0007\u000b\u0000\u0000\u0311\u0091"+
		"\u0001\u0000\u0000\u0000\u0312\u0313\u0007\f\u0000\u0000\u0313\u0093\u0001"+
		"\u0000\u0000\u0000\u0314\u0315\u0007\r\u0000\u0000\u0315\u0095\u0001\u0000"+
		"\u0000\u0000\u0316\u0317\u0007\u000e\u0000\u0000\u0317\u0097\u0001\u0000"+
		"\u0000\u0000\u0318\u031a\u0005\u0088\u0000\u0000\u0319\u031b\u0003\u009a"+
		"M\u0000\u031a\u0319\u0001\u0000\u0000\u0000\u031a\u031b\u0001\u0000\u0000"+
		"\u0000\u031b\u0099\u0001\u0000\u0000\u0000\u031c\u031d\u0007\u000f\u0000"+
		"\u0000\u031d\u009b\u0001\u0000\u0000\u00002\u009f\u00a5\u00b1\u00ba\u00c6"+
		"\u00d0\u00d8\u00dd\u00e7\u00eb\u00ef\u00f7\u00fc\u00fe\u0105\u010b\u0114"+
		"\u0119\u0125\u0130\u0135\u013b\u0149\u0152\u0155\u015a\u0163\u016c\u016f"+
		"\u0174\u017a\u0187\u018d\u0197\u01a3\u01aa\u01b3\u01c6\u01de\u0215\u021d"+
		"\u0224\u022e\u0235\u0239\u0255\u026a\u027f\u0304\u031a";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}