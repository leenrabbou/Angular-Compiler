package AST.CssElements;

import java.util.ArrayList;

public class PaddingProperty extends CssElement {
    ArrayList<String> dimensions;

    public PaddingProperty() {
        this.dimensions = new ArrayList<>();
    }

    public void addDimension(String dimension) {
        this.dimensions.add(dimension);
    }

    public String getDimension() {
        StringBuilder stringBuilder = new StringBuilder();

        for (String dimension : this.dimensions) {
            stringBuilder.append(dimension);
            stringBuilder.append(" ");
        }

        return stringBuilder.toString();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("padding: ");

        for (String dimension : this.dimensions) {
            stringBuilder.append(dimension);
            stringBuilder.append(" ");
        }

        return stringBuilder.toString();
    }

    @Override
    public void toGenerate() {
        StringBuilder sb = new StringBuilder();
        sb.append("padding: ");

        for (String val : this.dimensions) {
            sb.append(val).append(" ");
        }

        sb.append(";");
        sb.append("\n");
        Code_Generation.CustomFile.writeCSS(sb.toString());
    }
}
