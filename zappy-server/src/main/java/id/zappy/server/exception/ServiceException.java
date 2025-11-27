package id.zappy.server.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.util.List;

@Getter
public class ServiceException extends RuntimeException {

    private final ApplicationErrorCode errorCode;

    private final List<ErrorDetail> details;

    public ServiceException(ApplicationErrorCode errorCode) {
        super(errorCode.getReasonPhrase());
        this.errorCode = errorCode;
        this.details = List.of();
    }

    public ServiceException(ApplicationErrorCode errorCode, List<ErrorDetail> details) {
        super(errorCode.getReasonPhrase());
        this.errorCode = errorCode;
        this.details = details;
    }

    public ServiceException(String message, ApplicationErrorCode errorCode) {
        super(message);
        this.errorCode = errorCode;
        this.details = List.of();
    }

    public ServiceException(String message, ApplicationErrorCode errorCode,
            List<ErrorDetail> details) {
        super(message);
        this.errorCode = errorCode;
        this.details = details;
    }

    protected HttpStatus getHttpStatus() {
        return this.errorCode.getHttpStatus();
    }

    protected int getHttpStatusValue() {
        return this.errorCode.getHttpStatus().value();
    }

}
