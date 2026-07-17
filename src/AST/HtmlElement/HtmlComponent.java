package AST.HtmlElement;

import AST.HtmlAttributes.Attributes;
import Code_Generation.CustomFile;

public class HtmlComponent {
    HtmlItem htmlItem;
    String identifier;

    public void setHtmlItem(HtmlItem htmlItem) {
        this.htmlItem = htmlItem;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (htmlItem != null) {
            stringBuilder.append(htmlItem);
        } else {
            stringBuilder.append("html Component:" + "\t").append(identifier);
        }

        return stringBuilder.toString();
    }

    public void toGenerate() {
        if (htmlItem != null) {
            htmlItem.toGenerate();
        }
    }
}
