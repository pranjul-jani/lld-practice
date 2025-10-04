package airportbenefits.exceptions;

public class InvalidBoardingPassException extends RuntimeException {

    public InvalidBoardingPassException(String message) {
        super(message);
    }
}