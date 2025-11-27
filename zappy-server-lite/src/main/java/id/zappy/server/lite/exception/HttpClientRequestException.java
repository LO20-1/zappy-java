package id.zappy.server.lite.exception;

/**
 * The type Http client request exception.
 */
public class HttpClientRequestException extends HttpClientException {
    /**
     * Instantiates a new Http client request exception.
     *
     * @param message the message
     */
    public HttpClientRequestException(String message) {
        super(message);
    }

    /**
     * Instantiates a new Http client request exception.
     *
     * @param cause the cause
     */
    public HttpClientRequestException(Throwable cause) {
        super(cause);
    }

    /**
     * Instantiates a new Http client request exception.
     *
     * @param message the message
     * @param cause   the cause
     */
    public HttpClientRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}
