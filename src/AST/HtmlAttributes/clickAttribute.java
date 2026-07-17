package AST.HtmlAttributes;

import Code_Generation.CustomFile;

public class clickAttribute extends Attributes {
    String value;

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "click: " + "value: " + value;
    }

    @Override
    public void toGenerate() {
        if (value.equals("addProduct()")) {
            CustomFile.addJSListener("btnSave.addEventListener('click', () => {\n" +
                    "  const p = state.newProduct;\n" +
                    "  if (p.name && p.image && p.desc) {\n" +
                    "    state.products.push({ name: p.name, image: p.image, desc: p.desc });\n" +
                    "\n" +

                    "    state.newProduct = { name: '', image: '', desc: '' };\n" +
                    "    state.showDialog = false;\n" +
                    "\n" +
                    "    renderList();\n" +
                    "    renderDialog();\n" +
                    "  }\n" +
                    "});\n" +
                    "btnCancel.addEventListener('click', () => {\n" +
                    "  state.showDialog = false;\n" +
                    "  renderDialog();\n" +
                    "});");
        }
    }
}
