package AST.CssElements;

public class BorderProperty extends CssElement {
    String value;
    String type;
    String color;

    public BorderProperty(String value, String type, String color) {
        this.value = value;
        this.type = type;
        this.color = color;
    }


    @Override
    public String toString() {
        return "border: " + "value: " + value + "type: " + type + "color: " + color;
    }

    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("border: " + value + " " + type + " " + color + ";" + "\n");
    }
}