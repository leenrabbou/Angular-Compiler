package AST.CssElements;

public class Font_weightProperty extends CssElement {
    String value;

    public Font_weightProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "font-weight: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("font-weight: " + value + ";" + "\n");
    }
}
