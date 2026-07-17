package AST.CssElements;

public class Flex_growProperty extends CssElement {
    int value;

    public Flex_growProperty(int value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "flex-grow: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("flex-grow: " + value + ";" + "\n");
    }
}
