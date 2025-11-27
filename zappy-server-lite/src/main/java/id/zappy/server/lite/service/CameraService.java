package id.zappy.server.lite.service;

import id.zappy.server.lite.model.request.CameraRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.CameraResponse;

/**
 * The interface Camera service.
 */
public interface CameraService {

    /**
     * Find all base list response.
     *
     * @return the base list response
     */
    BaseListResponse<CameraResponse> findAll();

    /**
     * Find by id base value response.
     *
     * @param id the id
     * @return the base value response
     */
    BaseValueResponse<CameraResponse> findById(Integer id);

    /**
     * Update base value response.
     *
     * @param id      the id
     * @param request the request
     * @return the base value response
     */
    BaseValueResponse<CameraResponse> update(Integer id, CameraRequest request);

    /**
     * Save base value response.
     *
     * @param camera the camera
     * @return the base value response
     */
    BaseValueResponse<CameraResponse> save(CameraRequest camera);

    /**
     * Delete by id base response.
     *
     * @param id the id
     * @return the base response
     */
    BaseResponse deleteById(Integer id);

    /**
     * Start ai process base response.
     *
     * @param id the id
     * @return the base response
     */
    BaseResponse startAIProcess(Integer id);

    /**
     * Stop ai process base response.
     *
     * @param id the id
     * @return the base response
     */
    BaseResponse stopAIProcess(Integer id);

}
