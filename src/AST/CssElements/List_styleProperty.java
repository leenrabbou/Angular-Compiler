package AST.CssElements;

public class List_styleProperty extends CssElement {
    String value;

    public List_styleProperty(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "list-style: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("list-style: " + value + ";" + "\n");
    }
}
