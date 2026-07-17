package AST.HtmlAttributes;

import Code_Generation.CustomFile;

public class placeholderAttribute extends Attributes {
    String hint;
    String value;
    private static boolean isGenerated = false;

    public void setHint(String identifier) {
        this.hint = identifier;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "placeholder: " + hint + "\t" + "value: " + value;
    }

    @Override
    public void toGenerate() {
        Code_Generation.CustomFile.writeHTML("placeholder" + "=\"" + hint + "\"" + " ");
        if (!isGenerated) {
            CustomFile.addJSListener("inputName.addEventListener('input',  (e) => (state.newProduct.name  = e.target.value));\n" +
                    "inputImage.addEventListener('input', (e) => (state.newProduct.image = e.target.value));\n" +
                    "inputDescription.addEventListener('input',  (e) => (state.newProduct.desc  = e.target.value));\n\n");
            isGenerated = true;
        }


    }
}
