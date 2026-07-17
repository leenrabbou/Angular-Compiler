package AST.ClassBody;

import AST.BodyOfProgram;
import AST.Import.ImportStatement;

import java.util.ArrayList;

public class PropertyDefinition extends ClassBody {
    public PropertyDefinition() {
        propertyParameters = new ArrayList<>();
    }

    ArrayList<Parameters> propertyParameters;
    String propertyType;// input or output
    String propertyName;

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public void addParameter(Parameters parameter) {
        propertyParameters.add(parameter);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(propertyName + "\n");
        stringBuilder.append(propertyType + "\n");

        for (Parameters parameter : this.propertyParameters) {
            stringBuilder.append(parameter);
            stringBuilder.append("\n");
        }

        stringBuilder.append("\n");
        return stringBuilder.toString();
    }

    public void toGenerate() {

    }
}
