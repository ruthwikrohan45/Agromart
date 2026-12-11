package exception;

public class InsufficientProduceException extends RuntimeException {
    public InsufficientProduceException(String message) {
        super(message);
    }
}