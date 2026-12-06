package cinetrack.exception;

public class AuthException extends CineTrackException {

    public AuthException(String message) {
        super(message);
    }

    public AuthException(String message, Throwable cause) {
        super(message, cause);
    }
}