package id.zappy.server.lite.repository;

import id.zappy.server.lite.entity.Report;
import id.zappy.server.lite.model.request.ReportSearchRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * The interface Report repository.
 */
public interface ReportRepository extends JpaRepository<Report, Integer> {

    /**
     * Search page.
     *
     * @param request  the request
     * @param pageable the pageable
     * @return the page
     */
    @Query("""
            select r from Report r
            where (:#{#request.licensePlateValue} is null or
                upper(r.licensePlateValue) like
                upper(concat('%',:#{#request.licensePlateValue},'%')))
             and (:#{#request.cameraName} is null or
                upper(r.cameraName) like
                upper(concat('%',:#{#request.cameraName},'%')))
            and (:#{#request.description} is null or
                upper(r.description) like
                upper(concat('%',:#{#request.description},'%')))
            and (:#{#request.officer} is null or
                upper(r.officer) like
                upper(concat('%',:#{#request.officer},'%')))
            and (:#{#request.globalSearch} is null or (
                upper(r.licensePlateValue) like upper(concat('%',:#{#request.globalSearch},'%')) or
                upper(r.cameraName) like upper(concat('%',:#{#request.globalSearch},'%')) or
                upper(r.description) like upper(concat('%',:#{#request.globalSearch},'%')) or
                upper(r.officer) like upper(concat('%',:#{#request.globalSearch},'%'))
            ))
            """)
    Page<Report> search(ReportSearchRequest request, Pageable pageable);

}