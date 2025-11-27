package id.zappy.server.mapper;

import id.zappy.server.entity.Media;
import id.zappy.server.model.dto.MediaDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-10-24T19:36:20+0700",
    comments = "version: 1.6.2, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class MediaMapperImpl implements MediaMapper {

    @Override
    public Media toEntity(MediaDto mediaDto) {
        if ( mediaDto == null ) {
            return null;
        }

        Media media = new Media();

        media.setId( mediaDto.getId() );
        media.setPath( mediaDto.getPath() );
        media.setMimeType( mediaDto.getMimeType() );
        media.setFileName( mediaDto.getFileName() );
        media.setFileSize( mediaDto.getFileSize() );

        return media;
    }

    @Override
    public MediaDto toDto(Media media) {
        if ( media == null ) {
            return null;
        }

        MediaDto mediaDto = new MediaDto();

        mediaDto.setId( media.getId() );
        mediaDto.setPath( media.getPath() );
        mediaDto.setMimeType( media.getMimeType() );
        mediaDto.setFileName( media.getFileName() );
        mediaDto.setFileSize( media.getFileSize() );

        return mediaDto;
    }

    @Override
    public Media update(MediaDto mediaDto, Media media) {
        if ( mediaDto == null ) {
            return media;
        }

        if ( mediaDto.getId() != null ) {
            media.setId( mediaDto.getId() );
        }
        if ( mediaDto.getPath() != null ) {
            media.setPath( mediaDto.getPath() );
        }
        if ( mediaDto.getMimeType() != null ) {
            media.setMimeType( mediaDto.getMimeType() );
        }
        if ( mediaDto.getFileName() != null ) {
            media.setFileName( mediaDto.getFileName() );
        }
        if ( mediaDto.getFileSize() != null ) {
            media.setFileSize( mediaDto.getFileSize() );
        }

        return media;
    }
}
