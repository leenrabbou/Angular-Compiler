package SymbolTable;

import java.util.HashSet;
import java.util.Set;

public class ComponentPropertiesST {
    private final Set<String> properties;

    public ComponentPropertiesST() {
        properties = new HashSet<>();
    }

    public boolean addProperty(String property) {
        if (this.containsProperty(property)) {
            return false; // duplicate property found
        }
        properties.add(property);
        return true;
    }

    public boolean containsProperty(String property) {
        return properties.contains(property);
    }
}
