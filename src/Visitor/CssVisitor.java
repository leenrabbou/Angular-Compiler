package Visitor;

import AST.Css.ClassSelectorCssContent;
import AST.Css.CssContent;
import AST.Css.ElementSelectorCssContent;
import AST.Css.UniversalSelectorCssContent;
import AST.CssElements.*;
import AST.Decorator.ComponentProperty;
import AST.Decorator.StylesComponentProperty;
import Antlr.angularParser;
import SymbolTable.Row;

public class CssVisitor extends ClassVisitor {
    @Override
    public ComponentProperty visitStylesComponentProperty(angularParser.StylesComponentPropertyContext ctx) {
        Row row = new Row(
                ctx.STYLES().toString(),
                "CSS",
                "CSS String"
        );

        symbolTable.addRow(row);

        this.symbolTable.enterScope("CSS Styles");

        StylesComponentProperty stylesComponentProperty = new StylesComponentProperty();
        for (int i = 0; i < ctx.cssContent().size(); i++) {
            stylesComponentProperty.addCssContent((CssContent) visit(ctx.cssContent().get(i)));
        }

        this.symbolTable.exitScope();

        checkPropertyDuplicate(ctx.STYLES().toString(), ctx.start.getLine());

        return stylesComponentProperty;
    }

    @Override
    public CssContent visitUniversalSelectorCssContent(angularParser.UniversalSelectorCssContentContext ctx) {
        this.symbolTable.enterScope("Universal CSS Selector");

        UniversalSelectorCssContent universalSelectorCssContent = new UniversalSelectorCssContent();
        for (int i = 0; i < ctx.cssElement().size(); i++) {
            universalSelectorCssContent.addCssElement((CssElement) visit(ctx.cssElement().get(i)));
        }

        this.symbolTable.exitScope();
        universalSelectorCssContent.toGenerate();
        return universalSelectorCssContent;
    }

    @Override
    public CssContent visitElementSelectorCssContent(angularParser.ElementSelectorCssContentContext ctx) {
        ElementSelectorCssContent elementSelectorCssContent = new ElementSelectorCssContent();
        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 0; i < ctx.htmlItem().size(); i++) {
            elementSelectorCssContent.addHtmlItem(ctx.htmlItem().get(i).getText());
            stringBuilder.append(ctx.htmlItem().get(i).getText());
        }

        this.symbolTable.enterScope(stringBuilder.toString());

        for (int i = 0; i < ctx.cssElement().size(); i++) {
            elementSelectorCssContent.addCssElement((CssElement) visit(ctx.cssElement().get(i)));
        }

        this.symbolTable.exitScope();
        elementSelectorCssContent.toGenerate();
        return elementSelectorCssContent;
    }

    @Override
    public CssContent visitClassSelectorCssContent(angularParser.ClassSelectorCssContentContext ctx) {
        ClassSelectorCssContent classSelectorCssContent = new ClassSelectorCssContent(ctx.IDENTIFIER().getText());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ctx.IDENTIFIER().getText()).append(" class");

        for (int i = 0; i < ctx.htmlItem().size(); i++) {
            classSelectorCssContent.addHtmlItem(ctx.htmlItem().get(i).getText());
            stringBuilder.append(ctx.htmlItem().get(i).getText());
        }

        this.symbolTable.enterScope(stringBuilder.toString());

        for (int i = 0; i < ctx.cssElement().size(); i++) {
            classSelectorCssContent.addCssElement((CssElement) visit(ctx.cssElement().get(i)));
        }

        this.symbolTable.exitScope();

        classSelectorCssContent.toGenerate();
        return classSelectorCssContent;
    }

    @Override
    public CssElement visitCssElement(angularParser.CssElementContext ctx) {
        return (CssElement) visit(ctx.children.getFirst());
    }

    @Override
    public CssElement visitMarginProperty(angularParser.MarginPropertyContext ctx) {
        MarginProperty marginProperty = new MarginProperty();

        for (int i = 0; i < ctx.dimension().size(); i++) {
            marginProperty.addDimension(ctx.dimension().get(i).getText());
        }

        Row row = new Row(
                ctx.MARGIN().getText(),
                "Strings Array",
                marginProperty.getDimension()
        );

        symbolTable.addRow(row);

        return marginProperty;
    }

    @Override
    public CssElement visitPaddingProperty(angularParser.PaddingPropertyContext ctx) {
        PaddingProperty paddingProperty = new PaddingProperty();

        for (int i = 0; i < ctx.dimension().size(); i++) {
            paddingProperty.addDimension(ctx.dimension().get(i).getText());
        }

        Row row = new Row(
                ctx.PADDING().getText(),
                "Strings Array",
                paddingProperty.getDimension()
        );

        symbolTable.addRow(row);

        return paddingProperty;
    }

    @Override
    public CssElement visitDisplayProperty(angularParser.DisplayPropertyContext ctx) {
        Row row = new Row(
                ctx.DISPLAY().getText(),
                "String",
                ctx.displayValue().getText()
        );

        symbolTable.addRow(row);

        return new DisplayProperty(ctx.displayValue().getText());
    }

    @Override
    public CssElement visitFlex_growProperty(angularParser.Flex_growPropertyContext ctx) {
        Row row = new Row(
                ctx.FLEX_GROW().getText(),
                "Number",
                ctx.NUMBER().getText()
        );

        symbolTable.addRow(row);

        return new Flex_growProperty(Integer.parseInt(ctx.NUMBER().getText()));
    }

    @Override
    public CssElement visitHieghtProperty(angularParser.HieghtPropertyContext ctx) {
        Row row = new Row(
                ctx.HEIGHT().getText(),
                "String",
                ctx.dimension().getText()
        );

        symbolTable.addRow(row);

        return new HieghtProperty(ctx.dimension().getText());
    }

    @Override
    public CssElement visitWidthProperty(angularParser.WidthPropertyContext ctx) {
        Row row = new Row(
                ctx.WIDTH().getText(),
                "String",
                ctx.dimension().getText()
        );

        symbolTable.addRow(row);

        return new WidthProperty(ctx.dimension().getText());
    }

    @Override
    public CssElement visitBorder_radiusProperty(angularParser.Border_radiusPropertyContext ctx) {
        Row row = new Row(
                ctx.BORDER_RADIUS().getText(),
                "String",
                ctx.value().getText()
        );

        symbolTable.addRow(row);

        return new Border_radiusProperty(ctx.value().getText());
    }

    @Override
    public CssElement visitBox_shodowProperty(angularParser.Box_shodowPropertyContext ctx) {
        Box_shodowProperty boxShodowProperty = new Box_shodowProperty(ctx.color().getText());

        for (int i = 0; i < ctx.value().size(); i++) {
            boxShodowProperty.addValue(ctx.value().get(i).getText());
        }

        Row row = new Row(
                ctx.BOX_SHADOW().getText(),
                "Strings Array",
                boxShodowProperty.getValues()
        );

        symbolTable.addRow(row);

        return boxShodowProperty;
    }

    @Override
    public CssElement visitFlex_directionProperty(angularParser.Flex_directionPropertyContext ctx) {
        Row row = new Row(
                ctx.FLEX_DIRECTION().getText(),
                "String",
                ctx.flex_directionValue().getText()
        );

        symbolTable.addRow(row);

        return new Flex_directionProperty(ctx.flex_directionValue().getText());
    }

    @Override
    public CssElement visitJustify_contentProperty(angularParser.Justify_contentPropertyContext ctx) {
        Row row = new Row(
                ctx.JUSTIFY_CONTENT().getText(),
                "String",
                ctx.justify_contentValue().getText()
        );

        symbolTable.addRow(row);

        return new Justify_contentProperty(ctx.justify_contentValue().getText());
    }

    @Override
    public CssElement visitObject_fitProperty(angularParser.Object_fitPropertyContext ctx) {
        Row row = new Row(
                ctx.OBJECT_FIT().getText(),
                "String",
                ctx.object_fitValue().getText()
        );

        symbolTable.addRow(row);

        return new Object_fitProperty(ctx.object_fitValue().getText());
    }

    @Override
    public CssElement visitFont_sizeProperty(angularParser.Font_sizePropertyContext ctx) {
        Row row = new Row(
                ctx.FONT_SIZE().getText(),
                "String",
                ctx.value().getText()
        );

        symbolTable.addRow(row);

        return new Font_sizeProperty(ctx.value().getText());
    }

    @Override
    public CssElement visitFont_weightProperty(angularParser.Font_weightPropertyContext ctx) {
        Row row = new Row(
                ctx.FONT_WEIGHT().getText(),
                "String",
                ctx.font_weightValue().getText()
        );

        symbolTable.addRow(row);

        return new Font_weightProperty(ctx.font_weightValue().getText());
    }

    @Override
    public CssElement visitPositionProperty(angularParser.PositionPropertyContext ctx) {
        Row row = new Row(
                ctx.POSITION().getText(),
                "String",
                ctx.positionValue().getText()
        );

        symbolTable.addRow(row);

        return new PositionProperty(ctx.positionValue().getText());
    }

    @Override
    public CssElement visitRightProperty(angularParser.RightPropertyContext ctx) {
        Row row = new Row(
                ctx.RIGHT().getText(),
                "String",
                ctx.value().getText()
        );

        symbolTable.addRow(row);

        return new RightProperty(ctx.value().getText());
    }

    @Override
    public CssElement visitLeftProperty(angularParser.LeftPropertyContext ctx) {
        Row row = new Row(
                ctx.LEFT().getText(),
                "String",
                ctx.value().getText()
        );

        symbolTable.addRow(row);

        return new LeftProperty(ctx.value().getText());
    }

    @Override
    public CssElement visitTopProperty(angularParser.TopPropertyContext ctx) {
        Row row = new Row(
                ctx.TOP().getText(),
                "String",
                ctx.value().getText()
        );

        symbolTable.addRow(row);

        return new TopProperty(ctx.value().getText());
    }

    @Override
    public CssElement visitBottomProperty(angularParser.BottomPropertyContext ctx) {
        Row row = new Row(
                ctx.BOTTOM().getText(),
                "String",
                ctx.value().getText()
        );

        symbolTable.addRow(row);

        return new BottomProperty(ctx.value().getText());
    }

    @Override
    public CssElement visitList_styleProperty(angularParser.List_stylePropertyContext ctx) {
        Row row = new Row(
                ctx.LIST_STYLE().getText(),
                "String",
                ctx.list_styleValue().getText()
        );

        symbolTable.addRow(row);

        return new List_styleProperty(ctx.list_styleValue().getText());
    }

    @Override
    public CssElement visitCursorProperty(angularParser.CursorPropertyContext ctx) {
        Row row = new Row(
                ctx.CURSOR().getText(),
                "String",
                ctx.cursorValue().getText()
        );

        symbolTable.addRow(row);

        return new CursorProperty(ctx.cursorValue().getText());
    }

    @Override
    public CssElement visitText_alignProperty(angularParser.Text_alignPropertyContext ctx) {
        Row row = new Row(
                ctx.TEXT_ALIGN().getText(),
                "String",
                ctx.text_alignValue().getText()
        );

        symbolTable.addRow(row);

        return new Text_alignProperty(ctx.text_alignValue().getText());
    }

    @Override
    public Object visitAlign_itemsProperty(angularParser.Align_itemsPropertyContext ctx) {
        alignItemsProperty alignItem = new alignItemsProperty(ctx.align_itemsValue().getText());
        Row row = new Row(
                ctx.ALIGN_ITEMS().getText(),
                "String",
                ctx.align_itemsValue().getText()
        );

        symbolTable.addRow(row);

        return alignItem;
    }

    @Override
    public Object visitBackground_colorProperty(angularParser.Background_colorPropertyContext ctx) {
        Row row = new Row(
                ctx.BACKGROUND_COLOR().getText(),
                "String",
                ctx.color().getText()
        );

        symbolTable.addRow(row);

        return new backgroundColorProperty(ctx.color().getText());
    }

    @Override
    public Object visitInsetProperty(angularParser.InsetPropertyContext ctx) {
        Row row = new Row(
                ctx.INSET().getText(),
                "Number",
                ctx.NUMBER().getText()
        );

        symbolTable.addRow(row);

        return new InsetProperty(Integer.parseInt(ctx.NUMBER().getText()));
    }

    @Override
    public Object visitGapProperty(angularParser.GapPropertyContext ctx) {
        Row row = new Row(
                ctx.GAP().getText(),
                "String",
                ctx.value().getText()
        );

        symbolTable.addRow(row);

        return new GapProperty(ctx.value().getText());
    }

    @Override
    public Object visitBorderProperty(angularParser.BorderPropertyContext ctx) {
        Row row = new Row(
                ctx.BORDER().getText(),
                ctx.SOLID().getText(),
                ctx.value().getText()
        );

        symbolTable.addRow(row);

        return new BorderProperty(ctx.value().getText(), ctx.SOLID().getText(), ctx.color().getText());
    }
}
