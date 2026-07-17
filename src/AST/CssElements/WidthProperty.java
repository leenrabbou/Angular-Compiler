package AST.CssElements;

public class WidthProperty extends CssElement {
    String dimension;

    public WidthProperty(String dimension) {
        this.dimension = dimension;
    }

    @Override
    public String toString() {
        return "width: " + dimension;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("width: " + dimension + ";" + "\n");
    }
}
