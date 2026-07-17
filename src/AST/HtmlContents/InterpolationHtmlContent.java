package AST.HtmlContents;

public class InterpolationHtmlContent extends HtmlContent {
    String name;
    String attribute;

    public void setName(String name) {
        this.name = name;
    }

    public void setAttribute(String attribute) {
        this.attribute = attribute;
    }

    @Override
    public String toString() {
        return "Interpolation: " + '\n' + "variable name: " + name + '\t' + "variable attribute: " + attribute;
    }

    public void toGenerate() {
    }

}
