package id.zappy.server.repository;

import id.zappy.server.entity.FrTargetFace;
import id.zappy.server.model.request.FrTargetFaceSearchRequest;
import id.zappy.server.projection.FrTargetFaceProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * The interface FR target face repository.
 */
public interface FrTargetFaceRepository extends JpaRepository<FrTargetFace, Integer> {


    @Query("""
        select f.id as id, f.name as name, f.birthdate as birthdate,
          f.gender as gender, f.description as description, f.createdOn as createdOn,
          list as frList, f.medias as medias
        from FrTargetFace f left join FrList list on f.frList.id = list.id
        where (:#{#request?.name} is null
             or upper(f.name) like upper(concat('%', :#{#request?.name}, '%')))
        and (:#{#request?.description} is null
             or upper(f.description) like upper(concat('%', :#{#request?.description}, '%')))
        and (:#{#request?.gender} is null
             or f.gender = :#{#request?.gender})
        and (:#{#request?.frListName} is null
             or upper(list.name) like upper(concat('%', :#{#request?.frListName}, '%')))
        and (:#{#request?.globalSearch} is null
             or (upper(f.name) like upper(concat('%', :#{#request?.globalSearch}, '%'))
             or upper(f.description) like upper(concat('%', :#{#request?.globalSearch}, '%'))
             or upper(list.name) like upper(concat('%', :#{#request?.globalSearch}, '%'))))
        """)
    Page<FrTargetFaceProjection> search(FrTargetFaceSearchRequest request, Pageable pageable);

}