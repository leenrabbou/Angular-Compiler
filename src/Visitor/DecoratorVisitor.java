package Visitor;

import AST.Decorator.*;
import AST.HtmlElement.HtmlElement;
import Antlr.angularParser;
import Exceptions.DuplicateComponentPropertyException;
import Exceptions.ErrorHandler;
import Exceptions.MissingComponentPropertyException;
import SymbolTable.ComponentPropertiesST;
import SymbolTable.DeclaredTemplateVariablesST;
import SymbolTable.Row;
import SymbolTable.bodyOfProgramST;

import java.util.Arrays;

public class DecoratorVisitor extends TemplateVisitor {
    ComponentPropertiesST componentPropertiesST;

    @Override
    public Decorator visitDecorator(angularParser.DecoratorContext ctx) {
        componentPropertiesST = new ComponentPropertiesST();

        Row row = new Row(
                ctx.COMPONENT().toString(),
                "Decorator",
                "Decorator"
        );


        this.symbolTable.addRow(row);

        this.symbolTable.enterScope("Decorator");

        Decorator decorator = new Decorator();
        for (int i = 0; i < ctx.componentProperty().size(); i++) {
            decorator.addComponent((ComponentProperty) visit(ctx.componentProperty().get(i)));
        }

        this.symbolTable.exitScope();

        checkRequiredProperties(ctx.start.getLine());
        return decorator;
    }

    @Override
    public ComponentProperty visitSelectorComponentProperty(angularParser.SelectorComponentPropertyContext ctx) {
        SelectorComponentProperty selectorComponentProperty = new SelectorComponentProperty();
        selectorComponentProperty.setSelector(visitStringQ(ctx.STRINGQ().toString()));

        Row row = new Row(
                ctx.SELECTOR().toString(),
                "String",
                visitStringQ(ctx.STRINGQ().toString())
        );
        symbolTable.addRow(row);
        bodyOfProgramST.setSelector(visitStringQ(ctx.STRINGQ().toString()));
        this.checkPropertyDuplicate(ctx.SELECTOR().toString(), ctx.start.getLine());
        return selectorComponentProperty;
    }

    @Override
    public ComponentProperty visitTemplateComponentProperty(angularParser.TemplateComponentPropertyContext ctx) {
        declaredTemplateVariablesST = new DeclaredTemplateVariablesST();
        Row row = new Row(
                ctx.TEMPLATE().toString(),
                "HTML",
                "HTML String"
        );

        symbolTable.addRow(row);

        this.symbolTable.enterScope("Html Template");

        TemplateComponentProperty templateComponentProperty = new TemplateComponentProperty();
        for (int i = 0; i < ctx.htmlElement().size(); i++) {
            templateComponentProperty.addHtmlElement((HtmlElement) visit(ctx.htmlElement().get(i)));
        }
        this.symbolTable.exitScope();

        this.checkPropertyDuplicate(ctx.TEMPLATE().toString(), ctx.start.getLine());

        return templateComponentProperty;
    }

    @Override
    public ComponentProperty visitImportsComponentProperty(angularParser.ImportsComponentPropertyContext ctx) {
        ImportsComponentProperty importsComponentProperty = new ImportsComponentProperty();
        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            importsComponentProperty.addImport(ctx.IDENTIFIER().get(i).toString());

            bodyOfProgramST.addImport(ctx.IDENTIFIER().get(i).toString(), ctx.start.getLine());
        }

        Row row = new Row(
                ctx.IMPORTS().toString(),
                "Array",
                Arrays.toString(ctx.IDENTIFIER().toArray())
        );

        symbolTable.addRow(row);

        this.checkPropertyDuplicate(ctx.IMPORTS().toString(), ctx.start.getLine());

        return importsComponentProperty;
    }

    protected void checkPropertyDuplicate(String property, int lineNumber) {
        try {
            if (!componentPropertiesST.addProperty(property)) {
                throw new DuplicateComponentPropertyException(property, lineNumber);
            }
        } catch (DuplicateComponentPropertyException e) {
            ErrorHandler.logSemanticError(e);
        }
    }

    protected void checkRequiredProperties(int lineNumber) {
        String[] required = {"selector", "template"};
        for (String property : required) {
            if (!componentPropertiesST.containsProperty(property)) {
                try {
                    throw new MissingComponentPropertyException(property, lineNumber);
                } catch (MissingComponentPropertyException e) {
                    ErrorHandler.logSemanticError(e);
                }
            }
        }
    }


}