package AST.CssElements;

public class InsetProperty extends CssElement {
    int number;

    public InsetProperty(int value) {
        this.number = value;
    }

    @Override
    public String toString() {
        return "inset: " + number;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("inset: " + number + ";" + "\n");
    }
}
