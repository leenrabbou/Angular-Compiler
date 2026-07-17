package SymbolTable;

import java.util.ArrayList;

public class Scope {
    String name;
    Scope parent;
    ArrayList<Row> rows;

    public Scope(String name, Scope parent) {
        this.parent = parent;
        this.name = name;
        this.rows = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public Scope getParent() {
        return parent;
    }

    public ArrayList<Row> getRows() {
        return rows;
    }

    public void addRow(Row row) {
        this.rows.add(row);
    }
}
