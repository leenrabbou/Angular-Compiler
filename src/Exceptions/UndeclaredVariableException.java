package Exceptions;

import java.util.List;

public class UndeclaredVariableException extends Exception {
    public UndeclaredVariableException(String variableName, List<Integer> lineNumbers) {
        super("Semantic Error: Undeclared variable '" + variableName + "' used at lines: " + lineNumbers);
    }
}
