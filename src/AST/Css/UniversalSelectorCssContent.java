package AST.Css;

import AST.CssElements.CssElement;

import java.util.ArrayList;

public class UniversalSelectorCssContent extends CssContent {
    ArrayList<CssElement> cssElements;

    public UniversalSelectorCssContent() {
        this.cssElements = new ArrayList<>();
    }

    public void addCssElement(CssElement cssElement) {
        this.cssElements.add(cssElement);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("universal selector:");
        stringBuilder.append("\n");

        for (CssElement cssElement : this.cssElements) {
            stringBuilder.append(cssElement);

        }

        return stringBuilder.toString();
    }

    public void toGenerate() {
        Code_Generation.CustomFile.writeCSS("* {");
        Code_Generation.CustomFile.writeCSS("\n");
        for (CssElement cssElement : this.cssElements) {
            cssElement.toGenerate();
        }
        Code_Generation.CustomFile.writeCSS("}\n\n");
    }


}
