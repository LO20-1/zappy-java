package id.zappy.server.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.LinkedHashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;

/**
 * Media entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "media")
public class Media extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 100)
    @NotNull
    @Column(name = "path", nullable = false, length = 100)
    private String path;

    @Size(max = 50)
    @NotNull
    @Column(name = "mime_type", nullable = false, length = 50)
    private String mimeType;

    @Size(max = 50)
    @NotNull
    @Column(name = "file_name", nullable = false, length = 50)
    private String fileName;

    @NotNull
    @Column(name = "file_size", nullable = false)
    private Integer fileSize;

    @ManyToMany(mappedBy = "medias")
    private Set<FrTargetFace> frTargetFaces = new LinkedHashSet<>();

}
