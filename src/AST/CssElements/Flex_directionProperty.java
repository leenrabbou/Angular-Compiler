package AST.CssElements;

public class Flex_directionProperty extends CssElement {
    String value;

    public Flex_directionProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "flex-direction: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("flex-direction: " + value + ";" + "\n");
    }
}
