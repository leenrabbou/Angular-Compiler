package AST.ClassBody;

public class VariableDefinition extends ClassBody {
    String variableName;
    String variableValue;

    public void setVariableValue(String variableValue) {
        this.variableValue = variableValue;
    }

    public void setVariableName(String variableName) {
        this.variableName = variableName;
    }

    @Override
    public String toString() {
        return "Name of Variable: " + variableName + "\t-\t" + "value of Variable: " + variableValue + "\n";
    }

    public void toGenerate() {
        Code_Generation.CustomFile.addJSVariable(variableName + ": " + variableValue + ",\n");
    }
}
