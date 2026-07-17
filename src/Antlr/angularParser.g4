parser grammar angularParser;

options { tokenVocab= angularLexer; }

program
    : importStatement* bodyOfProgram* EOF;

importStatement
    : IMPORT OPEN_CURLY  IDENTIFIER (COMMA IDENTIFIER)* CLOSE_CURLY FROM STRINGQ SEMICOLON;

bodyOfProgram
    : decorator? classDeclaration;

decorator
     : COMPONENT OPEN_PAREN OPEN_CURLY componentProperty (COMMA componentProperty)* CLOSE_CURLY CLOSE_PAREN;

componentProperty
     : SELECTOR COLON  STRINGQ COMMA? #selectorComponentProperty
     | TEMPLATE COLON  BACKTICK htmlElement* BACKTICK COMMA? #templateComponentProperty
     | IMPORTS COLON  OPEN_BRACK IDENTIFIER (COMMA IDENTIFIER)* COMMA? CLOSE_BRACK COMMA? #importsComponentProperty
     | STYLES COLON BACKTICK cssContent* BACKTICK COMMA? #stylesComponentProperty
     ;
classDeclaration
    : EXPORT CLASS IDENTIFIER (EXTENDS IDENTIFIER)?  OPEN_CURLY classBody* CLOSE_CURLY;

classBody
    : propertyDefinition
    | variableDefinition
    | arrayDefinition
    | methodDefinition;

variableDefinition:
     IDENTIFIER (COLON ANY)? EQ  (STRINGQ | NUMBER | NULL | TRUE | FALSE) SEMICOLON;

arrayDefinition:
     IDENTIFIER EQ  OPEN_BRACK arrayContent* CLOSE_BRACK SEMICOLON
     | IDENTIFIER EQ  OPEN_CURLY item* CLOSE_CURLY SEMICOLON;

arrayContent:
     OPEN_CURLY item* CLOSE_CURLY COMMA;

item:
     IDENTIFIER COLON STRINGQ COMMA;

propertyDefinition
    :  INPUT IDENTIFIER NOT? COLON OPEN_CURLY (parameter (SEMICOLON  parameter)*)? CLOSE_CURLY (OPEN_BRACK CLOSE_BRACK)? SEMICOLON
    |  OUTPUT IDENTIFIER  EQ NEW EventEmitter SEMICOLON;

methodDefinition
    : IDENTIFIER OPEN_PAREN (parameter (COMMA  parameter)*)? CLOSE_PAREN (COLON  type)?  OPEN_CURLY .*? CLOSE_CURLY;

type
    : NUMBER
    | STRING
    | STRINGQ
    | ANY;

parameter
    : IDENTIFIER COLON  type;

htmlElement
    : htmlTwoTags       #twoTagsHtmlElement
    | selfClosingTag    #selfClosingTagHtmlElement;

htmlTwoTags
    : openTag htmlContent* closeTag;

openTag
    : LT htmlComponent attributes* GT;

closeTag
    : LT D htmlComponent GT;

htmlComponent
    : htmlItem | IDENTIFIER;

selfClosingTag
    : LT selfClosingTagItems attributes* D GT;

htmlContent
    : htmlElement                     #elementHtmlContent
    | STRINGQ                         #stringHtmlContent
    | interpolation                  #interpolationHtmlContent
    ;


interpolation
    : OPEN_CURLY OPEN_CURLY IDENTIFIER DOT IDENTIFIER CLOSE_CURLY CLOSE_CURLY
    ;
attributes
    : className #classNameAttribute
    | alt #altAttribute
    | ac #acAttribute
    | src #srcAttribute
    | ifCondition #ifConditionAttribute
    | forLoop #forLoopAttribute
    | functionCall  #functionCallAttribute
    | placeholder #placeholderAttribute
    | click #clickAttribute
    ;

className
    : CLASSNAME  EQ STRINGQ;

alt
    : ALT EQ STRINGQ;

src
    : SRC EQ STRINGQ;

ac
    : OPEN_BRACK IDENTIFIER CLOSE_BRACK EQ STRINGQ #acIden
    | OPEN_BRACK SRC CLOSE_BRACK EQ STRINGQ #acSrc
    ;

ifCondition
    : NGIF EQ STRINGQ;

forLoop
    : NGFOR EQF forEachExp OPEN_PAREN  CLICK CLOSE_PAREN EQ  STRINGQ;

forEachExp
    : QUOTE LET IDENT OF IDENT QUOTE WSP;

functionCall
    : OPEN_PAREN  IDENTIFIER  CLOSE_PAREN  EQ  STRINGQ;

placeholder
    : PLACEHOLDER EQ STRINGQ OPEN_BRACK OPEN_PAREN NGMODEL CLOSE_PAREN CLOSE_BRACK EQ STRINGQ;

click
    : OPEN_PAREN CLICK CLOSE_PAREN EQ STRINGQ;

htmlItem
    : DIV
    | PARA
    | UL
    | LI
    | MAIN
    | IMG
    | PRODUCT
    | SIDEBAR
    | BUTTON
    | TEXTAREA
    ;

selfClosingTagItems
    : IMG
    | ROUTER_OUTLET
    | INPUTITEM
    ;

//--------------------css------------------
cssContent
    : STAR OPEN_CURLY cssElement* CLOSE_CURLY #universalSelectorCssContent
    | htmlItem htmlItem* OPEN_CURLY cssElement* CLOSE_CURLY #elementSelectorCssContent
    | DOT IDENTIFIER htmlItem* OPEN_CURLY cssElement* CLOSE_CURLY #classSelectorCssContent
    ;

cssElement
    : marginProperty
    | paddingProperty
    | displayProperty
    | flex_growProperty
    | hieghtProperty
    | widthProperty
    | border_radiusProperty
    | box_shodowProperty
    | flex_directionProperty
    | justify_contentProperty
    | object_fitProperty
    | font_sizeProperty
    | font_weightProperty
    | positionProperty
    | rightProperty
    | leftProperty
    | topProperty
    | bottomProperty
    | list_styleProperty
    | cursorProperty
    | text_alignProperty
    | align_itemsProperty
    | background_colorProperty
    | insetProperty
    | gapProperty
    | borderProperty
    ;

marginProperty
    : MARGIN COLON dimension SEMICOLON
    | MARGIN COLON dimension dimension SEMICOLON
    | MARGIN COLON dimension dimension dimension dimension SEMICOLON ;

paddingProperty
    : PADDING COLON dimension SEMICOLON
    | PADDING COLON dimension dimension SEMICOLON
    | PADDING COLON dimension dimension dimension dimension SEMICOLON ;

displayProperty
    : DISPLAY COLON displayValue SEMICOLON;

displayValue
    : FLEX
    | BLOCK
    | INLINE_BLOCK
    | NONE
    | INLINE;

flex_growProperty
    : FLEX_GROW COLON NUMBER SEMICOLON;

hieghtProperty
    : HEIGHT COLON dimension SEMICOLON;

widthProperty
    : WIDTH COLON dimension SEMICOLON;

border_radiusProperty
    : BORDER_RADIUS COLON value SEMICOLON;

box_shodowProperty
    : BOX_SHADOW COLON value value value color SEMICOLON;

flex_directionProperty
    : FLEX_DIRECTION COLON flex_directionValue SEMICOLON;

justify_contentProperty
    : JUSTIFY_CONTENT COLON justify_contentValue SEMICOLON;

object_fitProperty
    : OBJECT_FIT COLON object_fitValue SEMICOLON;

font_sizeProperty
    : FONT_SIZE COLON value SEMICOLON;

font_weightProperty
    : FONT_WEIGHT COLON font_weightValue SEMICOLON;

positionProperty
    : POSITION COLON positionValue SEMICOLON;

rightProperty
    : RIGHT COLON value SEMICOLON;

leftProperty
    :LEFT COLON value SEMICOLON;

topProperty
    : TOP COLON value SEMICOLON;

bottomProperty
    : BOTTOM COLON value SEMICOLON;

list_styleProperty
    : LIST_STYLE COLON list_styleValue SEMICOLON;

cursorProperty
    : CURSOR COLON cursorValue SEMICOLON;

text_alignProperty
    : TEXT_ALIGN COLON text_alignValue SEMICOLON;

align_itemsProperty
    : ALIGN_ITEMS COLON align_itemsValue SEMICOLON;

background_colorProperty
    : BACKGROUND_COLOR COLON color SEMICOLON;

insetProperty
    : INSET COLON NUMBER SEMICOLON;

gapProperty
    : GAP COLON value SEMICOLON;

borderProperty
    : BORDER COLON value SOLID color SEMICOLON;

align_itemsValue
    : FLEX_START | FLEX_END | CENTER | START | END;

dimension
    : value | AUTO ;

color
    : WHITE | BLACK | GRAY | GREEN | BLUE | RED;

flex_directionValue
    : COLUMN | ROW | ROW_REVERSE | COLUMN_REVERSE;

justify_contentValue
    : CENTER | FLEX_START | FLEX_END | SPACE_BETWEEN | SPACE_AROUND;

object_fitValue
    :FILL | CONTAIN | COVER | NONE;

font_weightValue
    :NUMBER | NORMAL | BOLD;

positionValue
    :STATIC | RELATIVE | FIXED | ABSOLUTE;

list_styleValue
    :NONE | CIRCLE | SQUARE;

cursorValue
    :AUTO | DEFAULT | POINTER | MOVE;

text_alignValue
    :LEFT | RIGHT | CENTER | START | END;

value
    :NUMBER unit?;

unit
    : PX | EM | REM | VH | VW | PERCENT;
