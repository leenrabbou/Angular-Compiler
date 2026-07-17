package AST.Decorator;

import AST.Css.CssContent;
import AST.HtmlElement.HtmlElement;

import java.util.ArrayList;

public class StylesComponentProperty extends ComponentProperty {
    ArrayList<CssContent> cssContents;

    public StylesComponentProperty() {
        this.cssContents = new ArrayList<>();
    }

    public void addCssContent(CssContent cssContent) {
        cssContents.add(cssContent);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("styles:\n");
        stringBuilder.append("-------------------");
        stringBuilder.append("\n");
        for (CssContent cssContent : this.cssContents) {
            stringBuilder.append(cssContent);
            stringBuilder.append("\n");
        }
        stringBuilder.append("-------------------");
        return stringBuilder.toString();
    }
}
