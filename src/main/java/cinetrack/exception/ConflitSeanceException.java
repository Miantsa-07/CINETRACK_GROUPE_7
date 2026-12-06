package cinetrack.exception;

public class ConflitSeanceException extends CineTrackException {

    public ConflitSeanceException(String message) {
        super(message);
    }

    public ConflitSeanceException(String message, Throwable cause) {
        super(message, cause);
    }
}