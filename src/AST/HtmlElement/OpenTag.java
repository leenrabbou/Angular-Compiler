package AST.HtmlElement;

import AST.HtmlAttributes.Attributes;
import Code_Generation.CustomFile;

import java.util.ArrayList;

public class OpenTag {
    HtmlComponent htmlComponent;
    ArrayList<Attributes> attributes;

    public OpenTag() {
        attributes = new ArrayList<>();
    }

    public void setHtmlComponent(HtmlComponent htmlComponent) {
        this.htmlComponent = htmlComponent;
    }

    public void addAttribute(Attributes attribute) {
        this.attributes.add(attribute);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append("open tag:" + "\t");
        stringBuilder.append(htmlComponent);
        stringBuilder.append("\n");
        for (Attributes attribute : this.attributes) {
            stringBuilder.append(attribute);
            stringBuilder.append("\n");
        }

        return stringBuilder.toString();
    }

    public void toGenerate() {
        if (htmlComponent.htmlItem != null) {
            if (!htmlComponent.htmlItem.item.contains("main")) {

                CustomFile.writeHTML("<");
                htmlComponent.toGenerate();
                for (Attributes attribute : this.attributes) {
                    attribute.toGenerate();
                }
                Code_Generation.CustomFile.writeHTML(">");
            }
        }
    }
}
