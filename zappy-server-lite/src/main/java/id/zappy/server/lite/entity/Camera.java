package id.zappy.server.lite.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * The Camera entity.
 */
@Getter
@Setter
@Entity
@Table(name = "camera")
public class Camera extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Column(name = "name", nullable = false)
    private String name;

    @NotNull
    @Column(name = "max_fps", nullable = false)
    private Integer maxFps;

    @NotNull
    @Column(name = "object_detection_threshold", nullable = false)
    private Float objectDetectionThreshold;

    @NotNull
    @Column(name = "license_plate_threshold", nullable = false)
    private Float licensePlateThreshold;

    @NotNull
    @Column(name = "ocr_threshold", nullable = false)
    private Float ocrThreshold;

    @Size(max = 100)
    @NotNull
    @Column(name = "source", nullable = false)
    private String source;

    @Size(max = 100)
    @Column(name = "output", nullable = false)
    private String output;

    @Size(max = 100)
    @Column(name = "topic", nullable = false)
    private String topic;

}