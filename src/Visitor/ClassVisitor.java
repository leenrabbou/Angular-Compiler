package Visitor;

import AST.Array.ArrayContent;
import AST.Array.ArrayItem;
import AST.Class.ClassDeclaration;
import AST.ClassBody.*;
import Antlr.angularParser;
import Exceptions.ErrorHandler;
import Exceptions.UndeclaredVariableException;
import SymbolTable.ClassEntry;
import SymbolTable.Row;

public class ClassVisitor extends DecoratorVisitor {

    @Override
    public ClassDeclaration visitClassDeclaration(angularParser.ClassDeclarationContext ctx) {
        Row row = new Row(
                ctx.IDENTIFIER().getFirst().toString(),
                "Class",
                "Class"
        );
        bodyOfProgramST.addClass(ctx.IDENTIFIER().getFirst().toString());
        classST.addName(new ClassEntry(ctx.IDENTIFIER().getFirst().toString(), ctx.start.getLine()));

        this.symbolTable.addRow(row);

        this.symbolTable.enterScope(ctx.IDENTIFIER().getFirst().toString());

        ClassDeclaration classDeclaration = new ClassDeclaration();
        classDeclaration.setClassName(ctx.IDENTIFIER(0).toString());
        if (ctx.IDENTIFIER().size() > 1) {
            classDeclaration.setExtendedClass(ctx.IDENTIFIER(1).toString());
        }

        if (!ctx.classBody().isEmpty()) {
            for (int i = 0; i < ctx.classBody().size(); i++) {
                classDeclaration.addClassBody(visitClassBody(ctx.classBody().get(i)));
            }
        }

        this.symbolTable.exitScope();

        this.checkUndeclaredVariables();
        return classDeclaration;
    }

    public ClassBody visitClassBody(angularParser.ClassBodyContext ctx) {
        if (ctx.propertyDefinition() != null) {
            return visitPropertyDefinition(ctx.propertyDefinition());
        } else if (ctx.variableDefinition() != null) {
            return visitVariableDefinition(ctx.variableDefinition());
        } else if (ctx.arrayDefinition() != null) {
            return visitArrayDefinition(ctx.arrayDefinition());
        } else if (ctx.methodDefinition() != null) {
            return visitMethodDefinition(ctx.methodDefinition());
        }
        return null;
    }

    @Override
    public VariableDefinition visitVariableDefinition(angularParser.VariableDefinitionContext ctx) {
        String variableValue = null;
        String variableType = "Any";

        VariableDefinition variableDefinition = new VariableDefinition();
        variableDefinition.setVariableName(ctx.IDENTIFIER().toString());
        if (ctx.NUMBER() != null) {
            variableValue = ctx.NUMBER().toString();
            variableType = "Number";
            variableDefinition.setVariableValue(ctx.NUMBER().toString());
        } else if (ctx.STRINGQ() != null) {
            variableValue = visitStringQ(ctx.STRINGQ().toString());
            variableType = "String";
            variableDefinition.setVariableValue(visitStringQ(ctx.STRINGQ().toString()));
        } else if (ctx.NULL() != null) {
            variableDefinition.setVariableValue(ctx.NULL().toString());
        } else if (ctx.TRUE() != null) {
            variableValue = visitStringQ(ctx.TRUE().toString());
            variableType = "Boolean";
            variableDefinition.setVariableValue(ctx.TRUE().toString());
        } else if (ctx.FALSE() != null) {
            variableValue = visitStringQ(ctx.FALSE().toString());
            variableType = "Boolean";
            variableDefinition.setVariableValue(ctx.FALSE().toString());
        }

        Row row = new Row(
                ctx.IDENTIFIER().toString(),
                variableType,
                variableValue
        );

        this.symbolTable.addRow(row);

        return variableDefinition;
    }

    @Override
    public ArrayDefinition visitArrayDefinition(angularParser.ArrayDefinitionContext ctx) {
        Row row = new Row(ctx.IDENTIFIER().toString(), "Array", "List of Items");
        this.symbolTable.addRow(row);
        this.symbolTable.enterScope(ctx.IDENTIFIER().toString());

        ArrayDefinition arrayDefinition = new ArrayDefinition();
        arrayDefinition.setArrayName(ctx.IDENTIFIER().toString());
        if (!ctx.arrayContent().isEmpty()) {
            for (int i = 0; i < ctx.arrayContent().size(); i++) {
                arrayDefinition.addArrayContent(visitArrayContent(ctx.arrayContent().get(i)));
            }
        } else if (!ctx.item().isEmpty()) {
            for (int i = 0; i < ctx.item().size(); i++) {
                arrayDefinition.addArrayItem((ArrayItem) visit(ctx.item().get(i)));
            }
        }

        this.symbolTable.exitScope();
        return arrayDefinition;
    }

    @Override
    public ArrayContent visitArrayContent(angularParser.ArrayContentContext ctx) {
        ArrayContent arrayContent = new ArrayContent();
        if (!ctx.item().isEmpty()) {
            for (int i = 0; i < ctx.item().size(); i++) {
                arrayContent.addArrayItem((ArrayItem) visit(ctx.item().get(i)));
            }
        }
        return arrayContent;
    }

    @Override
    public ArrayItem visitItem(angularParser.ItemContext ctx) {
        Row row = new Row(ctx.IDENTIFIER().toString(), "Array Item", visitStringQ(ctx.STRINGQ().toString()));
        ArrayItem arrayItem = new ArrayItem();
        arrayItem.setKey(ctx.IDENTIFIER().toString());
        arrayItem.setValue(visitStringQ(ctx.STRINGQ().toString()));
        this.symbolTable.addRow(row);
        return arrayItem;
    }

    @Override
    public PropertyDefinition visitPropertyDefinition(angularParser.PropertyDefinitionContext ctx) {
        String type = "";
        PropertyDefinition propertyDefinition = new PropertyDefinition();
        propertyDefinition.setPropertyName(ctx.IDENTIFIER().toString());

        if (ctx.INPUT() != null) {
            propertyDefinition.setPropertyType(ctx.INPUT().getText());
            type = ctx.INPUT().toString();
        } else if (ctx.OUTPUT() != null) {
            propertyDefinition.setPropertyType(ctx.OUTPUT().getText());
            type = ctx.OUTPUT().toString();
        }
        for (int i = 0; i < ctx.parameter().size(); i++) {
            propertyDefinition.addParameter(visitParameter(ctx.parameter().get(i)));
        }

        Row row = new Row(ctx.IDENTIFIER().toString(), type, "");
        this.symbolTable.addRow(row);

        this.declaredTemplateVariablesST.addDeclaredVariable(ctx.IDENTIFIER().toString());
        return propertyDefinition;
    }

    @Override
    public MethodDefinition visitMethodDefinition(angularParser.MethodDefinitionContext ctx) {
        String type = null;
        Row row = new Row(
                ctx.IDENTIFIER().toString(),
                "method",
                type
        );
        this.symbolTable.addRow(row);

        this.symbolTable.enterScope(ctx.IDENTIFIER().toString());
        MethodDefinition methodDefinition = new MethodDefinition();
        methodDefinition.setMethodName(ctx.IDENTIFIER().toString());
        if (!ctx.parameter().isEmpty()) {
            for (int i = 0; i < ctx.parameter().size(); i++) {
                methodDefinition.addParameter((Parameters) visit(ctx.parameter().get(i)));
            }
        }
        if (ctx.type() != null) {
            type = visitType(ctx.type());
            methodDefinition.setMethodType(visitType(ctx.type()));
        }

        this.symbolTable.exitScope();

        return methodDefinition;
    }

    @Override
    public String visitType(angularParser.TypeContext ctx) {
        if (ctx.NUMBER() != null) {
            return ctx.NUMBER().getText();
        } else if (ctx.STRINGQ() != null) {
            return ctx.STRINGQ().getText();
        } else if (ctx.ANY() != null) {
            return ctx.ANY().toString();
        } else if (ctx.STRING() != null) {
            return ctx.STRING().toString();
        }
        return null;
    }


    @Override
    public Parameters visitParameter(angularParser.ParameterContext ctx) {
        Parameters parameters = new Parameters();
        parameters.setParameterName(ctx.IDENTIFIER().toString());
        parameters.setParameterType(visitType(ctx.type()));

        Row row = new Row(
                ctx.IDENTIFIER().toString(),
                visitType(ctx.type()),
                null
        );
        this.symbolTable.addRow(row);
        return parameters;
    }

    public void checkUndeclaredVariables() {
        for (var entry : declaredTemplateVariablesST.getUndeclaredVariables().entrySet()) {
            String variable = entry.getKey();
            var lines = entry.getValue();
            try {
                throw new UndeclaredVariableException(variable, lines);
            } catch (UndeclaredVariableException e) {
                ErrorHandler.logSemanticError(e);
            }
        }
    }
}
