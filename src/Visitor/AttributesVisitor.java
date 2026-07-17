package Visitor;

import AST.HtmlAttributes.*;
import Antlr.angularParser;
import SymbolTable.DeclaredTemplateVariablesST;
import SymbolTable.Row;

public class AttributesVisitor extends ImportVisitor {
    DeclaredTemplateVariablesST declaredTemplateVariablesST;

    @Override
    public Attributes visitClassNameAttribute(angularParser.ClassNameAttributeContext ctx) {
        ClassNameAttribute classNameAttribute = new ClassNameAttribute();
        classNameAttribute.setClassName(visitStringQ(ctx.className().STRINGQ().toString()));

        Row row = new Row(
                ctx.className().CLASSNAME().toString(),
                "Attribute",
                visitStringQ(ctx.className().STRINGQ().toString())
        );

        this.symbolTable.addRow(row);

        return classNameAttribute;
    }

    @Override
    public Attributes visitAltAttribute(angularParser.AltAttributeContext ctx) {
        AltAttribute altAttribute = new AltAttribute();
        altAttribute.setAlt(visitStringQ(ctx.alt().STRINGQ().toString()));

        Row row = new Row(
                ctx.alt().ALT().toString(),
                "Attribute",
                visitStringQ(ctx.alt().STRINGQ().toString())
        );

        this.symbolTable.addRow(row);

        return altAttribute;
    }

    @Override
    public Attributes visitAcAttribute(angularParser.AcAttributeContext ctx) {
        return (Attributes) visit(ctx.ac());
    }

    @Override
    public Attributes visitAcIden(angularParser.AcIdenContext ctx) {
        AcAttribute acAttribute = new AcAttribute();

        acAttribute.setIdentifier(ctx.IDENTIFIER().toString());
        acAttribute.setValue(visitStringQ(ctx.STRINGQ().toString()));

        Row row = new Row(
                ctx.IDENTIFIER().toString(),
                "Attribute",
                visitStringQ(ctx.STRINGQ().toString())
        );

        this.symbolTable.addRow(row);

        return acAttribute;
    }

    @Override
    public Attributes visitAcSrc(angularParser.AcSrcContext ctx) {
        AcAttribute acAttribute = new AcAttribute();

        acAttribute.setIdentifier(ctx.SRC().toString());
        acAttribute.setValue(visitStringQ(ctx.STRINGQ().toString()));

        Row row = new Row(
                ctx.SRC().toString(),
                "Attribute",
                visitStringQ(ctx.STRINGQ().toString())
        );

        this.symbolTable.addRow(row);

        return acAttribute;
    }

    @Override
    public Attributes visitSrcAttribute(angularParser.SrcAttributeContext ctx) {
        SrcAttribute srcAttribute = new SrcAttribute();
        srcAttribute.setSrc(visitStringQ(ctx.src().STRINGQ().toString()));

        Row row = new Row(
                ctx.src().SRC().toString(),
                "Attribute",
                visitStringQ(ctx.src().STRINGQ().toString())
        );

        this.symbolTable.addRow(row);

        return srcAttribute;
    }

    @Override
    public Attributes visitIfConditionAttribute(angularParser.IfConditionAttributeContext ctx) {
        IfConditionAttribute ifConditionAttribute = new IfConditionAttribute();
        ifConditionAttribute.setCondition(visitStringQ(ctx.ifCondition().STRINGQ().toString()));

        Row row = new Row(
                ctx.ifCondition().NGIF().toString(),
                "Attribute",
                visitStringQ(ctx.ifCondition().STRINGQ().toString())
        );

        this.symbolTable.addRow(row);

        return ifConditionAttribute;
    }

    @Override
    public Attributes visitForLoopAttribute(angularParser.ForLoopAttributeContext ctx) {
        ForLoopAttribute forLoopAttribute = new ForLoopAttribute();

        forLoopAttribute.setForEach(visitForEachExp(ctx.forLoop().forEachExp()));
        forLoopAttribute.setAction(ctx.forLoop().CLICK().toString() + ":" + visitStringQ(ctx.forLoop().STRINGQ().toString()));

        Row row = new Row(
                ctx.forLoop().forEachExp().getText(),
                "For Attribute",
                visitStringQ(ctx.forLoop().STRINGQ().toString())
        );

        this.symbolTable.addRow(row);

        return forLoopAttribute;
    }

    @Override
    public ForEachExp visitForEachExp(angularParser.ForEachExpContext ctx) {
        ForEachExp forEachExp = new ForEachExp();
        forEachExp.setForEach(ctx.LET().toString(), ctx.IDENT(0).toString(), ctx.IDENT(1).toString());

        declaredTemplateVariablesST.addDeclaredVariable(ctx.IDENT(0).toString());
        declaredTemplateVariablesST.addTemplateVariable(ctx.IDENT(1).toString(), ctx.start.getLine());

        return forEachExp;
    }

    @Override
    public Attributes visitFunctionCallAttribute(angularParser.FunctionCallAttributeContext ctx) {
        FunctionCallAttribute functionCallAttribute = new FunctionCallAttribute();

        functionCallAttribute.setFunctionName(ctx.functionCall().IDENTIFIER().toString());
        functionCallAttribute.setAction(visitStringQ(ctx.functionCall().STRINGQ().toString()));

        Row row = new Row(
                ctx.functionCall().IDENTIFIER().toString(),
                "If Attribute",
                visitStringQ(ctx.functionCall().STRINGQ().toString())
        );

        this.symbolTable.addRow(row);

        return functionCallAttribute;
    }

    @Override
    public Object visitPlaceholderAttribute(angularParser.PlaceholderAttributeContext ctx) {
        placeholderAttribute placeholderAttribute = new placeholderAttribute();

        placeholderAttribute.setHint(visitStringQ(ctx.placeholder().STRINGQ(0).toString()));
        placeholderAttribute.setValue(visitStringQ(ctx.placeholder().STRINGQ(1).toString()));

        Row row = new Row(
                visitStringQ(ctx.placeholder().STRINGQ(0).toString()),
                "Placeholder Attribute",
                visitStringQ(ctx.placeholder().STRINGQ(1).toString())
        );

        this.symbolTable.addRow(row);
        return placeholderAttribute;
    }

    @Override
    public Object visitClickAttribute(angularParser.ClickAttributeContext ctx) {
        clickAttribute clickAttribute = new clickAttribute();

        clickAttribute.setValue(visitStringQ(ctx.click().STRINGQ().toString()));

        Row row = new Row(
                visitStringQ("click"),
                "click Attribute",
                visitStringQ(ctx.click().STRINGQ().toString())
        );

        this.symbolTable.addRow(row);
        return clickAttribute;
    }
}
