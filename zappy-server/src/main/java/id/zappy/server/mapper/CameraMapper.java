package id.zappy.server.mapper;

import static org.mapstruct.NullValuePropertyMappingStrategy.IGNORE;
import id.zappy.server.entity.Camera;
import id.zappy.server.model.dto.CameraDto;
import id.zappy.server.model.request.CreateCameraRequest;
import id.zappy.server.model.request.UpdateCameraRequest;
import id.zappy.server.model.request.integration.zappyai.InitInferenceRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


/**
 * Mapper interface to map camera entities.
 */
@Mapper(componentModel = "spring")
public interface CameraMapper {

    CameraDto toDto(Camera camera);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = IGNORE)
    Camera update(UpdateCameraRequest request, @MappingTarget Camera camera);

    @Mapping(source = "request.name", target = "name")
    @Mapping(source = "request.cameraTags", target = "cameraTags")
    @Mapping(source = "request.rtspUrl", target = "rtspUrl")
    @Mapping(source = "request.aiEngines", target = "aiEngines")
    @Mapping(source = "request.enabled", target = "enabled")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "ocParam", ignore = true)
    @Mapping(target = "lprParam", ignore = true)
    @Mapping(target = "frParam", ignore = true)
    Camera requestToEntity(@MappingTarget Camera camera, CreateCameraRequest request);

    /**
     * To init inference request init inference request.
     *
     * @param camera the camera
     * @return the init inference request
     */
    @Mapping(source = "name", target = "name")
    @Mapping(source = "aiEngines", target = "source")
    InitInferenceRequest toInitInferenceRequest(Camera camera);
}
