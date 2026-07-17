package Exceptions;

public class DuplicateComponentPropertyException extends Exception {
    public DuplicateComponentPropertyException(String propertyName, int lineNumber) {
        super(String.format(
                "Semantic Error: Duplicate property '%s' found at line %d.",
                propertyName,
                lineNumber
        ));
    }
}
