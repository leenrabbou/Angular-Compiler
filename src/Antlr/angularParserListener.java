// Generated from C:/Users/leenr/Downloads/compiler-code/compiler-code/src/Antlr/angularParser.g4 by ANTLR 4.13.2
package Antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link angularParser}.
 */
public interface angularParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link angularParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(angularParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(angularParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportStatement(angularParser.ImportStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportStatement(angularParser.ImportStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#bodyOfProgram}.
	 * @param ctx the parse tree
	 */
	void enterBodyOfProgram(angularParser.BodyOfProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#bodyOfProgram}.
	 * @param ctx the parse tree
	 */
	void exitBodyOfProgram(angularParser.BodyOfProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#decorator}.
	 * @param ctx the parse tree
	 */
	void enterDecorator(angularParser.DecoratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#decorator}.
	 * @param ctx the parse tree
	 */
	void exitDecorator(angularParser.DecoratorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code selectorComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterSelectorComponentProperty(angularParser.SelectorComponentPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code selectorComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitSelectorComponentProperty(angularParser.SelectorComponentPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code templateComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterTemplateComponentProperty(angularParser.TemplateComponentPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code templateComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitTemplateComponentProperty(angularParser.TemplateComponentPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code importsComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterImportsComponentProperty(angularParser.ImportsComponentPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code importsComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitImportsComponentProperty(angularParser.ImportsComponentPropertyContext ctx);
	/**
	 * Enter a parse tree produced by the {@code stylesComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void enterStylesComponentProperty(angularParser.StylesComponentPropertyContext ctx);
	/**
	 * Exit a parse tree produced by the {@code stylesComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 */
	void exitStylesComponentProperty(angularParser.StylesComponentPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclaration(angularParser.ClassDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclaration(angularParser.ClassDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(angularParser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(angularParser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#variableDefinition}.
	 * @param ctx the parse tree
	 */
	void enterVariableDefinition(angularParser.VariableDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#variableDefinition}.
	 * @param ctx the parse tree
	 */
	void exitVariableDefinition(angularParser.VariableDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#arrayDefinition}.
	 * @param ctx the parse tree
	 */
	void enterArrayDefinition(angularParser.ArrayDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#arrayDefinition}.
	 * @param ctx the parse tree
	 */
	void exitArrayDefinition(angularParser.ArrayDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#arrayContent}.
	 * @param ctx the parse tree
	 */
	void enterArrayContent(angularParser.ArrayContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#arrayContent}.
	 * @param ctx the parse tree
	 */
	void exitArrayContent(angularParser.ArrayContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#item}.
	 * @param ctx the parse tree
	 */
	void enterItem(angularParser.ItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#item}.
	 * @param ctx the parse tree
	 */
	void exitItem(angularParser.ItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void enterPropertyDefinition(angularParser.PropertyDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#propertyDefinition}.
	 * @param ctx the parse tree
	 */
	void exitPropertyDefinition(angularParser.PropertyDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void enterMethodDefinition(angularParser.MethodDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void exitMethodDefinition(angularParser.MethodDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(angularParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(angularParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(angularParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(angularParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by the {@code twoTagsHtmlElement}
	 * labeled alternative in {@link angularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterTwoTagsHtmlElement(angularParser.TwoTagsHtmlElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code twoTagsHtmlElement}
	 * labeled alternative in {@link angularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitTwoTagsHtmlElement(angularParser.TwoTagsHtmlElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code selfClosingTagHtmlElement}
	 * labeled alternative in {@link angularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterSelfClosingTagHtmlElement(angularParser.SelfClosingTagHtmlElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code selfClosingTagHtmlElement}
	 * labeled alternative in {@link angularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitSelfClosingTagHtmlElement(angularParser.SelfClosingTagHtmlElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#htmlTwoTags}.
	 * @param ctx the parse tree
	 */
	void enterHtmlTwoTags(angularParser.HtmlTwoTagsContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#htmlTwoTags}.
	 * @param ctx the parse tree
	 */
	void exitHtmlTwoTags(angularParser.HtmlTwoTagsContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#openTag}.
	 * @param ctx the parse tree
	 */
	void enterOpenTag(angularParser.OpenTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#openTag}.
	 * @param ctx the parse tree
	 */
	void exitOpenTag(angularParser.OpenTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#closeTag}.
	 * @param ctx the parse tree
	 */
	void enterCloseTag(angularParser.CloseTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#closeTag}.
	 * @param ctx the parse tree
	 */
	void exitCloseTag(angularParser.CloseTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#htmlComponent}.
	 * @param ctx the parse tree
	 */
	void enterHtmlComponent(angularParser.HtmlComponentContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#htmlComponent}.
	 * @param ctx the parse tree
	 */
	void exitHtmlComponent(angularParser.HtmlComponentContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#selfClosingTag}.
	 * @param ctx the parse tree
	 */
	void enterSelfClosingTag(angularParser.SelfClosingTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#selfClosingTag}.
	 * @param ctx the parse tree
	 */
	void exitSelfClosingTag(angularParser.SelfClosingTagContext ctx);
	/**
	 * Enter a parse tree produced by the {@code elementHtmlContent}
	 * labeled alternative in {@link angularParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterElementHtmlContent(angularParser.ElementHtmlContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code elementHtmlContent}
	 * labeled alternative in {@link angularParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitElementHtmlContent(angularParser.ElementHtmlContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code stringHtmlContent}
	 * labeled alternative in {@link angularParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterStringHtmlContent(angularParser.StringHtmlContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code stringHtmlContent}
	 * labeled alternative in {@link angularParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitStringHtmlContent(angularParser.StringHtmlContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code interpolationHtmlContent}
	 * labeled alternative in {@link angularParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterInterpolationHtmlContent(angularParser.InterpolationHtmlContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code interpolationHtmlContent}
	 * labeled alternative in {@link angularParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitInterpolationHtmlContent(angularParser.InterpolationHtmlContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#interpolation}.
	 * @param ctx the parse tree
	 */
	void enterInterpolation(angularParser.InterpolationContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#interpolation}.
	 * @param ctx the parse tree
	 */
	void exitInterpolation(angularParser.InterpolationContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classNameAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void enterClassNameAttribute(angularParser.ClassNameAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classNameAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void exitClassNameAttribute(angularParser.ClassNameAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code altAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void enterAltAttribute(angularParser.AltAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code altAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void exitAltAttribute(angularParser.AltAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code acAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void enterAcAttribute(angularParser.AcAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code acAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void exitAcAttribute(angularParser.AcAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code srcAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void enterSrcAttribute(angularParser.SrcAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code srcAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void exitSrcAttribute(angularParser.SrcAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ifConditionAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void enterIfConditionAttribute(angularParser.IfConditionAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ifConditionAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void exitIfConditionAttribute(angularParser.IfConditionAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code forLoopAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void enterForLoopAttribute(angularParser.ForLoopAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code forLoopAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void exitForLoopAttribute(angularParser.ForLoopAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code functionCallAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCallAttribute(angularParser.FunctionCallAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code functionCallAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCallAttribute(angularParser.FunctionCallAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code placeholderAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void enterPlaceholderAttribute(angularParser.PlaceholderAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code placeholderAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void exitPlaceholderAttribute(angularParser.PlaceholderAttributeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code clickAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void enterClickAttribute(angularParser.ClickAttributeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code clickAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 */
	void exitClickAttribute(angularParser.ClickAttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#className}.
	 * @param ctx the parse tree
	 */
	void enterClassName(angularParser.ClassNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#className}.
	 * @param ctx the parse tree
	 */
	void exitClassName(angularParser.ClassNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#alt}.
	 * @param ctx the parse tree
	 */
	void enterAlt(angularParser.AltContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#alt}.
	 * @param ctx the parse tree
	 */
	void exitAlt(angularParser.AltContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#src}.
	 * @param ctx the parse tree
	 */
	void enterSrc(angularParser.SrcContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#src}.
	 * @param ctx the parse tree
	 */
	void exitSrc(angularParser.SrcContext ctx);
	/**
	 * Enter a parse tree produced by the {@code acIden}
	 * labeled alternative in {@link angularParser#ac}.
	 * @param ctx the parse tree
	 */
	void enterAcIden(angularParser.AcIdenContext ctx);
	/**
	 * Exit a parse tree produced by the {@code acIden}
	 * labeled alternative in {@link angularParser#ac}.
	 * @param ctx the parse tree
	 */
	void exitAcIden(angularParser.AcIdenContext ctx);
	/**
	 * Enter a parse tree produced by the {@code acSrc}
	 * labeled alternative in {@link angularParser#ac}.
	 * @param ctx the parse tree
	 */
	void enterAcSrc(angularParser.AcSrcContext ctx);
	/**
	 * Exit a parse tree produced by the {@code acSrc}
	 * labeled alternative in {@link angularParser#ac}.
	 * @param ctx the parse tree
	 */
	void exitAcSrc(angularParser.AcSrcContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#ifCondition}.
	 * @param ctx the parse tree
	 */
	void enterIfCondition(angularParser.IfConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#ifCondition}.
	 * @param ctx the parse tree
	 */
	void exitIfCondition(angularParser.IfConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#forLoop}.
	 * @param ctx the parse tree
	 */
	void enterForLoop(angularParser.ForLoopContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#forLoop}.
	 * @param ctx the parse tree
	 */
	void exitForLoop(angularParser.ForLoopContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#forEachExp}.
	 * @param ctx the parse tree
	 */
	void enterForEachExp(angularParser.ForEachExpContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#forEachExp}.
	 * @param ctx the parse tree
	 */
	void exitForEachExp(angularParser.ForEachExpContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCall(angularParser.FunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCall(angularParser.FunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#placeholder}.
	 * @param ctx the parse tree
	 */
	void enterPlaceholder(angularParser.PlaceholderContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#placeholder}.
	 * @param ctx the parse tree
	 */
	void exitPlaceholder(angularParser.PlaceholderContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#click}.
	 * @param ctx the parse tree
	 */
	void enterClick(angularParser.ClickContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#click}.
	 * @param ctx the parse tree
	 */
	void exitClick(angularParser.ClickContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#htmlItem}.
	 * @param ctx the parse tree
	 */
	void enterHtmlItem(angularParser.HtmlItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#htmlItem}.
	 * @param ctx the parse tree
	 */
	void exitHtmlItem(angularParser.HtmlItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#selfClosingTagItems}.
	 * @param ctx the parse tree
	 */
	void enterSelfClosingTagItems(angularParser.SelfClosingTagItemsContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#selfClosingTagItems}.
	 * @param ctx the parse tree
	 */
	void exitSelfClosingTagItems(angularParser.SelfClosingTagItemsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code universalSelectorCssContent}
	 * labeled alternative in {@link angularParser#cssContent}.
	 * @param ctx the parse tree
	 */
	void enterUniversalSelectorCssContent(angularParser.UniversalSelectorCssContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code universalSelectorCssContent}
	 * labeled alternative in {@link angularParser#cssContent}.
	 * @param ctx the parse tree
	 */
	void exitUniversalSelectorCssContent(angularParser.UniversalSelectorCssContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code elementSelectorCssContent}
	 * labeled alternative in {@link angularParser#cssContent}.
	 * @param ctx the parse tree
	 */
	void enterElementSelectorCssContent(angularParser.ElementSelectorCssContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code elementSelectorCssContent}
	 * labeled alternative in {@link angularParser#cssContent}.
	 * @param ctx the parse tree
	 */
	void exitElementSelectorCssContent(angularParser.ElementSelectorCssContentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code classSelectorCssContent}
	 * labeled alternative in {@link angularParser#cssContent}.
	 * @param ctx the parse tree
	 */
	void enterClassSelectorCssContent(angularParser.ClassSelectorCssContentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code classSelectorCssContent}
	 * labeled alternative in {@link angularParser#cssContent}.
	 * @param ctx the parse tree
	 */
	void exitClassSelectorCssContent(angularParser.ClassSelectorCssContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#cssElement}.
	 * @param ctx the parse tree
	 */
	void enterCssElement(angularParser.CssElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#cssElement}.
	 * @param ctx the parse tree
	 */
	void exitCssElement(angularParser.CssElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#marginProperty}.
	 * @param ctx the parse tree
	 */
	void enterMarginProperty(angularParser.MarginPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#marginProperty}.
	 * @param ctx the parse tree
	 */
	void exitMarginProperty(angularParser.MarginPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#paddingProperty}.
	 * @param ctx the parse tree
	 */
	void enterPaddingProperty(angularParser.PaddingPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#paddingProperty}.
	 * @param ctx the parse tree
	 */
	void exitPaddingProperty(angularParser.PaddingPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#displayProperty}.
	 * @param ctx the parse tree
	 */
	void enterDisplayProperty(angularParser.DisplayPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#displayProperty}.
	 * @param ctx the parse tree
	 */
	void exitDisplayProperty(angularParser.DisplayPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#displayValue}.
	 * @param ctx the parse tree
	 */
	void enterDisplayValue(angularParser.DisplayValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#displayValue}.
	 * @param ctx the parse tree
	 */
	void exitDisplayValue(angularParser.DisplayValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#flex_growProperty}.
	 * @param ctx the parse tree
	 */
	void enterFlex_growProperty(angularParser.Flex_growPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#flex_growProperty}.
	 * @param ctx the parse tree
	 */
	void exitFlex_growProperty(angularParser.Flex_growPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#hieghtProperty}.
	 * @param ctx the parse tree
	 */
	void enterHieghtProperty(angularParser.HieghtPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#hieghtProperty}.
	 * @param ctx the parse tree
	 */
	void exitHieghtProperty(angularParser.HieghtPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#widthProperty}.
	 * @param ctx the parse tree
	 */
	void enterWidthProperty(angularParser.WidthPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#widthProperty}.
	 * @param ctx the parse tree
	 */
	void exitWidthProperty(angularParser.WidthPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#border_radiusProperty}.
	 * @param ctx the parse tree
	 */
	void enterBorder_radiusProperty(angularParser.Border_radiusPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#border_radiusProperty}.
	 * @param ctx the parse tree
	 */
	void exitBorder_radiusProperty(angularParser.Border_radiusPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#box_shodowProperty}.
	 * @param ctx the parse tree
	 */
	void enterBox_shodowProperty(angularParser.Box_shodowPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#box_shodowProperty}.
	 * @param ctx the parse tree
	 */
	void exitBox_shodowProperty(angularParser.Box_shodowPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#flex_directionProperty}.
	 * @param ctx the parse tree
	 */
	void enterFlex_directionProperty(angularParser.Flex_directionPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#flex_directionProperty}.
	 * @param ctx the parse tree
	 */
	void exitFlex_directionProperty(angularParser.Flex_directionPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#justify_contentProperty}.
	 * @param ctx the parse tree
	 */
	void enterJustify_contentProperty(angularParser.Justify_contentPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#justify_contentProperty}.
	 * @param ctx the parse tree
	 */
	void exitJustify_contentProperty(angularParser.Justify_contentPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#object_fitProperty}.
	 * @param ctx the parse tree
	 */
	void enterObject_fitProperty(angularParser.Object_fitPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#object_fitProperty}.
	 * @param ctx the parse tree
	 */
	void exitObject_fitProperty(angularParser.Object_fitPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#font_sizeProperty}.
	 * @param ctx the parse tree
	 */
	void enterFont_sizeProperty(angularParser.Font_sizePropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#font_sizeProperty}.
	 * @param ctx the parse tree
	 */
	void exitFont_sizeProperty(angularParser.Font_sizePropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#font_weightProperty}.
	 * @param ctx the parse tree
	 */
	void enterFont_weightProperty(angularParser.Font_weightPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#font_weightProperty}.
	 * @param ctx the parse tree
	 */
	void exitFont_weightProperty(angularParser.Font_weightPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#positionProperty}.
	 * @param ctx the parse tree
	 */
	void enterPositionProperty(angularParser.PositionPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#positionProperty}.
	 * @param ctx the parse tree
	 */
	void exitPositionProperty(angularParser.PositionPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#rightProperty}.
	 * @param ctx the parse tree
	 */
	void enterRightProperty(angularParser.RightPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#rightProperty}.
	 * @param ctx the parse tree
	 */
	void exitRightProperty(angularParser.RightPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#leftProperty}.
	 * @param ctx the parse tree
	 */
	void enterLeftProperty(angularParser.LeftPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#leftProperty}.
	 * @param ctx the parse tree
	 */
	void exitLeftProperty(angularParser.LeftPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#topProperty}.
	 * @param ctx the parse tree
	 */
	void enterTopProperty(angularParser.TopPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#topProperty}.
	 * @param ctx the parse tree
	 */
	void exitTopProperty(angularParser.TopPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#bottomProperty}.
	 * @param ctx the parse tree
	 */
	void enterBottomProperty(angularParser.BottomPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#bottomProperty}.
	 * @param ctx the parse tree
	 */
	void exitBottomProperty(angularParser.BottomPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#list_styleProperty}.
	 * @param ctx the parse tree
	 */
	void enterList_styleProperty(angularParser.List_stylePropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#list_styleProperty}.
	 * @param ctx the parse tree
	 */
	void exitList_styleProperty(angularParser.List_stylePropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#cursorProperty}.
	 * @param ctx the parse tree
	 */
	void enterCursorProperty(angularParser.CursorPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#cursorProperty}.
	 * @param ctx the parse tree
	 */
	void exitCursorProperty(angularParser.CursorPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#text_alignProperty}.
	 * @param ctx the parse tree
	 */
	void enterText_alignProperty(angularParser.Text_alignPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#text_alignProperty}.
	 * @param ctx the parse tree
	 */
	void exitText_alignProperty(angularParser.Text_alignPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#align_itemsProperty}.
	 * @param ctx the parse tree
	 */
	void enterAlign_itemsProperty(angularParser.Align_itemsPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#align_itemsProperty}.
	 * @param ctx the parse tree
	 */
	void exitAlign_itemsProperty(angularParser.Align_itemsPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#background_colorProperty}.
	 * @param ctx the parse tree
	 */
	void enterBackground_colorProperty(angularParser.Background_colorPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#background_colorProperty}.
	 * @param ctx the parse tree
	 */
	void exitBackground_colorProperty(angularParser.Background_colorPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#insetProperty}.
	 * @param ctx the parse tree
	 */
	void enterInsetProperty(angularParser.InsetPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#insetProperty}.
	 * @param ctx the parse tree
	 */
	void exitInsetProperty(angularParser.InsetPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#gapProperty}.
	 * @param ctx the parse tree
	 */
	void enterGapProperty(angularParser.GapPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#gapProperty}.
	 * @param ctx the parse tree
	 */
	void exitGapProperty(angularParser.GapPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#borderProperty}.
	 * @param ctx the parse tree
	 */
	void enterBorderProperty(angularParser.BorderPropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#borderProperty}.
	 * @param ctx the parse tree
	 */
	void exitBorderProperty(angularParser.BorderPropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#align_itemsValue}.
	 * @param ctx the parse tree
	 */
	void enterAlign_itemsValue(angularParser.Align_itemsValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#align_itemsValue}.
	 * @param ctx the parse tree
	 */
	void exitAlign_itemsValue(angularParser.Align_itemsValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#dimension}.
	 * @param ctx the parse tree
	 */
	void enterDimension(angularParser.DimensionContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#dimension}.
	 * @param ctx the parse tree
	 */
	void exitDimension(angularParser.DimensionContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#color}.
	 * @param ctx the parse tree
	 */
	void enterColor(angularParser.ColorContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#color}.
	 * @param ctx the parse tree
	 */
	void exitColor(angularParser.ColorContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#flex_directionValue}.
	 * @param ctx the parse tree
	 */
	void enterFlex_directionValue(angularParser.Flex_directionValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#flex_directionValue}.
	 * @param ctx the parse tree
	 */
	void exitFlex_directionValue(angularParser.Flex_directionValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#justify_contentValue}.
	 * @param ctx the parse tree
	 */
	void enterJustify_contentValue(angularParser.Justify_contentValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#justify_contentValue}.
	 * @param ctx the parse tree
	 */
	void exitJustify_contentValue(angularParser.Justify_contentValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#object_fitValue}.
	 * @param ctx the parse tree
	 */
	void enterObject_fitValue(angularParser.Object_fitValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#object_fitValue}.
	 * @param ctx the parse tree
	 */
	void exitObject_fitValue(angularParser.Object_fitValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#font_weightValue}.
	 * @param ctx the parse tree
	 */
	void enterFont_weightValue(angularParser.Font_weightValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#font_weightValue}.
	 * @param ctx the parse tree
	 */
	void exitFont_weightValue(angularParser.Font_weightValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#positionValue}.
	 * @param ctx the parse tree
	 */
	void enterPositionValue(angularParser.PositionValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#positionValue}.
	 * @param ctx the parse tree
	 */
	void exitPositionValue(angularParser.PositionValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#list_styleValue}.
	 * @param ctx the parse tree
	 */
	void enterList_styleValue(angularParser.List_styleValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#list_styleValue}.
	 * @param ctx the parse tree
	 */
	void exitList_styleValue(angularParser.List_styleValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#cursorValue}.
	 * @param ctx the parse tree
	 */
	void enterCursorValue(angularParser.CursorValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#cursorValue}.
	 * @param ctx the parse tree
	 */
	void exitCursorValue(angularParser.CursorValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#text_alignValue}.
	 * @param ctx the parse tree
	 */
	void enterText_alignValue(angularParser.Text_alignValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#text_alignValue}.
	 * @param ctx the parse tree
	 */
	void exitText_alignValue(angularParser.Text_alignValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(angularParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(angularParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link angularParser#unit}.
	 * @param ctx the parse tree
	 */
	void enterUnit(angularParser.UnitContext ctx);
	/**
	 * Exit a parse tree produced by {@link angularParser#unit}.
	 * @param ctx the parse tree
	 */
	void exitUnit(angularParser.UnitContext ctx);
}