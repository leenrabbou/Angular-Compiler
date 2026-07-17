package AST.HtmlAttributes;

public class ClassNameAttribute extends Attributes {
    String className;

    public void setClassName(String className) {
        this.className = className;
    }

    @Override
    public String toString() {
        return "className: " + className;
    }

    @Override
    public void toGenerate() {
        if (className.contains("dialog-backdrop")) {
            Code_Generation.CustomFile.writeHTML(" class" + "=\"" + className + "\"" + " style=\"display: none\"");
        } else {
            Code_Generation.CustomFile.writeHTML(" class" + "=\"" + className + "\"" + " ");
        }
    }
}
