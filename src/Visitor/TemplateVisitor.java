package Visitor;

import AST.HtmlAttributes.Attributes;
import AST.HtmlContents.HtmlContent;
import AST.HtmlContents.InterpolationHtmlContent;
import AST.HtmlContents.StringHtmlContent;
import AST.HtmlElement.*;
import Antlr.angularParser;
import Exceptions.ErrorHandler;
import Exceptions.MismatchClosingTagException;
import SymbolTable.HtmlTagsST;
import SymbolTable.Row;

public class TemplateVisitor extends AttributesVisitor {

    HtmlTagsST htmlTagsST = new HtmlTagsST();

    @Override
    public TwoTagsHtmlElement visitTwoTagsHtmlElement(angularParser.TwoTagsHtmlElementContext ctx) {
        return visitHtmlTwoTags(ctx.htmlTwoTags());
    }

    @Override
    public SelfClosingTagHtmlElement visitSelfClosingTagHtmlElement(angularParser.SelfClosingTagHtmlElementContext ctx) {
        return visitSelfClosingTag(ctx.selfClosingTag());
    }

    @Override
    public TwoTagsHtmlElement visitHtmlTwoTags(angularParser.HtmlTwoTagsContext ctx) {
        if (ctx.openTag().htmlComponent().htmlItem() != null) {
            this.symbolTable.enterScope(ctx.openTag().htmlComponent().htmlItem().getText());
        } else {
            this.symbolTable.enterScope(ctx.openTag().htmlComponent().getText());
        }


        TwoTagsHtmlElement twoTagsHtmlElement = new TwoTagsHtmlElement();

        twoTagsHtmlElement.setOpenTag(visitOpenTag(ctx.openTag()));
        for (int i = 0; i < ctx.htmlContent().size(); i++) {
            twoTagsHtmlElement.addHtmlContent((HtmlContent) visit(ctx.htmlContent().get(i)));
        }
        twoTagsHtmlElement.setCloseTag(visitCloseTag(ctx.closeTag()));

        this.symbolTable.exitScope();
        return twoTagsHtmlElement;
    }

    @Override
    public OpenTag visitOpenTag(angularParser.OpenTagContext ctx) {
        OpenTag openTag = new OpenTag();

        openTag.setHtmlComponent(visitHtmlComponent(ctx.htmlComponent()));

        for (int i = 0; i < ctx.attributes().size(); i++) {
            openTag.addAttribute((Attributes) visit(ctx.attributes().get(i)));

        }
        htmlTagsST.openTag(ctx.htmlComponent().getText());
        openTag.toGenerate();
        return openTag;
    }

    @Override
    public CloseTag visitCloseTag(angularParser.CloseTagContext ctx) {
        CloseTag closeTag = new CloseTag();
        closeTag.setHtmlComponent(visitHtmlComponent(ctx.htmlComponent()));
        checkMatchHtmlTags(ctx.htmlComponent().getText(), ctx.start.getLine());
        closeTag.toGenerate();
        return closeTag;
    }

    @Override
    public SelfClosingTagHtmlElement visitSelfClosingTag(angularParser.SelfClosingTagContext ctx) {
        SelfClosingTagHtmlElement selfClosingTagHtmlElement = new SelfClosingTagHtmlElement();

        selfClosingTagHtmlElement.setItem(ctx.selfClosingTagItems().getText());

        for (int i = 0; i < ctx.attributes().size(); i++) {
            selfClosingTagHtmlElement.addAttribute((Attributes) visit(ctx.attributes().get(i)));
        }
        selfClosingTagHtmlElement.toGenerate();
        return selfClosingTagHtmlElement;
    }

    @Override
    public HtmlContent visitElementHtmlContent(angularParser.ElementHtmlContentContext ctx) {
        return (HtmlContent) visit(ctx.htmlElement());
    }

    @Override
    public HtmlContent visitStringHtmlContent(angularParser.StringHtmlContentContext ctx) {
        StringHtmlContent stringHtmlContent = new StringHtmlContent();
        stringHtmlContent.setContent(visitStringQ(ctx.STRINGQ().toString()));

        Row row = new Row(
                "content",
                "String",
                visitStringQ(ctx.STRINGQ().toString())
        );
        this.symbolTable.addRow(row);
        stringHtmlContent.toGenerate();
        return stringHtmlContent;
    }

    @Override
    public HtmlContent visitInterpolationHtmlContent(angularParser.InterpolationHtmlContentContext ctx) {
        InterpolationHtmlContent interpolationHtmlContent = new InterpolationHtmlContent();

        interpolationHtmlContent.setName(ctx.interpolation().IDENTIFIER(0).toString());
        interpolationHtmlContent.setAttribute(ctx.interpolation().IDENTIFIER(1).toString());

        Row row = new Row(
                ctx.interpolation().IDENTIFIER(0).toString(),
                ctx.interpolation().IDENTIFIER(1).toString(),
                "value"
        );
        this.symbolTable.addRow(row);

        this.declaredTemplateVariablesST.addTemplateVariable(ctx.interpolation().IDENTIFIER(0).toString(), ctx.start.getLine());
        return interpolationHtmlContent;
    }

    @Override
    public HtmlItem visitHtmlItem(angularParser.HtmlItemContext ctx) {
        HtmlItem htmlItem = new HtmlItem();
        htmlItem.setItem(ctx.getText());
        return htmlItem;
    }

    @Override
    public HtmlComponent visitHtmlComponent(angularParser.HtmlComponentContext ctx) {
        HtmlComponent htmlComponent = new HtmlComponent();
        if (ctx.htmlItem() != null) {
            htmlComponent.setHtmlItem(visitHtmlItem(ctx.htmlItem()));
        } else {

            htmlComponent.setIdentifier(ctx.IDENTIFIER().getText());
            bodyOfProgramST.addHtmlIdentifier(ctx.IDENTIFIER().getText(), ctx.start.getLine());
        }
        return htmlComponent;
    }

    private void checkMatchHtmlTags(String closeTag, int lineNumber) {
        String expectedTag = htmlTagsST.closeTag();

        if (!closeTag.equals(expectedTag))
            try {
                throw new MismatchClosingTagException(expectedTag, closeTag, lineNumber);
            } catch (MismatchClosingTagException e) {
                ErrorHandler.logSemanticError(e);
            }
    }
}
