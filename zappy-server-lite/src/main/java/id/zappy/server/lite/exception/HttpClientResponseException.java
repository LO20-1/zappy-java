package id.zappy.server.lite.exception;

/**
 * The type Http client response exception.
 */
public class HttpClientResponseException extends HttpClientException{
    /**
     * Instantiates a new Http client response exception.
     *
     * @param message the message
     */
    public HttpClientResponseException(String message) {
        super(message);
    }

    /**
     * Instantiates a new Http client response exception.
     *
     * @param cause the cause
     */
    public HttpClientResponseException(Throwable cause) {
        super(cause);
    }

    /**
     * Instantiates a new Http client response exception.
     *
     * @param message the message
     * @param cause   the cause
     */
    public HttpClientResponseException(String message, Throwable cause) {
        super(message, cause);
    }
}
