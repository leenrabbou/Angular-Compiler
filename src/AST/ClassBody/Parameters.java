package AST.ClassBody;

public class Parameters {
    String parameterName;
    String parameterType;

    public void setParameterType(String parameterType) {
        this.parameterType = parameterType;
    }

    public void setParameterName(String parameterName) {
        this.parameterName = parameterName;
    }

    @Override
    public String toString() {
        return "Name of parameter: " + parameterName + "\t-\tType: " + parameterType + "\n";
    }
}
