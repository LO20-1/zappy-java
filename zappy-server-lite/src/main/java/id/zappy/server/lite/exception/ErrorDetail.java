package id.zappy.server.lite.exception;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

/**
 * The type Error detail.
 */
@Getter
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, visible = true)
@SuperBuilder
public abstract class ErrorDetail implements Serializable {

    private String reason;
    private String description;

    /**
     * Instantiates a new Error detail.
     *
     * @param reason      the reason
     * @param description the description
     */
    protected ErrorDetail(String reason, String description) {
        this.reason = reason;
        this.description = description;
    }

}
