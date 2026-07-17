import AST.Program;
import Antlr.angularLexer;
import Antlr.angularParser;
import Code_Generation.CustomFile;
import Visitor.AngularVisitor;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import static org.antlr.v4.runtime.CharStreams.fromFileName;

public class Main {
    public static void main(String[] args) throws Exception {
        int n = 3;
        String source = "tests/test" + n + ".txt";
        CustomFile.init(
                "gen-files/index" + n + ".html",
                "gen-files/style" + n + ".css",
                "gen-files/script" + n + ".js"
        );
        CharStream charStream = fromFileName(source);
        angularLexer lexer = new angularLexer(charStream);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        angularParser parser = new angularParser(tokens);
        ParseTree ast = parser.program();
        AngularVisitor visitor = new AngularVisitor();
        Program program = (Program) visitor.visit(ast);
        System.out.println(program);
        CustomFile.close();
    }
}
