package AST.HtmlAttributes;

public class AltAttribute extends Attributes {
    String alt;

    public void setAlt(String alt) {
        this.alt = alt;
    }

    @Override
    public String toString() {
        return "alt: " + alt;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeHTML("alt" + "= \"\"");
    }
}
