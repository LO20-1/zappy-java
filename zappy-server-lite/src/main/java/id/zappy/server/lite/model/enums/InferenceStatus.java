package id.zappy.server.lite.model.enums;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * The enum Inference status.
 */
public enum InferenceStatus {


    /**
     * Stopped inference status.
     */
    STOPPED("stopped"),
    /**
     * Reconnecting inference status.
     */
    RECONNECTING("reconnecting"),
    /**
     * Running inference status.
     */
    RUNNING("running");

    private final String state;

    InferenceStatus(String state) {
        this.state = state;
    }

    /**
     * Gets state.
     *
     * @return the state
     */
    @JsonValue
    public String getState() {
        return state;
    }
}
