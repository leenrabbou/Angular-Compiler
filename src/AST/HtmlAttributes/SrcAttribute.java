package AST.HtmlAttributes;

public class SrcAttribute extends Attributes {
    String src;

    public void setSrc(String src) {
        this.src = src;
    }

    @Override
    public String toString() {
        return "src: " + src;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeHTML("src" + "= \"\"");
    }
}
