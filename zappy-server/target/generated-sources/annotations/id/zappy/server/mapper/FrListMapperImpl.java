package id.zappy.server.mapper;

import id.zappy.server.entity.FrList;
import id.zappy.server.model.dto.FrListDto;
import id.zappy.server.model.request.FrListRequest;
import id.zappy.server.projection.FrListProjection;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-10-24T19:36:20+0700",
    comments = "version: 1.6.2, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class FrListMapperImpl implements FrListMapper {

    @Override
    public FrList toEntity(FrListRequest request) {
        if ( request == null ) {
            return null;
        }

        FrList frList = new FrList();

        frList.setName( request.name() );
        frList.setColor( request.color() );

        return frList;
    }

    @Override
    public FrListDto toDto(FrList frList) {
        if ( frList == null ) {
            return null;
        }

        Integer id = null;
        String name = null;
        String color = null;
        LocalDateTime createdOn = null;

        id = frList.getId();
        name = frList.getName();
        color = frList.getColor();
        createdOn = frList.getCreatedOn();

        Integer faceCount = frList.getFrTargetFaces().size();

        FrListDto frListDto = new FrListDto( id, name, color, faceCount, createdOn );

        return frListDto;
    }

    @Override
    public FrListDto toDto(FrListProjection frList) {
        if ( frList == null ) {
            return null;
        }

        Integer id = null;
        String name = null;
        String color = null;
        LocalDateTime createdOn = null;

        id = frList.getId();
        name = frList.getName();
        color = frList.getColor();
        createdOn = frList.getCreatedOn();

        Integer faceCount = frList.getFrTargetFaces().size();

        FrListDto frListDto = new FrListDto( id, name, color, faceCount, createdOn );

        return frListDto;
    }

    @Override
    public FrList update(FrListRequest request, FrList frList) {
        if ( request == null ) {
            return frList;
        }

        if ( request.name() != null ) {
            frList.setName( request.name() );
        }
        if ( request.color() != null ) {
            frList.setColor( request.color() );
        }

        return frList;
    }
}
