package id.zappy.server.lite.repository;

import id.zappy.server.lite.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * The interface Tag repository.
 */
public interface TagRepository extends JpaRepository<Tag, Integer> {
}