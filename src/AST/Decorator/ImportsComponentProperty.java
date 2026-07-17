package AST.Decorator;

import java.util.ArrayList;

public class ImportsComponentProperty extends ComponentProperty {
    ArrayList<String> importsModules;

    public ImportsComponentProperty() {
        importsModules = new ArrayList<>();
    }

    public void addImport(String importsModule) {
        this.importsModules.add(importsModule);
    }

    @Override
    public String toString() {
        return "imports modules:" + importsModules;
    }
}
