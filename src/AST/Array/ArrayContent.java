package AST.Array;

import java.util.ArrayList;

public class ArrayContent {
    ArrayList<ArrayItem> arrayItems;

    public ArrayContent() {
        this.arrayItems = new ArrayList<>();
    }

    public void addArrayItem(ArrayItem arrayItem) {
        this.arrayItems.add(arrayItem);
    }

    public ArrayList<ArrayItem> getArrayItems() {
        return arrayItems;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (!arrayItems.isEmpty()) {
            for (ArrayItem item : arrayItems) {
                stringBuilder.append(item);
            }
        } else {
            stringBuilder.append("No Items.");
        }
        stringBuilder.append("\n");
        return stringBuilder.toString();
    }

    public void toGenerate() {
        Code_Generation.CustomFile.addJSVariable("{\n");
        for (ArrayItem ar : arrayItems) {
            ar.toGenerate();
        }
        Code_Generation.CustomFile.addJSVariable("\n},\n");
    }
}
