package exception;

public class DeliveryRouteNotFoundException extends RuntimeException {
    public DeliveryRouteNotFoundException(String message) {
        super(message);
    }
}