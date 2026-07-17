package AST.HtmlElement;

import AST.HtmlContents.HtmlContent;
import Code_Generation.CustomFile;

import java.util.ArrayList;

public class TwoTagsHtmlElement extends HtmlElement {
    OpenTag openTag;
    ArrayList<HtmlContent> htmlContents;
    CloseTag closeTag;

    public TwoTagsHtmlElement() {
        htmlContents = new ArrayList<>();
    }

    public void setOpenTag(OpenTag openTag) {
        this.openTag = openTag;
    }

    public void addHtmlContent(HtmlContent htmlContent) {
        this.htmlContents.add(htmlContent);
    }

    public void setCloseTag(CloseTag closeTag) {
        this.closeTag = closeTag;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(openTag);
        stringBuilder.append("\n");

        for (HtmlContent htmlContent : this.htmlContents) {
            stringBuilder.append(htmlContent);
            stringBuilder.append("\n");
        }

        stringBuilder.append(closeTag);

        return stringBuilder.toString();
    }

    public void toGenerate() {

        openTag.toGenerate();
        CustomFile.writeHTML(">\n");
        for (HtmlContent content : this.htmlContents) {
            CustomFile.writeHTML("  ");
            content.toGenerate();
            CustomFile.writeHTML("\n");
        }
        closeTag.toGenerate();
    }
}
