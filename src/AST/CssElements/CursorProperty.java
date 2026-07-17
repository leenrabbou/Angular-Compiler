package AST.CssElements;

public class CursorProperty extends CssElement {
    String value;

    public CursorProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "cursor: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("cursor: " + value + ";" + "\n");
    }
}
