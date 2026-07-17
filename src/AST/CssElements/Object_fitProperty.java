package AST.CssElements;

public class Object_fitProperty extends CssElement {
    String value;

    public Object_fitProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "object-fit: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("object-fit: " + value + ";" + "\n");
    }
}
