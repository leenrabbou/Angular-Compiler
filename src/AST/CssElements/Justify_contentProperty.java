package AST.CssElements;

public class Justify_contentProperty extends CssElement {
    String value;

    public Justify_contentProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "justify_content: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("justify-content: " + value + ";" + "\n");
    }
}
