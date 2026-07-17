package SymbolTable;

import java.util.ArrayList;

public class SymbolTable {
    Scope currentScope;

    ArrayList<Scope> scopes = new ArrayList<>();

    public SymbolTable() {
        this.currentScope = new Scope("Global", null);
        this.scopes.add(this.currentScope);
    }

    public void enterScope(String name) {
        Scope scope = new Scope(name, currentScope);
        this.scopes.add(scope);
        this.currentScope = scope;
    }

    public void exitScope() {
        // get the parent scope
        Scope parent = this.currentScope.getParent();

        // if I`m not in the global scope
        if (parent != null) {
            // get back to the parent
            this.currentScope = parent;
        }
    }

    public void addRow(Row row) {
        currentScope.addRow(row);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n\n" + "============================== SymbolTable ==============================" + "\n\n");

        for (Scope scope : scopes) {
            String parentName =
                    (scope.getParent() == null)
                            ? "null"
                            : scope.getParent().getName();

            stringBuilder.append("Scope Name: " + scope.getName() + "\t-\t");
            stringBuilder.append("Scope Parent: " + parentName);
            stringBuilder.append("\n" + "------------------------------------------------------------------------" + "\n");

            stringBuilder.append(String.format("%-20s %-20s %-20s", "Name", "Type", "Value"));
            stringBuilder.append("\n" + "-------------------------" + "\n");


            ArrayList<Row> rows = scope.getRows();
            for (Row row : rows) {
                stringBuilder.append(row.toString());
                stringBuilder.append("\n");
            }
            stringBuilder.append("\n" + "-------------------------" + "\n");
        }

        stringBuilder.append("\n");
        return stringBuilder.toString();
    }
}
