package airportbenefits.exceptions;

public class OutletNotFoundException extends RuntimeException {
    public OutletNotFoundException(String message) {
        super(message);
    }
}