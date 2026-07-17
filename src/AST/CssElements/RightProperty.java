package AST.CssElements;

public class RightProperty extends CssElement {
    String value;

    public RightProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "right: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("right: " + value + ";" + "\n");
    }
}
