package AST.CssElements;

public class LeftProperty extends CssElement {
    String value;

    public LeftProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "left: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("left: " + value + ";" + "\n");
    }
}
