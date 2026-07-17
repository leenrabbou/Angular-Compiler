package AST.Decorator;

import java.util.ArrayList;

public class Decorator {
    ArrayList<ComponentProperty> components;

    public Decorator() {
        this.components = new ArrayList<>();
    }

    public void addComponent(ComponentProperty component) {
        components.add(component);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();

        for (ComponentProperty component : this.components) {
            stringBuilder.append(component);
            stringBuilder.append("\n");
        }

        return stringBuilder.toString();
    }
}
