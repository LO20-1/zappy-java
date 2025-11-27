package id.zappy.server.lite.messaging;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * The type License plate recognition message.
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class LicensePlateRecognitionMessage {

    @JsonProperty("snapshot_id")
    private Integer snapshotId;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    @JsonProperty("datetime")
    private LocalDateTime datetime;
    @JsonProperty("source")
    private String source;
    @JsonProperty("license_plate_value")
    private String licensePlateValue;
    @JsonProperty("license_plate_parity")
    private String licensePlateParity;
    @JsonProperty("license_plate_conf")
    private double licensePlateConf;
    @JsonProperty("license_plate_bbox")
    private List<Integer> licensePlateBBox;
    @JsonProperty("vehicle_tracker_id")
    private int vehicleTrackerId;
    @JsonProperty("vehicle_type")
    private String vehicleType;
    @JsonProperty("vehicle_conf")
    private double vehicleConf;
    @JsonProperty("vehicle_bbox")
    private List<Double> vehicleBBox;
    @JsonProperty("vehicle_color")
    private String vehicleColor;
    @JsonProperty("rois")
    private List<String> rois;
    @JsonProperty("license_plate_inside_vehicle_bbox")
    private List<Double> licensePlateInsideVehicleBBox;
    @JsonProperty("full_frame_url")
    private String fullFrameUrl;
    @JsonProperty("vehicle_image_url")
    private String vehicleImageUrl;
    @JsonProperty("license_plate_image_url")
    private String licensePlateImageUrl;

}
