package id.zappy.server.lite.service;

import id.zappy.server.lite.model.request.ReportRequest;
import id.zappy.server.lite.model.request.ReportSearchRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BasePageResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.ReportResponse;
import org.springframework.data.domain.Pageable;

/**
 * The interface Report service.
 */
public interface ReportService {

    /**
     * Find all base list response.
     *
     * @return the base list response
     */
    BaseListResponse<ReportResponse> findAll();

    /**
     * Find by id base value response.
     *
     * @param id the id
     * @return the base value response
     */
    BaseValueResponse<ReportResponse> findById(Integer id);

    /**
     * Save base value response.
     *
     * @param request the request
     * @return the base value response
     */
    BaseValueResponse<ReportResponse> save(ReportRequest request);

    /**
     * Delete by id base response.
     *
     * @param id the id
     * @return the base response
     */
    BaseResponse deleteById(Integer id);

    /**
     * Search base page response.
     *
     * @param request  the request
     * @param pageable the pageable
     * @return the base page response
     */
    BasePageResponse<ReportResponse> search(ReportSearchRequest request, Pageable pageable);
}
