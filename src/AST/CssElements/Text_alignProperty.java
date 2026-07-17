package AST.CssElements;

public class Text_alignProperty extends CssElement {
    String value;

    public Text_alignProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "text-align: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("text-align: " + value + ";" + "\n");
    }
}
