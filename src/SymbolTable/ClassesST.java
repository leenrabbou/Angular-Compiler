package SymbolTable;

import java.util.ArrayList;
import java.util.Map;

public class ClassesST {
    private ArrayList<ClassEntry> classes;

    public ClassesST() {
        this.classes = new ArrayList<ClassEntry>();
    }

    public ArrayList<ClassEntry> getClasses() {
        return classes;
    }

    public void setClasses(ArrayList<ClassEntry> entry) {
        this.classes = classes;
    }

    public void addName(ClassEntry classEntry) {
        classes.add(classEntry);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (ClassEntry entry : classes) {
            stringBuilder.append(entry);
            stringBuilder.append("\n");
        }
        return stringBuilder.toString();
    }
}
