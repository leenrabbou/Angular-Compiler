package AST.Import;

import java.util.ArrayList;

public class ImportStatement {
    ArrayList<String> importList;
    String path;

    public ImportStatement() {
        importList = new ArrayList<>();
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void addImport(String child) {
        importList.add(child);
    }

    @Override
    public String toString() {
        return "Imports:" + importList +
                "\t" +
                "Path:" + path;
    }
}
