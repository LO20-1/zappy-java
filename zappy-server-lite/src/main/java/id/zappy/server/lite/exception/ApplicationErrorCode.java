package id.zappy.server.lite.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * The enum Application error code.
 */
@Getter
public enum ApplicationErrorCode {

    /**
     * Database error.
     */
    DATABASE_ERROR(1, "Database error", HttpStatus.INTERNAL_SERVER_ERROR),

    /**
     * Item not found error.
     */
    ITEM_NOT_FOUND(2, "Item not found", HttpStatus.NOT_FOUND),

    /**
     * Bad request error.
     */
    BAD_REQUEST(3, "Bad request", HttpStatus.BAD_REQUEST),


    /**
     * Access Denied Error.
     */
    FORBIDDEN(4, "Access Denied", HttpStatus.FORBIDDEN),

    /**
     * Internal server error.
     */
    INTERNAL_SERVER_ERROR(5, "Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR),


    /**
     * Object Storage error.
     */
    OBJECT_STORAGE_ERROR(6, "Something went wrong with the object storage.", HttpStatus.INTERNAL_SERVER_ERROR),

    /**
     * License Plate Stream Already Exist Error.
     */
    LICENSE_PLATE_STREAM_ALREADY_EXISTS(7, "The license plate stream already exists in the system", HttpStatus.CONFLICT),

    /**
     * License Plate Stream Didn't Found Error.
     */
    LICENSE_PLATE_STREAM_NOT_FOUND(8, "The requested license plate stream was not found in the system", HttpStatus.NOT_FOUND),

    /**
     * License Plate Stream Exceeded Error.
     */
    LICENSE_PLATE_STREAM_EXCEED_LIMIT(9, "The number of allowed license plate streams has been exceeded; please remove an existing stream before adding a new one", HttpStatus.CONFLICT),

    /**
     * Integration Request Error.
     */
    INTEGRATION_REQUEST_ERROR(10, "Integration request error", HttpStatus.INTERNAL_SERVER_ERROR),

    /**
     * Integration Response Error.
     */
    INTEGRATION_RESPONSE_ERROR(11, "Integration response error", HttpStatus.INTERNAL_SERVER_ERROR),

    /**
     * Camera limit exceeded error.
     */
    CAMERA_LIMIT_EXCEEDED(12, "The number of allowed cameras has been exceeded", HttpStatus.CONFLICT);

    private final int errorCode;

    private final String reasonPhrase;

    private final HttpStatus httpStatus;

    ApplicationErrorCode(int errorCode, String reasonPhrase, HttpStatus httpStatus) {
        this.errorCode = errorCode;
        this.reasonPhrase = reasonPhrase;
        this.httpStatus = httpStatus;
    }

}
