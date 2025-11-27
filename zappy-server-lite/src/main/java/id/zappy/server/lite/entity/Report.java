package id.zappy.server.lite.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * The Report entity.
 */
@Getter
@Setter
@Entity
@Table(name = "report")
public class Report extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Column(name = "camera_name", nullable = false, length = 50)
    private String cameraName;

    @Size(max = 50)
    @NotNull
    @Column(name = "license_plate_value", nullable = false, length = 50)
    private String licensePlateValue;

    @Size(max = 255)
    @NotNull
    @Column(name = "full_frame_image_url", nullable = false)
    private String fullFrameImageUrl;

    @Size(max = 255)
    @Column(name = "vehicle_image_url")
    private String vehicleImageUrl;

    @Size(max = 255)
    @NotNull
    @Column(name = "license_plate_image_url", nullable = false)
    private String licensePlateImageUrl;

    @NotNull
    @Column(name = "description", nullable = false)
    private String description;

    @Size(max = 100)
    @NotNull
    @Column(name = "officer", nullable = false, length = 100)
    private String officer;

    @OneToMany(mappedBy = "report")
    private List<ReportTag> reportTags = new ArrayList<>();

    @NotNull
    @Column(name = "captured_on", nullable = false)
    private LocalDateTime capturedOn;

}