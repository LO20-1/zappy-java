package id.zappy.server.lite.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * The type Controller advisor.
 */
@RestControllerAdvice
public class ControllerAdvisor {

    /**
     * Handle access denied exception response entity.
     *
     * @param ex      the ex
     * @param request the request
     * @return the response entity
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorMessage> handleAccessDeniedException(AccessDeniedException ex,
            WebRequest request) {
        ErrorMessage errorMessage = ErrorMessage.builder().timestamp(new Date())
                .code(HttpStatus.FORBIDDEN.value()).error(ApplicationErrorCode.FORBIDDEN)
                .path(((ServletWebRequest) request).getRequest().getRequestURI()).build();
        return ResponseEntity.status(HttpStatus.FORBIDDEN.value()).body(errorMessage);
    }

    /**
     * Handle integration request exception response entity.
     *
     * @param ex      the ex
     * @param request the request
     * @return the response entity
     */
    @ExceptionHandler(HttpClientRequestException.class)
    public ResponseEntity<ErrorMessage> handleIntegrationRequestException(
            HttpClientRequestException ex, WebRequest request) {
        ErrorMessage errorMessage = ErrorMessage.builder().timestamp(new Date())
                .code(HttpStatus.BAD_REQUEST.value())
                .error(ApplicationErrorCode.INTEGRATION_REQUEST_ERROR)
                .path(((ServletWebRequest) request).getRequest().getRequestURI())
                .message(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.FORBIDDEN.value()).body(errorMessage);
    }

    /**
     * Handle integration response exception response entity.
     *
     * @param ex      the ex
     * @param request the request
     * @return the response entity
     */
    @ExceptionHandler(HttpClientResponseException.class)
    public ResponseEntity<ErrorMessage> handleIntegrationResponseException(
            HttpClientResponseException ex, WebRequest request) {
        ErrorMessage errorMessage = ErrorMessage.builder().timestamp(new Date())
                .code(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error(ApplicationErrorCode.INTEGRATION_RESPONSE_ERROR)
                .path(((ServletWebRequest) request).getRequest().getRequestURI())
                .message(ex.getMessage())
                .build();
        return ResponseEntity.status(HttpStatus.FORBIDDEN.value()).body(errorMessage);
    }

    /**
     * Handle service exception response entity.
     *
     * @param ex      the ex
     * @param request the request
     * @return the response entity
     */
    @ExceptionHandler(ServiceException.class)
    public ResponseEntity<BaseErrorResponse> handleServiceException(ServiceException ex,
            WebRequest request) {
        ErrorMessage errorMessage = ErrorMessage.builder().timestamp(new Date())
                .code(ex.getHttpStatusValue()).error(ex.getErrorCode()).message(ex.getMessage())
                .path(((ServletWebRequest) request).getRequest().getRequestURI())
                .details(ex.getDetails()).build();
        BaseErrorResponse response =
                BaseErrorResponse.builder().success(false).error(errorMessage).build();
        return ResponseEntity.status(HttpStatus.valueOf(ex.getHttpStatusValue())).body(response);
    }

    /**
     * Handle argument not valid exception response entity.
     *
     * @param ex      the ex
     * @param request the request
     * @return the response entity
     */
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseErrorResponse> handleArgumentNotValidException(
            MethodArgumentNotValidException ex, WebRequest request) {
        final List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
        final List<String> customFieldErrors = new ArrayList<>();
        for (FieldError fieldError : fieldErrors) {
            final String field = fieldError.getField();
            final String message = fieldError.getDefaultMessage();
            customFieldErrors.add(field + " " + message);
        }
        ErrorMessage errorMessage = ErrorMessage.builder().timestamp(new Date())
                .error(ApplicationErrorCode.BAD_REQUEST).message(customFieldErrors)
                .path(((ServletWebRequest) request).getRequest().getRequestURI()).build();
        BaseErrorResponse response =
                BaseErrorResponse.builder().success(false).error(errorMessage).build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(response);
    }
}
