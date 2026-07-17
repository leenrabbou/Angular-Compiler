package AST.CssElements;

public class Border_radiusProperty extends CssElement {
    String value;

    public Border_radiusProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "border-radius: " + value;
    }

    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("border-radius: " + value + ";" + "\n");
    }
}
