package exception;

public class ProduceExpiredException extends RuntimeException {
    public ProduceExpiredException(String message) {
        super(message);
    }
}