package AST;

import AST.Class.ClassDeclaration;
import AST.Decorator.Decorator;

import java.util.ArrayList;

public class BodyOfProgram {
    Decorator decorator;
    ClassDeclaration classDeclaration;

    public void setDecorator(Decorator decorator) {
        this.decorator = decorator;
    }

    public void setClassDeclaration(ClassDeclaration classDeclaration) {
        this.classDeclaration = classDeclaration;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();

        if (this.decorator != null) {
            stringBuilder.append(this.decorator);
            stringBuilder.append("\n");
        }
        stringBuilder.append(classDeclaration);
        stringBuilder.append("\n");

        return stringBuilder.toString();
    }

    public void toGenerate() {
        classDeclaration.toGenerate();
    }
}

