package id.zappy.server.lite.repository;

import id.zappy.server.lite.entity.Snapshot;
import id.zappy.server.lite.model.projection.SnapshotBarChartProjection;
import id.zappy.server.lite.model.projection.SnapshotSearchProjection;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;


/**
 * The interface Snapshot repository.
 */
public interface SnapshotRepository extends JpaRepository<Snapshot, Integer> {

    /**
     * Search snapshots page.
     *
     * @param from              the from
     * @param to                the to
     * @param licensePlateValue the license plate value
     * @param pageable          the pageable
     * @return the page
     */
    @Query("""
            select s.id as id, s.licensePlateValue as licensePlateValue,
            (case when r.id is not null then true else false end) as reported,
            s.capturedOn as capturedOn, s.licensePlateImageUrl as licensePlateImageUrl,
            s.fullFrameImageUrl as fullFrameImageUrl, s.vehicleImageUrl as vehicleImageUrl,
            s.licensePlateConf as licensePlateConf, c.name as cameraName from Snapshot s
            left join Camera c on s.camera = c.id
            left join Report r on s.report.id = r.id
            where (:from is null or s.capturedOn >= :from) and (:to is null or s.capturedOn <= :to)
            and (:licensePlateValue is null or
              upper(s.licensePlateValue) like
              upper(:licensePlateValue))
            """)
    Page<SnapshotSearchProjection> searchSnapshots(
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to,
            @Param("licensePlateValue") String licensePlateValue,
            Pageable pageable);


    /**
     * Find chart snapshot list.
     *
     * @param capturedOn        the captured on
     * @param licensePlateValue the license plate value
     * @return the list
     */
    @Query(value = """
            select
            concat(lpad(cast(hour (s.captured_on) AS CHAR) , 2, '0'), '.00') AS hour,
            coalesce(count(s.id), 0)                                         AS count
            from snapshot s where date(s.captured_on) = :capturedOn
            and s.license_plate_value = :licensePlateValue
            group by hour order by hour
            """, nativeQuery = true)
    List<SnapshotBarChartProjection> findChartSnapshot(LocalDate capturedOn, String licensePlateValue);

    /**
     * Delete by captured on less than.
     *
     * @param capturedOn the captured on
     */
    @Transactional
    @Modifying
    @Query("delete from Snapshot s where s.capturedOn < :capturedOn")
    void deleteByCapturedOnLessThan(LocalDateTime capturedOn);

    /**
     * Find by id and unreported optional.
     *
     * @param id the id
     * @return the optional
     */
    @Query("select s from Snapshot s where s.id = :id and s.report is null ")
    Optional<Snapshot> findByIdAndUnreported(Integer id);

}