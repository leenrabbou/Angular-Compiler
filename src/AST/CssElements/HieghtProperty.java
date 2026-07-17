package AST.CssElements;

public class HieghtProperty extends CssElement {
    String dimension;

    public HieghtProperty(String dimension) {
        this.dimension = dimension;
    }

    @Override
    public String toString() {
        return "height: " + dimension;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("height: " + dimension + ";" + "\n");
    }
}
