package ua.edu.sumdu.j2se.clothes;

/**
 * A field got an incorrect value.
 */
public class InvalidFieldValueException extends IllegalArgumentException {
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception.
     *
     * @param message description for the user
     */
    public InvalidFieldValueException(String message) {
        super(message);
    }
}
