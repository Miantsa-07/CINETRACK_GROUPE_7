package cinetrack.exception;

public class CineTrackException extends Exception {

    public CineTrackException(String message) {
        super(message);
    }

    public CineTrackException(String message, Throwable cause) {
        super(message, cause);
    }
}