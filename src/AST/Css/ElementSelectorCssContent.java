package AST.Css;

import AST.CssElements.CssElement;
import Code_Generation.CustomFile;

import java.util.ArrayList;

public class ElementSelectorCssContent extends CssContent {
    ArrayList<String> htmlItems;
    ArrayList<CssElement> cssElements;

    public ElementSelectorCssContent() {
        this.cssElements = new ArrayList<>();
        this.htmlItems = new ArrayList<>();
    }

    public void addHtmlItem(String htmlItem) {
        this.htmlItems.add(htmlItem);
    }

    public void addCssElement(CssElement cssElement) {
        this.cssElements.add(cssElement);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();

        for (String htmlItem : this.htmlItems) {
            stringBuilder.append(htmlItem);
            stringBuilder.append(" ");
        }

        stringBuilder.append("selector:");
        stringBuilder.append("\n");

        for (CssElement cssElement : this.cssElements) {
            stringBuilder.append(cssElement);

        }

        return stringBuilder.toString();
    }

    @Override
    public void toGenerate() {

        for (String htmlItem : this.htmlItems) {
            Code_Generation.CustomFile.writeCSS(htmlItem);
            if (htmlItem.equals("img")) {
                CustomFile.addJSVariable(
                        "const " + CustomFile.kebabToCamel(htmlItem) + "El" +
                                " = productCard.querySelector('" + htmlItem + "')\n"
                );
            } else {
                CustomFile.addJSVariable(
                        "const " + CustomFile.kebabToCamel(htmlItem) +
                                " = document.querySelector('." + htmlItem + "')\n"
                );
            }
        }
        Code_Generation.CustomFile.writeCSS("{");
        Code_Generation.CustomFile.writeCSS("\n");
        for (CssElement cssElement : this.cssElements) {
            cssElement.toGenerate();
        }
        Code_Generation.CustomFile.writeCSS("}\n\n");
    }
}
