package id.zappy.server.mapper;

import id.zappy.server.entity.FrList;
import id.zappy.server.entity.FrTargetFace;
import id.zappy.server.model.dto.FrListDto;
import id.zappy.server.model.dto.FrTargetFaceDto;
import id.zappy.server.model.request.FrTargetFaceRequest;
import id.zappy.server.projection.FrTargetFaceProjection;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-10-24T19:36:20+0700",
    comments = "version: 1.6.2, compiler: javac, environment: Java 17.0.11 (Oracle Corporation)"
)
@Component
public class FrTargetFaceMapperImpl implements FrTargetFaceMapper {

    @Override
    public FrTargetFace toEntity(FrTargetFaceRequest frTargetFaceDto) {
        if ( frTargetFaceDto == null ) {
            return null;
        }

        FrTargetFace frTargetFace = new FrTargetFace();

        frTargetFace.setName( frTargetFaceDto.name() );
        frTargetFace.setBirthdate( frTargetFaceDto.birthdate() );
        frTargetFace.setGender( frTargetFaceDto.gender() );
        frTargetFace.setDescription( frTargetFaceDto.description() );

        return frTargetFace;
    }

    @Override
    public FrTargetFaceDto toDto(FrTargetFace frTargetFace) {
        if ( frTargetFace == null ) {
            return null;
        }

        FrTargetFaceDto frTargetFaceDto = new FrTargetFaceDto();

        frTargetFaceDto.setId( frTargetFace.getId() );
        frTargetFaceDto.setName( frTargetFace.getName() );
        frTargetFaceDto.setBirthdate( frTargetFace.getBirthdate() );
        frTargetFaceDto.setGender( frTargetFace.getGender() );
        frTargetFaceDto.setDescription( frTargetFace.getDescription() );
        frTargetFaceDto.setCreatedOn( frTargetFace.getCreatedOn() );
        frTargetFaceDto.setFrList( frListToFrListDto( frTargetFace.getFrList() ) );

        return frTargetFaceDto;
    }

    @Override
    public FrTargetFaceDto toDto(FrTargetFaceProjection frTargetFace) {
        if ( frTargetFace == null ) {
            return null;
        }

        FrTargetFaceDto frTargetFaceDto = new FrTargetFaceDto();

        frTargetFaceDto.setId( frTargetFace.getId() );
        frTargetFaceDto.setName( frTargetFace.getName() );
        frTargetFaceDto.setBirthdate( frTargetFace.getBirthdate() );
        frTargetFaceDto.setGender( frTargetFace.getGender() );
        frTargetFaceDto.setDescription( frTargetFace.getDescription() );
        frTargetFaceDto.setCreatedOn( frTargetFace.getCreatedOn() );
        frTargetFaceDto.setFrList( frListToFrListDto( frTargetFace.getFrList() ) );

        return frTargetFaceDto;
    }

    @Override
    public FrTargetFace update(FrTargetFaceRequest request, FrTargetFace frTargetFace) {
        if ( request == null ) {
            return frTargetFace;
        }

        if ( request.name() != null ) {
            frTargetFace.setName( request.name() );
        }
        if ( request.birthdate() != null ) {
            frTargetFace.setBirthdate( request.birthdate() );
        }
        if ( request.gender() != null ) {
            frTargetFace.setGender( request.gender() );
        }
        if ( request.description() != null ) {
            frTargetFace.setDescription( request.description() );
        }

        return frTargetFace;
    }

    protected FrListDto frListToFrListDto(FrList frList) {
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

        Integer faceCount = null;

        FrListDto frListDto = new FrListDto( id, name, color, faceCount, createdOn );

        return frListDto;
    }
}
