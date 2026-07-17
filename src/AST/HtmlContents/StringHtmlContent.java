package AST.HtmlContents;

import Code_Generation.CustomFile;

public class StringHtmlContent extends HtmlContent {
    String content;

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "string content: " + content;
    }

    public void toGenerate() {
        CustomFile.writeHTML(content);
    }
}