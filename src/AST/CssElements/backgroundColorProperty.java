package AST.CssElements;

public class backgroundColorProperty extends CssElement {
    String color;

    public backgroundColorProperty(String value) {
        this.color = value;
    }

    @Override
    public String toString() {
        return "background-color: " + color;
    }

    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("background-color: " + color + ";" + "\n");
    }
}
