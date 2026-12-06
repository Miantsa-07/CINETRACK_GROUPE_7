package cinetrack.exception;

public class ValidationException extends CineTrackException {

    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}