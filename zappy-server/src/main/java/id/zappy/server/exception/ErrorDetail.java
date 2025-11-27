package id.zappy.server.exception;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Getter
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, visible = true)
@SuperBuilder
public abstract class ErrorDetail implements Serializable {

    private String reason;
    private String description;

    protected ErrorDetail(String reason, String description) {
        this.reason = reason;
        this.description = description;
    }

}
