package SymbolTable;

import java.util.*;

public class bodyOfProgramST {
    private Map<String, String> classInfo;
    private String selector;
    private Map<String, Integer> imports;
    private Map<String, Integer> htmlIdentifier;


    public bodyOfProgramST() {
        this.classInfo = new HashMap<>();
        this.imports = new LinkedHashMap<>();
        this.htmlIdentifier = new LinkedHashMap<>();
    }

    public Map<String, String> getClassInfo() {
        return classInfo;
    }

    public String getSelector() {
        return selector;
    }

    public Map<String, Integer> getHtmlIdentifier() {
        return htmlIdentifier;
    }

    public Map<String, Integer> getImports() {
        return imports;
    }

    public void setSelector(String selector) {
        this.selector = selector;
    }

    public void addClass(String className) {
        this.classInfo.put(selector, className);
    }

    public void addImport(String imports, int lineNumber) {
        this.imports.put(imports, lineNumber);
    }

    public void addHtmlIdentifier(String id, int lineNumber) {
        this.htmlIdentifier.put(id, lineNumber);
    }

    public void clearImport() {
        this.imports.clear();
    }

    public void clearHtmlIdentifiers() {
        this.htmlIdentifier.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Selector: ").append(selector).append("\n");
        sb.append("Class Info:\n");
        for (Map.Entry<String, String> entry : classInfo.entrySet()) {
            sb.append("  Selector: ").append(entry.getKey())
                    .append(", Class Name: ").append(entry.getValue()).append("\n");
        }
        sb.append("Imports:\n");
        for (Map.Entry<String, Integer> imp : imports.entrySet()) {
            sb.append("  ").append(imp.getKey())
                    .append(" (line ").append(imp.getValue()).append(")\n");
        }

        sb.append("Html Identifier:\n");
        for (Map.Entry<String, Integer> id : htmlIdentifier.entrySet()) {
            sb.append("  ").append(id.getKey())
                    .append(" (line ").append(id.getValue()).append(")\n");
        }
        return sb.toString();
    }

}
