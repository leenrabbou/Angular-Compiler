package AST.CssElements;

public class DisplayProperty extends CssElement {
    String displayValue;

    public DisplayProperty(String displayValue) {
        this.displayValue = displayValue;
    }

    @Override
    public String toString() {
        return "display: " + displayValue;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("display: " + displayValue + ";" + "\n");
    }
}
