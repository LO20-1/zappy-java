package id.zappy.server.mapper;

import id.zappy.server.entity.Camera;
import id.zappy.server.model.dto.CameraDto;
import id.zappy.server.model.request.CreateCameraRequest;
import id.zappy.server.model.request.UpdateCameraRequest;
import id.zappy.server.model.request.integration.zappyai.InitInferenceRequest;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-10-24T19:36:20+0700",
    comments = "version: 1.6.2, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class CameraMapperImpl implements CameraMapper {

    @Override
    public CameraDto toDto(Camera camera) {
        if ( camera == null ) {
            return null;
        }

        CameraDto.CameraDtoBuilder cameraDto = CameraDto.builder();

        cameraDto.id( camera.getId() );
        cameraDto.name( camera.getName() );
        cameraDto.cameraTags( camera.getCameraTags() );
        cameraDto.rtspUrl( camera.getRtspUrl() );
        cameraDto.aiEngines( camera.getAiEngines() );
        cameraDto.enabled( camera.getEnabled() );
        cameraDto.createdOn( camera.getCreatedOn() );
        cameraDto.frParam( camera.getFrParam() );
        cameraDto.ocParam( camera.getOcParam() );
        cameraDto.lprParam( camera.getLprParam() );

        return cameraDto.build();
    }

    @Override
    public Camera update(UpdateCameraRequest request, Camera camera) {
        if ( request == null ) {
            return camera;
        }

        if ( request.getName() != null ) {
            camera.setName( request.getName() );
        }
        if ( request.getCameraTags() != null ) {
            camera.setCameraTags( request.getCameraTags() );
        }
        if ( request.getRtspUrl() != null ) {
            camera.setRtspUrl( request.getRtspUrl() );
        }
        if ( request.getAiEngines() != null ) {
            camera.setAiEngines( request.getAiEngines() );
        }
        if ( request.getEnabled() != null ) {
            camera.setEnabled( request.getEnabled() );
        }
        if ( request.getOcParam() != null ) {
            camera.setOcParam( request.getOcParam() );
        }
        if ( request.getLprParam() != null ) {
            camera.setLprParam( request.getLprParam() );
        }
        if ( request.getFrParam() != null ) {
            camera.setFrParam( request.getFrParam() );
        }

        return camera;
    }

    @Override
    public Camera requestToEntity(Camera camera, CreateCameraRequest request) {
        if ( request == null ) {
            return camera;
        }

        camera.setName( request.getName() );
        camera.setCameraTags( request.getCameraTags() );
        camera.setRtspUrl( request.getRtspUrl() );
        camera.setAiEngines( request.getAiEngines() );
        camera.setEnabled( request.getEnabled() );

        return camera;
    }

    @Override
    public InitInferenceRequest toInitInferenceRequest(Camera camera) {
        if ( camera == null ) {
            return null;
        }

        InitInferenceRequest initInferenceRequest = new InitInferenceRequest();

        initInferenceRequest.setName( camera.getName() );
        initInferenceRequest.setSource( camera.getAiEngines() );

        return initInferenceRequest;
    }
}
