package AST.HtmlElement;

import AST.HtmlAttributes.Attributes;
import Code_Generation.CustomFile;

public class CloseTag {
    HtmlComponent htmlComponent;

    public void setHtmlComponent(HtmlComponent htmlComponent) {
        this.htmlComponent = htmlComponent;
    }

    @Override
    public String toString() {

        return "close tag:" + "\t" +
                htmlComponent.toString();
    }

    public void toGenerate() {
        if (htmlComponent.htmlItem != null) {
            if (!htmlComponent.htmlItem.item.contains("main")) {
                CustomFile.writeHTML("</");
                htmlComponent.toGenerate();
                Code_Generation.CustomFile.writeHTML(">\n");
            }
        }
    }

}
