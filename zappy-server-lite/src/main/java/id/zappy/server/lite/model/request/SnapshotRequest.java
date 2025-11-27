package id.zappy.server.lite.model.request;

import id.zappy.server.lite.model.enums.ConfirmationStatus;
import id.zappy.server.lite.validation.LicensePlate;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * The type Snapshot request.
 */
@Data
public class SnapshotRequest {

    @NotNull
    @LicensePlate
    private String licensePlateValue;
    @NotNull
    private ConfirmationStatus confirmationStatus;

}
