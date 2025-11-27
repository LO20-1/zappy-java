package id.zappy.server.mapper;

import id.zappy.server.entity.FrTargetFace;
import id.zappy.server.model.dto.FrTargetFaceDto;
import id.zappy.server.model.request.FrTargetFaceRequest;
import id.zappy.server.projection.FrTargetFaceProjection;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * The interface FR target face mapper.
 */
@Mapper(componentModel = "spring")
public interface FrTargetFaceMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "frList", ignore = true)
    @Mapping(target = "medias", ignore = true)
    FrTargetFace toEntity(FrTargetFaceRequest frTargetFaceDto);

    @Mapping(target = "medias", ignore = true)
    FrTargetFaceDto toDto(FrTargetFace frTargetFace);

    @Mapping(target = "medias", ignore = true)
    FrTargetFaceDto toDto(FrTargetFaceProjection frTargetFace);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "frList", ignore = true)
    @Mapping(target = "medias", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    FrTargetFace update(FrTargetFaceRequest request, @MappingTarget FrTargetFace frTargetFace);

}