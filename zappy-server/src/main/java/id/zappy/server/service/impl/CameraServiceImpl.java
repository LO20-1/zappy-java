package id.zappy.server.service.impl;

import id.zappy.server.entity.Camera;
import id.zappy.server.mapper.CameraMapper;
import id.zappy.server.model.dto.CameraDto;
import id.zappy.server.model.request.CreateCameraRequest;
import id.zappy.server.model.request.DeleteRequest;
import id.zappy.server.model.request.UpdateCameraRequest;
import id.zappy.server.model.response.BaseListResponse;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.repository.CameraRepository;
import id.zappy.server.service.CameraService;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Camera implementation.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class CameraServiceImpl implements CameraService {

    private final CameraRepository cameraRepository;
    private final CameraMapper cameraMapper;

    @Override
    public BaseValueResponse<CameraDto> findCameraById(Integer id) {
        Optional<Camera> camera = cameraRepository.findById(id);

        CameraDto cameraDto = new CameraDto();

        if (camera.isPresent()) {
            cameraDto = cameraMapper.toDto(camera.get());
        }

        return BaseValueResponse.<CameraDto>builder().success(true)
                .value(cameraDto)
                .build();
    }

    @Override
    public BaseListResponse<CameraDto> findAllCameras() {
        List<Camera> cameraList = cameraRepository.findAll();
        List<CameraDto> result = new ArrayList<>();

        for (Camera c : cameraList) {
            CameraDto cameraDto = cameraMapper.toDto(c);

            result.add(cameraDto);
        }

        return BaseListResponse.<CameraDto>builder().success(true).list(result).build();
    }

    @Override
    public BaseValueResponse<CameraDto> addNewCamera(CreateCameraRequest request) {
        Camera camera = new Camera();
        camera = cameraMapper.requestToEntity(camera, request);

        Boolean enabled = request.getEnabled();
        if (enabled == null) {
            enabled = false;
        }
        camera.setEnabled(enabled);

        Camera newCamera = cameraRepository.save(camera);

        return BaseValueResponse.<CameraDto>builder().success(true)
                                            .value(cameraMapper.toDto(newCamera))
                                            .build();
    }

    @Override
    public BaseValueResponse<Integer> deleteCamera(Integer id) {
        cameraRepository.deleteById(id);

        return BaseValueResponse.<Integer>builder()
                .success(true)
                .value(id).build();
    }

    @Override
    public BaseListResponse<Integer> deleteBatchCamera(DeleteRequest request) {
        cameraRepository.deleteAllByIdInBatch(request.getList());

        return BaseListResponse.<Integer>builder().success(true).list(request.getList()).build();
    }

    @Override
    public BaseValueResponse<CameraDto> updateCamera(UpdateCameraRequest request, Integer id) {
        Optional<Camera> optionalCamera = cameraRepository.findById(id);

        if (optionalCamera.isPresent()) {
            Camera camera = optionalCamera.get();
            camera = cameraMapper.update(request, camera);
            cameraRepository.save(camera);
            return BaseValueResponse.<CameraDto>builder()
                    .success(true)
                    .value(cameraMapper.toDto(camera))
                    .build();
        }

        return BaseValueResponse.<CameraDto>builder()
                .success(false)
                .build();
    }

}