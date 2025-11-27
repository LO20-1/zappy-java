package id.zappy.server.mapper;

import id.zappy.server.entity.Media;
import id.zappy.server.model.dto.MediaDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * The interface Media mapper.
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MediaMapper {

    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "frTargetFaces", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    Media toEntity(MediaDto mediaDto);

    @Mapping(target = "mediaUrl", ignore = true)
    MediaDto toDto(Media media);

    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "frTargetFaces", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Media update(MediaDto mediaDto, @MappingTarget Media media);

}