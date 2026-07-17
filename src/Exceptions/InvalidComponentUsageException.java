package Exceptions;

public class InvalidComponentUsageException extends RuntimeException {
    public InvalidComponentUsageException(String propertyName, int lineNumber) {
        super(String.format(
                "%s is not a known element at line %d:\n" +
                        "1. If %s is an Angular component, then verify that it is included in the '@Component.imports' of this component.\n" +
                        "2. If %s is a Web Component then add 'CUSTOM_ELEMENTS_SCHEMA' to the '@Component.schemas' of this component to suppress this message.",
                propertyName,
                lineNumber,
                propertyName,
                propertyName
        ));

    }
}
