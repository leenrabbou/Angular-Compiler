package AST.HtmlAttributes;

import Code_Generation.CustomFile;

public class ForLoopAttribute extends Attributes {
    ForEachExp forEach;
    String action;

    public void setForEach(ForEachExp forEach) {
        this.forEach = forEach;
    }

    public void setAction(String action) {
        this.action = action;
    }

    @Override
    public String toString() {
        return "forEach: " + forEach + ",\t" + "action: " + action;
    }

    @Override
    public void toGenerate() {
        CustomFile.addJSFunction("function renderList() {\n" +
                "  sideBar.innerHTML = '';\n" +
                "  state.products.forEach((item, index) => {\n" +
                "    const li = document.createElement('li');\n" +
                "    li.dataset.idx = String(index);\n" +
                "    li.textContent = item.name || '';\n" +
                "    sideBar.appendChild(li);\n" +
                "  });\n" +
                "}\n");

        if (action.contains("select.emit(item)")) {
            CustomFile.addJSListener("btn.addEventListener('click', () => {\n" +
                    "  state.showDialog = true;\n" +
                    "  renderDialog();\n" +
                    "});\n" +
                    "\n" +
                    "sideBar.addEventListener('click', (e) => {\n" +
                    "  const li = e.target.closest('li[data-idx]');\n" +
                    "  if (!li) return;\n" +
                    "  const idx = Number(li.dataset.idx);\n" +
                    "  state.selected = state.products[idx];\n" +
                    "  renderProductCard();\n" +
                    "});\n");
        }
    }
}
