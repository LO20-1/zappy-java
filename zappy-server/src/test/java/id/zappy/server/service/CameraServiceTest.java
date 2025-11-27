package id.zappy.server.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import id.zappy.server.entity.Camera;
import id.zappy.server.mapper.CameraMapper;
import id.zappy.server.model.dto.CameraCoordinateLineDto;
import id.zappy.server.model.dto.CameraCoordinatePolygonDto;
import id.zappy.server.model.dto.CameraDto;
import id.zappy.server.model.dto.CameraParamsDto;
import id.zappy.server.model.request.CreateCameraRequest;
import id.zappy.server.model.request.DeleteRequest;
import id.zappy.server.model.request.UpdateCameraRequest;
import id.zappy.server.model.response.BaseListResponse;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.repository.CameraRepository;
import id.zappy.server.service.impl.CameraServiceImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;



@ExtendWith(MockitoExtension.class)
class CameraServiceTest {

    @Mock
    private CameraRepository cameraRepository;

    @Mock
    private CameraMapper cameraMapper;

    @InjectMocks
    private CameraServiceImpl cameraService;

    private Camera camera;
    private CameraDto cameraDto;

    @BeforeEach
    void setUp() {
        camera = new Camera();
        camera.setId(1);
        camera.setName("Entrance Hall");
        camera.setCameraTags("Chip,Chip");
        camera.setRtspUrl("https://mock");
        camera.setAiEngines("ORL,LP,FR");
        camera.setEnabled(true);

        cameraDto = new CameraDto();
        cameraDto.setId(1);
        cameraDto.setName("Entrance Hall");
        cameraDto.setCameraTags("Chip,Chip");
        cameraDto.setRtspUrl("https://mock");
        cameraDto.setAiEngines("ORL,LP,FR");
        cameraDto.setEnabled(true);
    }

    @Test
    void getCameraByGivenId() {
        when(cameraRepository.findById(1)).thenReturn(Optional.of(camera));
        when(cameraMapper.toDto(camera)).thenReturn(cameraDto);

        BaseValueResponse<CameraDto> response = cameraService.findCameraById(1);

        assertEquals(camera.getId(), response.getValue().getId());
        assertEquals(camera.getName(), response.getValue().getName());
        assertEquals(camera.getCameraTags(), response.getValue().getCameraTags());
        assertEquals(camera.getRtspUrl(), response.getValue().getRtspUrl());
        assertEquals(camera.getAiEngines(), response.getValue().getAiEngines());
        assertEquals(camera.getEnabled(), response.getValue().getEnabled());
    }

    @Test
    void findAllCameras() {
        List<Camera> cameras = new ArrayList<>();
        cameras.add(camera);

        when(cameraRepository.findAll()).thenReturn(cameras);
        when(cameraMapper.toDto(camera)).thenReturn(cameraDto);

        BaseListResponse<CameraDto> response = cameraService.findAllCameras();

        assertTrue(response.getSuccess());
        assertNotNull(response.getList());
        assertEquals(1, response.getList().size());
        assertEquals("Entrance Hall", response.getList().get(0).getName());
    }

    @Test
    void addNewCamera() {
        CreateCameraRequest request = new CreateCameraRequest();
        request.setName("Entrance Hall");
        request.setCameraTags("Chip,Chip");
        request.setRtspUrl("https://mock");
        request.setAiEngines("ORL,LP,FR");

        when(cameraMapper.requestToEntity(any(Camera.class), eq(request))).thenReturn(camera);
        when(cameraRepository.save(camera)).thenReturn(camera);
        when(cameraMapper.toDto(camera)).thenReturn(cameraDto);

        BaseValueResponse<CameraDto> response = cameraService.addNewCamera(request);

        assertTrue(response.getSuccess());
        assertNotNull(response.getValue());
        assertEquals("Entrance Hall", response.getValue().getName());
    }

    @Test
    void deleteCameraById() {
        doNothing().when(cameraRepository).deleteById(1);

        BaseValueResponse<Integer> response = cameraService.deleteCamera(1);

        assertTrue(response.getSuccess());
        assertEquals(1, response.getValue());
        verify(cameraRepository, times(1)).deleteById(1);
    }

    @Test
    void deleteBatchCamera() {
        DeleteRequest request = new DeleteRequest();
        request.setList(List.of(1));

        doNothing().when(cameraRepository).deleteAllByIdInBatch(anyList());

        BaseListResponse<Integer> response = cameraService.deleteBatchCamera(request);

        assertTrue(response.getSuccess());
        verify(cameraRepository, times(1)).deleteAllByIdInBatch(request.getList());
    }

    @Test
    void updateCamera() {
        UpdateCameraRequest request = new UpdateCameraRequest();
        request.setName("New Name");
        request.setCameraTags("New Tags");
        request.setRtspUrl("https://new-url");
        request.setAiEngines("New Engines");
        request.setEnabled(false);

        Camera existingCamera = new Camera();
        existingCamera.setId(1);
        existingCamera.setName("Old Name");
        existingCamera.setCameraTags("Old Tags");
        existingCamera.setRtspUrl("https://old-url");
        existingCamera.setAiEngines("Old Engines");
        existingCamera.setEnabled(true);

        when(cameraRepository.findById(1)).thenReturn(Optional.of(existingCamera));

        Camera updatedCamera = new Camera();
        existingCamera.setName(updatedCamera.getName());
        existingCamera.setCameraTags(updatedCamera.getCameraTags());
        existingCamera.setRtspUrl(updatedCamera.getRtspUrl());
        existingCamera.setAiEngines(updatedCamera.getAiEngines());
        existingCamera.setEnabled(updatedCamera.getEnabled());

        CameraDto updatedCameraDto = new CameraDto();
        updatedCameraDto.setId(1);
        updatedCameraDto.setName("New Name");
        updatedCameraDto.setCameraTags("New Tags");
        updatedCameraDto.setRtspUrl("https://new-url");
        updatedCameraDto.setAiEngines("New Engines");
        updatedCameraDto.setEnabled(false);

        when(cameraMapper.update(request, existingCamera))
                .thenReturn(updatedCamera);

        when(cameraRepository.save(any(Camera.class)))
                .thenReturn(updatedCamera);

        when(cameraMapper.toDto(any(Camera.class)))
                .thenReturn(updatedCameraDto);


        BaseValueResponse<CameraDto> response = cameraService
                .updateCamera(request, 1);

        assertTrue(response.getSuccess());
        assertNotNull(response.getValue());
        assertEquals("New Name", response.getValue().getName());
        assertEquals("New Tags", response.getValue().getCameraTags());
        assertEquals("https://new-url", response.getValue().getRtspUrl());
        assertEquals("New Engines", response.getValue().getAiEngines());
        assertFalse(response.getValue().getEnabled());
    }

    @Test
    void updateCamera_cameraNotFound() {
        UpdateCameraRequest request = new UpdateCameraRequest();
        request.setName("New Name");
        request.setCameraTags("New Tags");
        request.setRtspUrl("https://new-url");
        request.setAiEngines("New Engines");
        request.setEnabled(false);

        when(cameraRepository.findById(1)).thenReturn(Optional.empty());

        BaseValueResponse<CameraDto> response = cameraService.updateCamera(request, 1);

        assertFalse(response.getSuccess());
        assertNull(response.getValue());
    }

    @Test
    void updateField_noChanges() {
        UpdateCameraRequest request = new UpdateCameraRequest();
        request.setName("Entrance Hall");
        request.setCameraTags("Chip,Chip");
        request.setRtspUrl("https://mock");
        request.setAiEngines("ORL,LP,FR");
        request.setEnabled(true);
        request.setOcParam(this.cameraOcParam());

        Camera existingCamera = new Camera();
        existingCamera.setId(1);
        existingCamera.setName("Entrance Hall");
        existingCamera.setCameraTags("Chip,Chip");
        existingCamera.setRtspUrl("https://mock");
        existingCamera.setAiEngines("ORL,LP,FR");
        existingCamera.setEnabled(true);

        when(cameraRepository.findById(1)).thenReturn(Optional.of(existingCamera));
        when(cameraMapper.update(request, existingCamera))
                .thenReturn(existingCamera);
        when(cameraMapper.toDto(any(Camera.class))).thenReturn(
                CameraDto.builder().id(1).name("Entrance Hall")
                        .id(1)
                        .name("Entrance Hall")
                        .cameraTags("Chip,Chip")
                        .rtspUrl("https://mock")
                        .aiEngines("ORL,LP,FR")
                        .enabled(true)
                        .build());

        BaseValueResponse<CameraDto> response = cameraService.updateCamera(request, 1);

        assertTrue(response.getSuccess());
        assertEquals(request.getName(), response.getValue().getName());
        assertEquals(request.getCameraTags(), response.getValue().getCameraTags());
        assertEquals(request.getRtspUrl(), response.getValue().getRtspUrl());
        assertEquals(request.getAiEngines(), response.getValue().getAiEngines());
        assertEquals(request.getEnabled(), response.getValue().getEnabled());
        assertEquals(1, request.getOcParam().getPolygon().size());
        assertEquals(1, request.getOcParam().getLine().size());
    }

    private CameraParamsDto cameraOcParam() {
        CameraParamsDto ocParam = new CameraParamsDto();
        ocParam.setPolygon(List.of(
            new CameraCoordinatePolygonDto(
                "Polygon 1",
                "#ED6237",
                List.of("class1"),
                List.of(List.of(1.0, 2.0)))));
        ocParam.setLine(List.of(
            new CameraCoordinateLineDto(
                "Line 1",
                "#ED6237",
                List.of("class1"),
                List.of(List.of(
                    List.of(1.0, 2.0),
                    List.of(3.0, 4.0))))));
        return ocParam;
    }
}
