package AST;

import AST.Import.ImportStatement;

import java.util.ArrayList;

public class Program {
    ArrayList<ImportStatement> imports;
    ArrayList<BodyOfProgram> bodyOfProgram;

    public Program() {
        imports = new ArrayList<>();
        bodyOfProgram = new ArrayList<>();
    }

    public void addImport(ImportStatement importStatement) {
        imports.add(importStatement);
    }

    public void addBody(BodyOfProgram body) {
        bodyOfProgram.add(body);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (ImportStatement importStatement : this.imports) {
            stringBuilder.append(importStatement);
            stringBuilder.append("\n");
        }
        stringBuilder.append("\n");
        for (BodyOfProgram bodyOfProgram : this.bodyOfProgram) {
            stringBuilder.append(bodyOfProgram);
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }

    public void toGenerate() {
        Code_Generation.CustomFile.addJSVariable("const state = {");
        Code_Generation.CustomFile.addJSVariable("\n");
        for (BodyOfProgram body : this.bodyOfProgram) {
            body.toGenerate();
        }
        Code_Generation.CustomFile.addJSVariable("};\n\n");
    }
}
