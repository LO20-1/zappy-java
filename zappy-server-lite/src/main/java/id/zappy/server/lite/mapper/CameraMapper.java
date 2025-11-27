package id.zappy.server.lite.mapper;


import id.zappy.server.lite.entity.Camera;
import id.zappy.server.lite.model.request.CameraRequest;
import id.zappy.server.lite.model.response.CameraResponse;
import id.zappy.server.lite.service.integration.zappyai.InitInferenceRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * The interface Camera mapper.
 */
@Mapper(componentModel = "spring")
public interface CameraMapper {

    /**
     * To dto camera response.
     *
     * @param camera the camera
     * @return the camera response
     */
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "cameraStatus", ignore = true)
    CameraResponse toDto(Camera camera);

    /**
     * To init inference request init inference request.
     *
     * @param camera the camera
     * @return the init inference request
     */
    @Mapping(source = "id", target = "name")
    @Mapping(source = "licensePlateThreshold", target = "licensePlateDetectionThreshold")
    InitInferenceRequest toInitInferenceRequest(Camera camera);

    /**
     * To entity camera.
     *
     * @param camera the camera
     * @return the camera
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "output", ignore = true)
    @Mapping(target = "topic", ignore = true)
    Camera toEntity(CameraRequest camera);

    /**
     * Update camera.
     *
     * @param in the in
     * @param en the en
     * @return the camera
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "output", ignore = true)
    @Mapping(target = "topic", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Camera update(CameraRequest in, @MappingTarget Camera en);

}
