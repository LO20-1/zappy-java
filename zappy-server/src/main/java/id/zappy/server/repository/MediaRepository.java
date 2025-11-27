package id.zappy.server.repository;

import id.zappy.server.entity.Media;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Media Repository Class.
 */
@Repository
public interface MediaRepository extends JpaRepository<Media, Integer> {

    @Transactional
    @Modifying
    @Query("update Media m set m.deleted = true where m in :medias")
    void softDelete(@Param("medias") Set<Media> medias);



}
