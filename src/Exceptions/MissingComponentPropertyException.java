package Exceptions;

public class MissingComponentPropertyException extends Exception {
    public MissingComponentPropertyException(String propertyName, int lineNumber) {
        super("Semantic Error: Missing required property '" + propertyName + "' from component at line " + lineNumber);
    }
}

