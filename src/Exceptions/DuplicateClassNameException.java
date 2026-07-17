package Exceptions;

public class DuplicateClassNameException extends RuntimeException {
    public DuplicateClassNameException(String propertyName, int firstLineNumber, int currentLineNumber) {
        super(String.format(
                "Duplicate identifier '%s' found at line %d. First declared at line %d.",
                propertyName,
                currentLineNumber,
                firstLineNumber
        ));
    }
}

