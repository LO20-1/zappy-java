package id.zappy.server.service;

import id.zappy.server.model.dto.CameraDto;
import id.zappy.server.model.request.CreateCameraRequest;
import id.zappy.server.model.request.DeleteRequest;
import id.zappy.server.model.request.UpdateCameraRequest;
import id.zappy.server.model.response.BaseListResponse;
import id.zappy.server.model.response.BaseValueResponse;

/**
 * Camera interface.
 */
public interface CameraService {

    BaseValueResponse<CameraDto> findCameraById(Integer id);

    BaseListResponse<CameraDto> findAllCameras();

    BaseValueResponse<CameraDto> addNewCamera(CreateCameraRequest request);

    BaseValueResponse<Integer> deleteCamera(Integer id);

    BaseListResponse<Integer> deleteBatchCamera(DeleteRequest request);

    BaseValueResponse<CameraDto> updateCamera(UpdateCameraRequest request, Integer id);
}