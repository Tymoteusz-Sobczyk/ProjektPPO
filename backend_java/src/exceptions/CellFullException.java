package exceptions;

public class CellFullException extends RuntimeException {
    public CellFullException(String message) {
        super(message);
    }
}
