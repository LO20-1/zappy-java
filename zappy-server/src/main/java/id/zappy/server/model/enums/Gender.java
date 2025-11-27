package id.zappy.server.model.enums;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Enum Gender for face recognition.
 */
public enum Gender {

    MALE("male"),
    FEMALE("female");

    private final String value;

    Gender(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
