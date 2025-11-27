package id.zappy.server.service;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import id.zappy.server.entity.FrList;
import id.zappy.server.entity.FrTargetFace;
import id.zappy.server.exception.ServiceException;
import id.zappy.server.mapper.FrTargetFaceMapper;
import id.zappy.server.model.dto.FrTargetFaceDto;
import id.zappy.server.model.enums.Gender;
import id.zappy.server.model.request.FrTargetFaceRequest;
import id.zappy.server.model.request.FrTargetFaceSearchRequest;
import id.zappy.server.model.response.BasePageResponse;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.projection.FrTargetFaceProjection;
import id.zappy.server.repository.FrListRepository;
import id.zappy.server.repository.FrTargetFaceRepository;
import id.zappy.server.repository.MediaRepository;
import id.zappy.server.service.impl.FrTargetFaceServiceImpl;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

@ExtendWith(MockitoExtension.class)
class FrTargetFaceServiceTest {

    @Mock
    private FrTargetFaceRepository frTargetFaceRepository;

    @Mock
    private FrTargetFaceMapper frTargetFaceMapper;

    @Mock
    private MediaRepository mediaRepository;

    @Mock
    private FrListRepository frListRepository;

    @InjectMocks
    private FrTargetFaceServiceImpl frTargetFaceService;

    @NotNull
    @Contract(" -> new")
    private FrTargetFaceDto buildFrTargetFaceDto() {
        return new FrTargetFaceDto(1, "testing",
            LocalDateTime.now(), Gender.MALE,
            "description", LocalDateTime.now(),
            null, new HashSet<>());
    }

    @NotNull
    @Contract(" -> new")
    private FrTargetFaceRequest buildFrTargetFaceRequest() {
        return new FrTargetFaceRequest("testing", LocalDateTime.now(),
            "description", Gender.MALE, 1, List.of(1));
    }

    @NotNull
    @Contract(" -> new")
    private FrTargetFace buildFrTargetFace() {
        FrTargetFace frTargetFace = new FrTargetFace();
        frTargetFace.setId(1);
        frTargetFace.setName("testing");
        frTargetFace.setBirthdate(LocalDateTime.now());
        frTargetFace.setGender(Gender.MALE);
        frTargetFace.setDescription("description");
        frTargetFace.setMedias(new HashSet<>());
        return frTargetFace;
    }

    @Test
    void givenFrTargetFaceRequest_whenCreateFrTargetFace_thenReturnFrTargetFaceDto() {
        // Given
        FrTargetFaceRequest request = this.buildFrTargetFaceRequest();
        FrTargetFace frTargetFace = this.buildFrTargetFace();
        FrTargetFaceDto frTargetFaceDto = this.buildFrTargetFaceDto();

        when(frTargetFaceMapper.toEntity(any(FrTargetFaceRequest.class))).thenReturn(frTargetFace);
        when(frListRepository.findById(request.frListId())).thenReturn(Optional.of(new FrList()));
        when(mediaRepository.findAllById(request.mediaIds())).thenReturn(new ArrayList<>());
        when(frTargetFaceRepository.save(any(FrTargetFace.class))).thenReturn(frTargetFace);
        when(frTargetFaceMapper.toDto(any(FrTargetFace.class))).thenReturn(frTargetFaceDto);

        // When
        BaseValueResponse<FrTargetFaceDto> response = frTargetFaceService
            .createFrTargetFace(request);

        // Then
        assertNotNull(response);
        assertEquals(frTargetFaceDto, response.getValue());
        verify(frTargetFaceMapper).toEntity(request);
        verify(frListRepository).findById(request.frListId());
        verify(mediaRepository).findAllById(request.mediaIds());
        verify(frTargetFaceRepository).save(frTargetFace);
    }

    @Test
    void givenIdAndFrTargetFaceRequest_whenUpdateFrTargetFace_thenReturnFrTargetFaceDto() {
        // Given
        FrTargetFaceRequest request = this.buildFrTargetFaceRequest();
        FrTargetFace frTargetFace = this.buildFrTargetFace();
        FrTargetFaceDto frTargetFaceDto = this.buildFrTargetFaceDto();

        Integer id = 1;
        when(frTargetFaceRepository.findById(id)).thenReturn(Optional.of(frTargetFace));
        when(frListRepository.findById(request.frListId())).thenReturn(Optional.of(new FrList()));
        when(mediaRepository.findAllById(request.mediaIds())).thenReturn(new ArrayList<>());
        when(frTargetFaceMapper.update(any(FrTargetFaceRequest.class), any(FrTargetFace.class)))
            .thenReturn(frTargetFace);
        when(frTargetFaceMapper.toDto(any(FrTargetFace.class))).thenReturn(frTargetFaceDto);

        // When
        BaseValueResponse<FrTargetFaceDto> response = frTargetFaceService
            .updateFrTargetFace(id, request);

        // Then
        assertNotNull(response);
        assertEquals(frTargetFaceDto, response.getValue());
        verify(frTargetFaceRepository).findById(id);
        verify(frListRepository).findById(request.frListId());
        verify(mediaRepository).findAllById(request.mediaIds());
    }

    @Test
    void givenId_whenDeleteFrTargetFace_thenReturnEmptyResponse() {
        // Given
        FrTargetFace frTargetFace = this.buildFrTargetFace();
        Integer id = 1;
        when(frTargetFaceRepository.findById(id)).thenReturn(Optional.of(frTargetFace));

        // When
        frTargetFaceService.deleteFrTargetFace(id);

        // Then
        verify(frTargetFaceRepository).delete(frTargetFace);
    }

    @Test
    void givenId_whenDeleteFrTargetFace_thenThrowException() {
        // Given
        Integer id = 1;
        when(frTargetFaceRepository.findById(id)).thenReturn(Optional.empty());

        // When Then
        assertThrows(ServiceException.class, () -> frTargetFaceService.deleteFrTargetFace(id));
    }

    @Test
    void givenId_whenGetFrTargetFaceById_thenReturnFrTargetFaceDto() {
        // Given
        Integer id = 1;
        FrTargetFace frTargetFace = this.buildFrTargetFace();
        FrTargetFaceDto frTargetFaceDto = this.buildFrTargetFaceDto();
        when(frTargetFaceRepository.findById(id)).thenReturn(Optional.of(frTargetFace));
        when(frTargetFaceMapper.toDto(any(FrTargetFace.class))).thenReturn(frTargetFaceDto);

        // When
        BaseValueResponse<FrTargetFaceDto> response = frTargetFaceService.getFrTargetFace(id);

        // Then
        assertNotNull(response);
        assertEquals(frTargetFaceDto, response.getValue());
        verify(frTargetFaceRepository).findById(id);
    }

    @Test
    void givenFrTargetFaceSearchRequest_whenSearchFrTargetFaces_thenReturnPageOfFrTargetFaceDtos() {
        // Given
        FrTargetFaceProjection frTargetFace = mock(FrTargetFaceProjection.class);
        FrTargetFaceDto frTargetFaceDto = this.buildFrTargetFaceDto();
        Pageable pageable = Pageable.unpaged();

        Page<FrTargetFaceProjection> frTargetFaceProjections = new PageImpl<>(
            Collections.singletonList(frTargetFace),
            pageable, 1);
        when(frTargetFaceRepository.search(any(), any(Pageable.class)))
            .thenReturn(frTargetFaceProjections);
        when(frTargetFaceMapper.toDto(frTargetFace)).thenReturn(frTargetFaceDto);

        // When
        BasePageResponse<FrTargetFaceDto> response = frTargetFaceService.searchFrTargetFaces(
            new FrTargetFaceSearchRequest("", "", Gender.FEMALE, "", ""), pageable);

        // Then
        assertNotNull(response);
        assertEquals(1, response.getContent().size());
        assertEquals(frTargetFaceDto, response.getContent().get(0));
        verify(frTargetFaceRepository).search(any(), any(Pageable.class));
    }

}