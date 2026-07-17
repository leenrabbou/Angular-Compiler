package AST.HtmlElement;

import Code_Generation.CustomFile;

import java.util.Objects;

public class HtmlItem {
    String item;

    public void setItem(String item) {
        this.item = item;
    }

    @Override
    public String toString() {
        return "HtmlItem: " + item;
    }

    public void toGenerate() {
        if (!item.contains("main")) {
            CustomFile.writeHTML(item);
        }
    }
}
