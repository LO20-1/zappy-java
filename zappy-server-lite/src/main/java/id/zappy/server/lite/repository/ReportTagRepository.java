package id.zappy.server.lite.repository;

import id.zappy.server.lite.entity.Report;
import id.zappy.server.lite.entity.ReportTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

/**
 * The interface Report tag repository.
 */
public interface ReportTagRepository extends JpaRepository<ReportTag, Integer> {

    /**
     * Delete by report.
     *
     * @param report the report
     */
    @Transactional
    @Modifying
    @Query("delete from ReportTag r where r.report = :report")
    void deleteByReport(Report report);


}