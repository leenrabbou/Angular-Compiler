package SymbolTable;

public class Row {
    String name;
    String type;
    String value;

    public Row(String name, String type, String value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }

    @Override
    public String toString() {
        return String.format("%-20s %-20s %-20s", name, type, value);
    }
}
