package AST.HtmlAttributes;

public class AcAttribute extends Attributes {
    String identifier;
    String value;

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "ac: " + identifier + "\t" + "value: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeHTML(identifier + "= \"\" ");
    }
}
