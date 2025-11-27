package id.zappy.server.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.LinkedHashSet;
import java.util.Set;
import lombok.Getter;
import lombok.Setter;

/**
 * Face Recognition List entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "fr_list")
public class FrList extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Size(max = 7)
    @NotNull
    @Column(name = "color", nullable = false, length = 7)
    private String color;

    @OneToMany(mappedBy = "frList", orphanRemoval = true)
    private Set<FrTargetFace> frTargetFaces = new LinkedHashSet<>();

}