package id.zappy.server.repository;

import id.zappy.server.entity.Camera;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repository interface for accessing Camera entities.
 */
public interface CameraRepository extends JpaRepository<Camera, Integer> {
    /**
     * Find by camera by name and source.
     *
     * @param name   the name
     * @param source the source
     * @return the optional
     */
    @Query("select c from Camera c where c.name = :name and c.rtspUrl = :source")
    Optional<Camera> findByNameSource(String name, String source);

    /**
     * Find by camera by name.
     *
     * @param name the name
     * @return the optional
     */
    @Query("select c from Camera c where c.name = :name")
    Optional<Camera> findByName(String name);
}