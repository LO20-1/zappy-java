package id.zappy.server.model.enums;

import lombok.Getter;


/**
 * The enum Object folder.
 */
@Getter
public enum ObjectFolder {


    ASSETS("assets"),
    FR("face-recognition"),
    OC("object-count"),
    LPR("license-plate-recognition");

    private final String value;

    ObjectFolder(String value) {
        this.value = value;
    }
}
