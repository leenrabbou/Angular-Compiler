package Visitor;

import AST.BodyOfProgram;
import AST.Program;
import Antlr.angularParser;
import Exceptions.DuplicateClassNameException;
import Exceptions.ErrorHandler;
import Exceptions.InvalidComponentUsageException;
import SymbolTable.ClassEntry;

import java.util.HashMap;
import java.util.Map;

public class AngularVisitor extends CssVisitor {
    @Override
    public Program visitProgram(angularParser.ProgramContext ctx) {
        Program program = new Program();
        for (int i = 0; i < ctx.importStatement().size(); i++) {
            program.addImport(visitImportStatement(ctx.importStatement().get(i)));
        }
        for (int i = 0; i < ctx.bodyOfProgram().size(); i++) {
            program.addBody(visitBodyOfProgram(ctx.bodyOfProgram().get(i)));
        }
        checkDuplicateClassNames();
        program.toGenerate();
        return program;
    }

    @Override
    public BodyOfProgram visitBodyOfProgram(angularParser.BodyOfProgramContext ctx) {
        BodyOfProgram bodyOfProgram = new BodyOfProgram();

        if (ctx.decorator() != null) {
            bodyOfProgram.setDecorator(visitDecorator(ctx.decorator()));
        }
        if (ctx.classDeclaration() != null) {
            bodyOfProgram.setClassDeclaration(visitClassDeclaration(ctx.classDeclaration()));
        }
        checkRequiredImports();
        bodyOfProgramST.clearImport();
        bodyOfProgramST.clearHtmlIdentifiers();
        return bodyOfProgram;
    }

    protected void checkRequiredImports() {
        boolean unImportedComponent = false;
        if (!bodyOfProgramST.getHtmlIdentifier().isEmpty()) {
            for (Map.Entry<String, Integer> entry : bodyOfProgramST.getHtmlIdentifier().entrySet()) {
                boolean unknownUsedTag = !bodyOfProgramST.getClassInfo().containsKey(entry.getKey());
                if (!unknownUsedTag) {
                    unImportedComponent = !bodyOfProgramST.getImports().containsKey(bodyOfProgramST.getClassInfo().get(entry.getKey()));
                }
                if (unknownUsedTag || unImportedComponent) {
                    try {
                        throw new InvalidComponentUsageException(entry.getKey(), entry.getValue());
                    } catch (InvalidComponentUsageException e) {
                        ErrorHandler.logSemanticError(e);
                    }
                }
            }

        }
    }

    protected void checkDuplicateClassNames() {
        Map<String, Integer> seen = new HashMap<>();

        for (ClassEntry entry : classST.getClasses()) {
            String className = entry.name;
            int currentLine = entry.line;

            if (seen.containsKey(className)) {
                int firstLine = seen.get(className);
                try {
                    throw new DuplicateClassNameException(className, currentLine, firstLine);
                } catch (DuplicateClassNameException e) {
                    ErrorHandler.logSemanticError(e);
                }
            } else {
                seen.put(className, currentLine);
            }
        }
    }
}
