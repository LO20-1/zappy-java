package id.zappy.server.lite.service;

import id.zappy.server.lite.entity.Snapshot;
import id.zappy.server.lite.messaging.LicensePlateRecognitionMessage;
import id.zappy.server.lite.model.request.SnapshotChartRequest;
import id.zappy.server.lite.model.request.SnapshotRequest;
import id.zappy.server.lite.model.request.SnapshotSearchRequest;
import id.zappy.server.lite.model.response.BasePageResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.SnapshotChartResponse;
import id.zappy.server.lite.model.response.SnapshotResponse;
import org.springframework.data.domain.Pageable;

/**
 * The interface Snapshot service.
 */
public interface SnapshotService {

    /**
     * Find by id base value response.
     *
     * @param id the id
     * @return the base value response
     */
    BaseValueResponse<SnapshotResponse> findById(Integer id);

    /**
     * Search base page response.
     *
     * @param request  the request
     * @param pageable the pageable
     * @return the base page response
     */
    BasePageResponse<SnapshotResponse> search(SnapshotSearchRequest request, Pageable pageable);

    /**
     * Update base value response.
     *
     * @param id      the id
     * @param request the request
     * @return the base value response
     */
    BaseValueResponse<SnapshotResponse> update(Integer id, SnapshotRequest request);

    /**
     * Generate chart base value response.
     *
     * @param request the request
     * @return the base value response
     */
    BaseValueResponse<SnapshotChartResponse> generateChart(SnapshotChartRequest request);

    /**
     * Save base value response.
     *
     * @param message the message
     * @param topic   the topic
     * @return the base value response
     */
    BaseValueResponse<SnapshotResponse> save(LicensePlateRecognitionMessage message, String topic);

    /**
     * Upload metadata base response.
     *
     * @param snapshot the snapshot
     * @return the base response
     */
    BaseResponse uploadMetadata(Snapshot snapshot);

    /**
     * To response snapshot response.
     *
     * @param snapshot the snapshot
     * @return the snapshot response
     */
    SnapshotResponse toResponse(Snapshot snapshot);

}
