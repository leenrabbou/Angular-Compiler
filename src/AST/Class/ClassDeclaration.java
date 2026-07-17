package AST.Class;

import AST.ClassBody.ClassBody;
import AST.CssElements.CssElement;

import java.util.ArrayList;

public class ClassDeclaration {
    String className;
    String extendedClass;
    ArrayList<ClassBody> classBody;

    public ClassDeclaration() {
        this.classBody = new ArrayList<>();
    }

    public void addClassBody(ClassBody body) {
        this.classBody.add(body);
    }

    public String getExtendedClass() {
        return extendedClass;
    }

    public void setExtendedClass(String extendedClass) {
        this.extendedClass = extendedClass;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Class Name:\t");
        stringBuilder.append(className);
        stringBuilder.append("\n");
        if (extendedClass != null) {
            stringBuilder.append("Extended Class:\t");
            stringBuilder.append(extendedClass);
            stringBuilder.append("\n");
        }
        if (!classBody.isEmpty()) {
            stringBuilder.append("Class Body:");
            stringBuilder.append("\n");
            stringBuilder.append("--------------------------------------");
            stringBuilder.append("\n");
            for (ClassBody body : classBody) {
                stringBuilder.append(body);
            }
            stringBuilder.append("\n");
            stringBuilder.append("--------------------------------------");
        }
        return stringBuilder.toString();
    }

    public void toGenerate() {
        for (ClassBody body : this.classBody) {
            body.toGenerate();
        }

    }
}
