package id.zappy.server.lite.exception;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Builder.Default;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

/**
 * The type Error message.
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@JsonPropertyOrder({ "code", "message", "status", "timestamp", "path", "details" })
public class ErrorMessage {

    private int code;
    private Object message;
    private Date timestamp;
    private String path;

    @JsonIgnore
    private ApplicationErrorCode error;

    @Default
    private List<ErrorDetail> details = List.of();

    /**
     * Gets status.
     *
     * @return the status
     */
    public String getStatus() {
        return this.error.name();
    }

    /**
     * Gets message.
     *
     * @return the message
     */
    public String getMessage() {
        if (message != null)
            return message.toString();
        return this.error.getReasonPhrase();
    }

}