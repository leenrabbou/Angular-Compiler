package SymbolTable;

import java.util.Stack;

public class HtmlTagsST {
    private Stack<String> tagStack = new Stack<>();

    public void openTag(String tagName) {
        tagStack.push(tagName.trim());
    }

    public String closeTag() {
        return tagStack.pop();
    }
}
