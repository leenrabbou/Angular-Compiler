package AST.CssElements;

public class BottomProperty extends CssElement {
    String value;

    public BottomProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "bottom: " + value;
    }

    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("bottom: " + value + ";" + "\n");
    }
}
