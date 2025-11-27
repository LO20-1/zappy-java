package id.zappy.server.entity;

import id.zappy.server.model.dto.CameraParamsDto;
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
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * RefreshToken entity class.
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
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Size(max = 100)
    @NotNull
    @Column(name = "camera_tags", nullable = false, length = 100)
    private String cameraTags;

    @Size(max = 100)
    @NotNull
    @Column(name = "rtsp_url", nullable = false, length = 100)
    private String rtspUrl;

    @Size(max = 100)
    @NotNull
    @Column(name = "ai_engines", nullable = false, length = 100)
    private String aiEngines;

    @NotNull
    @Column(name = "enabled", nullable = false)
    private Boolean enabled;

    @NotNull
    @Column(name = "oc_param", nullable = false)
    @JdbcTypeCode(SqlTypes.JSON)
    private CameraParamsDto ocParam;

    @NotNull
    @Column(name = "lpr_param", nullable = false)
    @JdbcTypeCode(SqlTypes.JSON)
    private CameraParamsDto lprParam;

    @NotNull
    @Column(name = "fr_param", nullable = false)
    @JdbcTypeCode(SqlTypes.JSON)
    private CameraParamsDto frParam;

}