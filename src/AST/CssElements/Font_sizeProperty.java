package AST.CssElements;

public class Font_sizeProperty extends CssElement {
    String value;

    public Font_sizeProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "font-size: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("font-size: " + value + ";" + "\n");
    }
}
