package AST.Decorator;

import AST.HtmlElement.HtmlElement;

import java.util.ArrayList;

public class TemplateComponentProperty extends ComponentProperty {
    ArrayList<HtmlElement> htmlElements;

    public TemplateComponentProperty() {
        this.htmlElements = new ArrayList<>();
    }

    public void addHtmlElement(HtmlElement htmlElement) {
        htmlElements.add(htmlElement);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("template:\n");
        stringBuilder.append("-------------------");
        stringBuilder.append("\n");
        for (HtmlElement htmlElement : this.htmlElements) {
            stringBuilder.append(htmlElement);
            stringBuilder.append("\n");
        }
        stringBuilder.append("-------------------");
        return stringBuilder.toString();
    }
}
