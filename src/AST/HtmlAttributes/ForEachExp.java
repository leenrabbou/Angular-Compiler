package AST.HtmlAttributes;

import Code_Generation.CustomFile;

public class ForEachExp {
    String dataType;
    String attribute;
    String array;

    public void setForEach(String dataType, String attribute, String array) {
        this.dataType = dataType;
        this.attribute = attribute;
        this.array = array;
    }

    @Override
    public String toString() {
        return dataType + " " + attribute + ": " + array;
    }

}
