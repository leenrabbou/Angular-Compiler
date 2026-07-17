package AST.HtmlAttributes;

import Code_Generation.CustomFile;

public class IfConditionAttribute extends Attributes {
    String condition;

    public void setCondition(String condition) {
        this.condition = condition;
    }

    @Override
    public String toString() {
        return "if condition: " + condition;
    }

    @Override
    public void toGenerate() {

        CustomFile.addJSFunction("function renderProductCard() {\n" +
                "  if (!state.selected) {\n" +
                "    productCard.style.display = 'none';\n" +
                "    imgEl.removeAttribute('src');\n" +
                "    imgEl.setAttribute('alt', '');\n" +
                "    nameEl.textContent = '';\n" +
                "    descEl.textContent = '';\n" +
                "    return;\n" +
                "  }\n" +
                "\n" +
                "  productCard.style.display = '';\n" +
                "  imgEl.setAttribute('src', state.selected.image || '');\n" +
                "  imgEl.setAttribute('alt', state.selected.name || '');\n" +
                "  nameEl.textContent = state.selected.name || '';\n" +
                "  descEl.textContent = state.selected.desc || '';\n" +
                "}\n");


        CustomFile.addJSFunction("function renderDialog() {\n" +
                "  dialogBackdrop.style.display = state.showDialog ? '' : 'none';\n" +
                "  if (state.showDialog) {\n" +
                "  if (inputName)  inputName.value  = state.newProduct.name  || '';\n" +
                "  if (inputImage)   inputImage.value   = state.newProduct.image || '';\n" +
                "  if (inputDescription) inputDescription.value = state.newProduct.desc  || '';\n" +
                "  }\n" +
                "}\n");

    }
}
