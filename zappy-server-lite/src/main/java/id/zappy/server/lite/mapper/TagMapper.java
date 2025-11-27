package id.zappy.server.lite.mapper;


import id.zappy.server.lite.entity.Tag;
import id.zappy.server.lite.model.request.TagRequest;
import id.zappy.server.lite.model.response.TagResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * The interface Tag mapper.
 */
@Mapper(componentModel = "spring")
public interface TagMapper {

    /**
     * To dto tag response.
     *
     * @param tag the tag
     * @return the tag response
     */
    TagResponse toDto(Tag tag);

    /**
     * To entity tag.
     *
     * @param camera the camera
     * @return the tag
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    Tag toEntity(TagRequest camera);

    /**
     * Update tag.
     *
     * @param in the input tag request
     * @param en the entity tag
     * @return the tag
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "createdOn", ignore = true)
    @Mapping(target = "modifiedBy", ignore = true)
    @Mapping(target = "modifiedOn", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Tag update(TagRequest in, @MappingTarget Tag en);

}
