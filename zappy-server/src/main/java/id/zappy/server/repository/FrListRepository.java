package id.zappy.server.repository;

import id.zappy.server.entity.FrList;
import id.zappy.server.model.request.FrListSearchRequest;
import id.zappy.server.projection.FrListProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repository for {@link FrList}.
 */
public interface FrListRepository extends JpaRepository<FrList, Integer> {

    @Query("""
            select f.id as id, f.name as name, f.color as color,
              f.frTargetFaces as frTargetFaces, f.createdOn as createdOn
            from FrList f
            where (:#{#request?.name} is null or upper(f.name)
              like upper(concat('%', :#{#request?.name}, '%')))
            and (:#{#request?.color} is null or upper(f.color)
              like upper(concat('%', :#{#request?.color}, '%')))
            and (:#{#request?.globalSearch} is null
              or (upper(f.color) like upper(concat('%', :#{#request?.globalSearch}, '%'))
              or upper(f.name) like upper(concat('%', :#{#request?.globalSearch}, '%'))))
            and f.deleted = false
        """)
    Page<FrListProjection> search(FrListSearchRequest request, Pageable pageable);

}