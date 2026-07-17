package SymbolTable;

public class ClassEntry {
    public String name;
    public int line;

    public ClassEntry(String name, int line) {
        this.name = name;
        this.line = line;
    }

    @Override
    public String toString() {
        return
                "line = " + line + '\t' + "name = " + name;
    }
}
