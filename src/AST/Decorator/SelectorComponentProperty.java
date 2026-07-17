package AST.Decorator;

public class SelectorComponentProperty extends ComponentProperty {
    String selector;

    public void setSelector(String selector) {
        this.selector = selector;
    }

    @Override
    public String toString() {
        return "Selector: " + this.selector;
    }
}
