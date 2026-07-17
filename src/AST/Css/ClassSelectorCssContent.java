package AST.Css;

import AST.CssElements.CssElement;
import Code_Generation.CustomFile;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class ClassSelectorCssContent extends CssContent {
    String className;
    ArrayList<String> htmlItems;
    ArrayList<CssElement> cssElements;

    private static final Set<String> generatedJsVariables = new HashSet<>();

    public ClassSelectorCssContent(String className) {
        this.className = className;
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

        stringBuilder.append(className).append(" class ");

        for (String htmlItem : this.htmlItems) {
            stringBuilder.append(htmlItem).append(" ");
        }

        stringBuilder.append("selector:\n");

        for (CssElement cssElement : this.cssElements) {
            stringBuilder.append(cssElement).append("\n");
        }

        return stringBuilder.toString();
    }

    public void toGenerate() {
        CustomFile.writeCSS("." + className + " ");
        for (String htmlItem : this.htmlItems) {
            CustomFile.writeCSS(htmlItem);
        }
        CustomFile.writeCSS("{\n");
        for (CssElement cssElement : this.cssElements) {
            cssElement.toGenerate();
        }
        CustomFile.writeCSS("}\n\n");

        if (!generatedJsVariables.contains(className)) {
            if (className.equals("name") || className.equals("desc")) {
                CustomFile.addJSVariable(
                        "const " + CustomFile.kebabToCamel(className) +"El"+
                                " = productCard.querySelector('." + className + "')\n"
                );
            } else {
                CustomFile.addJSVariable(
                        "const " + CustomFile.kebabToCamel(className) +
                                " = document.querySelector('." + className + "')\n"
                );
            }
            generatedJsVariables.add(className);
        }
    }
}

