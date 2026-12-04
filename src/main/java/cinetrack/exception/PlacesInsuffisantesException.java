package cinetrack.exception;

public class PlacesInsuffisantesException extends CineTrackException {

    public PlacesInsuffisantesException(String message) {
        super(message);
    }

    public PlacesInsuffisantesException(String message, Throwable cause) {
        super(message, cause);
    }
}