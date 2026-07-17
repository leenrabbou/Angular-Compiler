package AST.CssElements;

public class alignItemsProperty extends CssElement {
    String value;

    public alignItemsProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "align-items: " + value;
    }

    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("align-items: " + value + ";" + "\n");
    }

}
