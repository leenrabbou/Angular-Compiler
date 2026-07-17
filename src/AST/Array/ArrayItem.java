package AST.Array;

public class ArrayItem {
    String key;
    String value;

    public void setKey(String key) {
        this.key = key;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "key: " + key + "\t-\t" + "value: " + value + "\n";
    }

    public void toGenerate() {
        Code_Generation.CustomFile.addJSVariable(key + ": '" + value + "', ");
    }
}
