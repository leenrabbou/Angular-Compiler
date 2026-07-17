package AST.CssElements;

public class TopProperty extends CssElement {
    String value;

    public TopProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "top: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("top: " + value + ";" + "\n");
    }
}
