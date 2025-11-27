package id.zappy.server.lite.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.List;

/**
 * The type Service exception.
 */
@Getter
public class ServiceException extends RuntimeException {

    private final ApplicationErrorCode errorCode;

    private final List<ErrorDetail> details;

    /**
     * Instantiates a new Service exception.
     *
     * @param errorCode the error code
     */
    public ServiceException(ApplicationErrorCode errorCode) {
        super(errorCode.getReasonPhrase());
        this.errorCode = errorCode;
        this.details = List.of();
    }

    /**
     * Instantiates a new Service exception.
     *
     * @param errorCode the error code
     * @param details   the details
     */
    public ServiceException(ApplicationErrorCode errorCode, List<ErrorDetail> details) {
        super(errorCode.getReasonPhrase());
        this.errorCode = errorCode;
        this.details = details;
    }

    /**
     * Instantiates a new Service exception.
     *
     * @param message   the message
     * @param errorCode the error code
     */
    public ServiceException(String message, ApplicationErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;
        this.details = List.of();
    }

    /**
     * Instantiates a new Service exception.
     *
     * @param message   the message
     * @param errorCode the error code
     * @param details   the details
     */
    public ServiceException(String message, ApplicationErrorCode errorCode, List<ErrorDetail> details) {
        super(message);
        this.errorCode = errorCode;
        this.details = details;
    }

    /**
     * Gets http status.
     *
     * @return the http status
     */
    protected HttpStatus getHttpStatus() {
        return this.errorCode.getHttpStatus();
    }

    /**
     * Gets http status value.
     *
     * @return the http status value
     */
    protected int getHttpStatusValue() {
        return this.errorCode.getHttpStatus().value();
    }
    
}
