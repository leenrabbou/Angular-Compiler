package Visitor;

import AST.Import.ImportStatement;
import Antlr.angularParser;
import Antlr.angularParserBaseVisitor;
import SymbolTable.SymbolTable;
import SymbolTable.bodyOfProgramST;
import SymbolTable.ClassesST;

public class ImportVisitor extends angularParserBaseVisitor {
    SymbolTable symbolTable = new SymbolTable();
    bodyOfProgramST bodyOfProgramST = new bodyOfProgramST();
    ClassesST classST = new ClassesST();

    @Override
    public ImportStatement visitImportStatement(angularParser.ImportStatementContext ctx) {
        ImportStatement importStatement = new ImportStatement();

        importStatement.setPath(visitStringQ(ctx.STRINGQ().toString()));
        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            importStatement.addImport(ctx.IDENTIFIER().get(i).toString());
        }
        return importStatement;
    }

    public String visitStringQ(String STRINGQ) {
        return (STRINGQ == null || STRINGQ.isEmpty())
                ? null
                : STRINGQ.substring(1, STRINGQ.length() - 1);
    }
}
