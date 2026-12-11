package exception;

public class StockReservationConflictException extends RuntimeException {
    public StockReservationConflictException(String message) {
        super(message);
    }
}