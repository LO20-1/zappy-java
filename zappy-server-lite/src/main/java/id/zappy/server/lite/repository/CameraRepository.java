package id.zappy.server.lite.repository;

import id.zappy.server.lite.entity.Camera;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * The interface Camera repository.
 */
public interface CameraRepository extends JpaRepository<Camera, Integer> {

}