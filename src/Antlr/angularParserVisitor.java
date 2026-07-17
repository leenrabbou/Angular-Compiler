// Generated from C:/Users/leenr/Downloads/compiler-code/compiler-code/src/Antlr/angularParser.g4 by ANTLR 4.13.2
package Antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link angularParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface angularParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link angularParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(angularParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportStatement(angularParser.ImportStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#bodyOfProgram}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBodyOfProgram(angularParser.BodyOfProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#decorator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDecorator(angularParser.DecoratorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code selectorComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorComponentProperty(angularParser.SelectorComponentPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code templateComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateComponentProperty(angularParser.TemplateComponentPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code importsComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportsComponentProperty(angularParser.ImportsComponentPropertyContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stylesComponentProperty}
	 * labeled alternative in {@link angularParser#componentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStylesComponentProperty(angularParser.StylesComponentPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclaration(angularParser.ClassDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBody(angularParser.ClassBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#variableDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDefinition(angularParser.VariableDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#arrayDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayDefinition(angularParser.ArrayDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#arrayContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayContent(angularParser.ArrayContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#item}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitItem(angularParser.ItemContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#propertyDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyDefinition(angularParser.PropertyDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#methodDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDefinition(angularParser.MethodDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(angularParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(angularParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by the {@code twoTagsHtmlElement}
	 * labeled alternative in {@link angularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTwoTagsHtmlElement(angularParser.TwoTagsHtmlElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code selfClosingTagHtmlElement}
	 * labeled alternative in {@link angularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelfClosingTagHtmlElement(angularParser.SelfClosingTagHtmlElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#htmlTwoTags}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlTwoTags(angularParser.HtmlTwoTagsContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#openTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOpenTag(angularParser.OpenTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#closeTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCloseTag(angularParser.CloseTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#htmlComponent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlComponent(angularParser.HtmlComponentContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#selfClosingTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelfClosingTag(angularParser.SelfClosingTagContext ctx);
	/**
	 * Visit a parse tree produced by the {@code elementHtmlContent}
	 * labeled alternative in {@link angularParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementHtmlContent(angularParser.ElementHtmlContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code stringHtmlContent}
	 * labeled alternative in {@link angularParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringHtmlContent(angularParser.StringHtmlContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code interpolationHtmlContent}
	 * labeled alternative in {@link angularParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterpolationHtmlContent(angularParser.InterpolationHtmlContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#interpolation}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterpolation(angularParser.InterpolationContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classNameAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassNameAttribute(angularParser.ClassNameAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code altAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAltAttribute(angularParser.AltAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code acAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAcAttribute(angularParser.AcAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code srcAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSrcAttribute(angularParser.SrcAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ifConditionAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfConditionAttribute(angularParser.IfConditionAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code forLoopAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForLoopAttribute(angularParser.ForLoopAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code functionCallAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCallAttribute(angularParser.FunctionCallAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code placeholderAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlaceholderAttribute(angularParser.PlaceholderAttributeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code clickAttribute}
	 * labeled alternative in {@link angularParser#attributes}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClickAttribute(angularParser.ClickAttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#className}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassName(angularParser.ClassNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#alt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAlt(angularParser.AltContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#src}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSrc(angularParser.SrcContext ctx);
	/**
	 * Visit a parse tree produced by the {@code acIden}
	 * labeled alternative in {@link angularParser#ac}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAcIden(angularParser.AcIdenContext ctx);
	/**
	 * Visit a parse tree produced by the {@code acSrc}
	 * labeled alternative in {@link angularParser#ac}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAcSrc(angularParser.AcSrcContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#ifCondition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfCondition(angularParser.IfConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#forLoop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForLoop(angularParser.ForLoopContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#forEachExp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForEachExp(angularParser.ForEachExpContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(angularParser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#placeholder}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlaceholder(angularParser.PlaceholderContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#click}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClick(angularParser.ClickContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#htmlItem}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlItem(angularParser.HtmlItemContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#selfClosingTagItems}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelfClosingTagItems(angularParser.SelfClosingTagItemsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code universalSelectorCssContent}
	 * labeled alternative in {@link angularParser#cssContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUniversalSelectorCssContent(angularParser.UniversalSelectorCssContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code elementSelectorCssContent}
	 * labeled alternative in {@link angularParser#cssContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElementSelectorCssContent(angularParser.ElementSelectorCssContentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code classSelectorCssContent}
	 * labeled alternative in {@link angularParser#cssContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassSelectorCssContent(angularParser.ClassSelectorCssContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#cssElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssElement(angularParser.CssElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#marginProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMarginProperty(angularParser.MarginPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#paddingProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPaddingProperty(angularParser.PaddingPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#displayProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDisplayProperty(angularParser.DisplayPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#displayValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDisplayValue(angularParser.DisplayValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#flex_growProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFlex_growProperty(angularParser.Flex_growPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#hieghtProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHieghtProperty(angularParser.HieghtPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#widthProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWidthProperty(angularParser.WidthPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#border_radiusProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBorder_radiusProperty(angularParser.Border_radiusPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#box_shodowProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBox_shodowProperty(angularParser.Box_shodowPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#flex_directionProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFlex_directionProperty(angularParser.Flex_directionPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#justify_contentProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJustify_contentProperty(angularParser.Justify_contentPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#object_fitProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObject_fitProperty(angularParser.Object_fitPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#font_sizeProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFont_sizeProperty(angularParser.Font_sizePropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#font_weightProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFont_weightProperty(angularParser.Font_weightPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#positionProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPositionProperty(angularParser.PositionPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#rightProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRightProperty(angularParser.RightPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#leftProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLeftProperty(angularParser.LeftPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#topProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTopProperty(angularParser.TopPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#bottomProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBottomProperty(angularParser.BottomPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#list_styleProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_styleProperty(angularParser.List_stylePropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#cursorProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCursorProperty(angularParser.CursorPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#text_alignProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitText_alignProperty(angularParser.Text_alignPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#align_itemsProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAlign_itemsProperty(angularParser.Align_itemsPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#background_colorProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBackground_colorProperty(angularParser.Background_colorPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#insetProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInsetProperty(angularParser.InsetPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#gapProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGapProperty(angularParser.GapPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#borderProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBorderProperty(angularParser.BorderPropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#align_itemsValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAlign_itemsValue(angularParser.Align_itemsValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#dimension}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDimension(angularParser.DimensionContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#color}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitColor(angularParser.ColorContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#flex_directionValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFlex_directionValue(angularParser.Flex_directionValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#justify_contentValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJustify_contentValue(angularParser.Justify_contentValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#object_fitValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObject_fitValue(angularParser.Object_fitValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#font_weightValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFont_weightValue(angularParser.Font_weightValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#positionValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPositionValue(angularParser.PositionValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#list_styleValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitList_styleValue(angularParser.List_styleValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#cursorValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCursorValue(angularParser.CursorValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#text_alignValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitText_alignValue(angularParser.Text_alignValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#value}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValue(angularParser.ValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link angularParser#unit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnit(angularParser.UnitContext ctx);
}