package AST.HtmlAttributes;

public class FunctionCallAttribute extends Attributes {
    String functionName;
    String action;

    public void setFunctionName(String functionName) {
        this.functionName = functionName;
    }

    public void setAction(String action) {
        this.action = action;
    }

    @Override
    public String toString() {
        return "Function Name: " + functionName + "\t" + "action: " + action;
    }

    @Override
    public void toGenerate() {

    }
}
