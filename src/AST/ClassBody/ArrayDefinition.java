package AST.ClassBody;

import AST.Array.ArrayContent;
import AST.Array.ArrayItem;

import java.util.ArrayList;

public class ArrayDefinition extends ClassBody {
    String arrayName;
    ArrayList<ArrayContent> arrayContent;
    ArrayList<ArrayItem> arrayItems;

    public ArrayDefinition() {
        this.arrayContent = new ArrayList<>();
        this.arrayItems = new ArrayList<>();
    }

    public void addArrayContent(ArrayContent arrayContent) {
        this.arrayContent.add(arrayContent);
    }

    public void addArrayItem(ArrayItem arrayItem) {
        this.arrayItems.add(arrayItem);
    }

    public void setArrayName(String arrayName) {
        this.arrayName = arrayName;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Name of Array: ");
        stringBuilder.append(arrayName);
        stringBuilder.append("\t-");
        if (!arrayContent.isEmpty()) {
            stringBuilder.append("\tArray Content: \n");
            stringBuilder.append("************\n");
            for (ArrayContent ar : arrayContent) {
                stringBuilder.append(ar);
            }
            stringBuilder.append("************");
        } else if (!arrayItems.isEmpty()) {
            stringBuilder.append("\tArray Items: \n");
            stringBuilder.append("************\n");
            for (ArrayItem ar : arrayItems) {
                stringBuilder.append(ar);
            }
            stringBuilder.append("************");
        } else {
            stringBuilder.append("\t, The Array is Empty.");
        }
        stringBuilder.append("\n");
        return stringBuilder.toString();
    }

    public void toGenerate() {
        if (!arrayContent.isEmpty()) {
            Code_Generation.CustomFile.addJSVariable(arrayName + ": [\n");
            for (ArrayContent ar : arrayContent) {
                ar.toGenerate();
            }
            Code_Generation.CustomFile.addJSVariable("],\n");
        } else if (!arrayItems.isEmpty()) {
            Code_Generation.CustomFile.addJSVariable(arrayName + ": {");
            for (ArrayItem ar : arrayItems) {
                ar.toGenerate();
            }
            Code_Generation.CustomFile.addJSVariable("},\n");
        }
    }
}
