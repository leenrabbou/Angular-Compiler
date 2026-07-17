package AST.CssElements;

public class PositionProperty extends CssElement {
    String value;

    public PositionProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "position: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("position: " + value + ";" + "\n");
    }
}
