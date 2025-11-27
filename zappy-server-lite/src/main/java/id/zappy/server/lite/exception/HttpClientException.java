package id.zappy.server.lite.exception;


/**
 * The type Http client exception.
 */
public class HttpClientException extends RuntimeException {
    /**
     * Instantiates a new Http client exception.
     *
     * @param cause the cause
     */
    public HttpClientException(Throwable cause) {
        super(cause);
    }

    /**
     * Instantiates a new Http client exception.
     *
     * @param message the message
     */
    public HttpClientException(String message) {
        super(message);
    }

    /**
     * Instantiates a new Http client exception.
     *
     * @param message the message
     * @param cause   the cause
     */
    public HttpClientException(String message, Throwable cause) {
        super(message, cause);
    }
}
