package ua.edu.sumdu.j2se.clothes;

/**
 * The object is not in the store.
 */
public class ObjectNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception.
     *
     * @param message description for the user
     */
    public ObjectNotFoundException(String message) {
        super(message);
    }
}
