package id.zappy.server.lite.entity;

import id.zappy.server.lite.model.enums.ConfirmationStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * The Snapshot entity.
 */
@Getter
@Setter
@Entity
@Table(name = "snapshot")
public class Snapshot extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Column(name = "license_plate_value", nullable = false, length = 50)
    private String licensePlateValue;

    @NotNull
    @Column(name = "license_plate_conf", nullable = false)
    private Double licensePlateConf;

    @NotNull
    @Column(name = "captured_on", nullable = false)
    private LocalDateTime capturedOn;

    @Size(max = 100)
    @NotNull
    @Column(name = "source", nullable = false, length = 100)
    private String source;

    @Size(max = 255)
    @NotNull
    @Column(name = "full_frame_image_url", nullable = false)
    private String fullFrameImageUrl;

    @Size(max = 255)
    @Column(name = "vehicle_image_url", nullable = false)
    private String vehicleImageUrl;

    @Size(max = 255)
    @NotNull
    @Column(name = "license_plate_image_url", nullable = false)
    private String licensePlateImageUrl;

    @NotNull
    @Column(name = "inference", nullable = false)
    @JdbcTypeCode(SqlTypes.JSON)
    private Map<String, Object> inference;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "confirmation_status", nullable = false)
    private ConfirmationStatus confirmationStatus;

    @NotNull
    @OnDelete(action = OnDeleteAction.CASCADE)
    @Column(name = "camera_id", nullable = false)
    private Integer camera;

    @OneToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumn(name = "report_id")
    private Report report;

}