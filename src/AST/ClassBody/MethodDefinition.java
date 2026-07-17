package AST.ClassBody;

import java.util.ArrayList;

public class MethodDefinition extends ClassBody {
    String methodName;
    ArrayList<Parameters> parameters;
    String methodType;

    public MethodDefinition() {
        this.parameters = new ArrayList<>();
    }

    public void setMethodType(String methodType) {
        this.methodType = methodType;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    public void addParameter(Parameters para) {
        this.parameters.add(para);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Name of Method: \t");
        stringBuilder.append(methodName);
        stringBuilder.append("\n");
        if (!parameters.isEmpty()) {
            stringBuilder.append("Parameters of Method: \t");
            for (Parameters parameter : parameters) {
                stringBuilder.append(parameter);
                stringBuilder.append("\n");
            }
        } else {
            stringBuilder.append("No Parameters for Method.\n");
        }
        if (methodType != null) {
            stringBuilder.append("Type of Method: \t");
            stringBuilder.append(methodType);
        }
        return stringBuilder.toString();
    }

    public void toGenerate() {
    }
}
