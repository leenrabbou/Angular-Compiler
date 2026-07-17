package AST.CssElements;

import java.util.ArrayList;

public class Box_shodowProperty extends CssElement {
    ArrayList<String> values;
    String color;

    public Box_shodowProperty(String color) {
        this.values = new ArrayList<>();
        this.color = color;
    }

    public void addValue(String value) {
        values.add(value);
    }

    public String getValues() {
        StringBuilder stringBuilder = new StringBuilder();

        for (String value : values) {
            stringBuilder.append(value);
            stringBuilder.append(" ");
        }

        stringBuilder.append(color);
        return stringBuilder.toString();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("box-shadow: ");

        for (String value : values) {
            stringBuilder.append(value);
            stringBuilder.append(" ");
        }

        stringBuilder.append(color);
        return stringBuilder.toString();
    }

    public void toGenerate() {
        StringBuilder sb = new StringBuilder();
        sb.append("box-shadow: ");

        for (String val : this.values) {
            sb.append(val).append(" ");
        }
        sb.append(color).append(";").append("\n");
        Code_Generation.CustomFile.writeCSS(sb.toString());
    }
}
