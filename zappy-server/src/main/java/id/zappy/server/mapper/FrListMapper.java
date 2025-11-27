package id.zappy.server.mapper;

import id.zappy.server.entity.FrList;
import id.zappy.server.model.dto.FrListDto;
import id.zappy.server.model.request.FrListRequest;
import id.zappy.server.projection.FrListProjection;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


/**
 * Mapper interface to map fr list entities.
 */
@Mapper(componentModel = "spring")
public interface FrListMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "frTargetFaces", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    FrList toEntity(FrListRequest request);

    @Mapping(target = "faceCount", expression = "java(frList.getFrTargetFaces().size())")
    FrListDto toDto(FrList frList);

    @Mapping(target = "faceCount", expression = "java(frList.getFrTargetFaces().size())")
    FrListDto toDto(FrListProjection frList);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "frTargetFaces", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    FrList update(FrListRequest request, @MappingTarget FrList frList);

}