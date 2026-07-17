package AST.HtmlElement;

import AST.HtmlAttributes.Attributes;
import Code_Generation.CustomFile;

import java.util.ArrayList;

public class SelfClosingTagHtmlElement extends HtmlElement {
    String item;
    ArrayList<Attributes> attributes;

    public SelfClosingTagHtmlElement() {
        this.attributes = new ArrayList<>();
    }

    public void setItem(String item) {
        this.item = item;
    }

    public void addAttribute(Attributes attribute) {
        this.attributes.add(attribute);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("self closing tag: ").append(item);
        stringBuilder.append("\n");

        stringBuilder.append("{" + "\n");
        for (Attributes attribute : this.attributes) {
            stringBuilder.append("\t");
            stringBuilder.append(attribute);
            stringBuilder.append("\n");
        }
        stringBuilder.append("}" + "\n");
        return stringBuilder.toString();
    }

    public void toGenerate() {
        CustomFile.writeHTML("<" + item);
        for (Attributes attribute : this.attributes) {
            attribute.toGenerate();
        }
        Code_Generation.CustomFile.writeHTML("/>\n");
    }
}
