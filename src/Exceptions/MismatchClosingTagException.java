package Exceptions;

public class MismatchClosingTagException extends Exception {
    public MismatchClosingTagException(String lastOpened, String closedTag, int lineNumber) {
        super(
                "Semantic Error: Mismatch closing tag: expected </" + lastOpened + ">, but found </" + closedTag +"> at line "+ lineNumber +"."
        );
    }
}
