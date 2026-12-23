package ua.edu.sumdu.j2se.clothes;

/**
 * The same object is already in the store.
 */
public class DuplicateObjectException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception.
     *
     * @param message description for the user
     */
    public DuplicateObjectException(String message) {
        super(message);
    }
}
