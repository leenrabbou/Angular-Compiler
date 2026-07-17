package AST.CssElements;

public class GapProperty extends CssElement {
    String value;

    public GapProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "gap: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("gap: " + value + ";" + "\n");
    }
}