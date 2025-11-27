package id.zappy.server.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import id.zappy.server.entity.FrList;
import id.zappy.server.exception.ServiceException;
import id.zappy.server.mapper.FrListMapper;
import id.zappy.server.model.dto.FrListDto;
import id.zappy.server.model.request.FrListRequest;
import id.zappy.server.model.request.FrListSearchRequest;
import id.zappy.server.model.response.BaseListResponse;
import id.zappy.server.model.response.BasePageResponse;
import id.zappy.server.model.response.BaseResponse;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.projection.FrListProjection;
import id.zappy.server.repository.FrListRepository;
import id.zappy.server.service.impl.FrListServiceImpl;
import java.time.LocalDateTime;
import java.util.Collections;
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
class FrListServiceTest {

    @Mock
    private FrListRepository frListRepository;

    @Mock
    private FrListMapper frListMapper;

    @InjectMocks
    private FrListServiceImpl frListService;


    @NotNull
    @Contract(" -> new")
    private FrListDto buildFrListDto() {
        return new FrListDto(1, "testing", "#000000", 0, LocalDateTime.now());
    }

    @NotNull
    @Contract(" -> new")
    private FrListRequest buildFrListRequest() {
        return new FrListRequest("testing", "#000000");
    }

    @NotNull
    @Contract(" -> new")
    private FrListSearchRequest buildFrSearchRequest() {
        return new FrListSearchRequest("", "", "");
    }

    @NotNull
    @Contract(" -> new")
    private FrList buildFrList() {
        FrList frList = new FrList();
        frList.setId(1);
        frList.setName("testing");
        frList.setColor("#000000");
        return frList;
    }

    @Test
    void givenFrListRequest_whenCreateFrList_thenReturnFrListDto() {
        // Given
        FrListRequest frListRequest = this.buildFrListRequest();
        FrList frList = this.buildFrList();
        FrListDto frListDto = this.buildFrListDto();

        when(frListMapper.toEntity(any(FrListRequest.class))).thenReturn(frList);
        when(frListRepository.save(any(FrList.class))).thenReturn(frList);
        when(frListMapper.toDto(any(FrList.class))).thenReturn(frListDto);

        // When
        BaseValueResponse<FrListDto> response = frListService.createFrList(frListRequest);

        // Then
        assertNotNull(response);
        assertEquals(frListDto, response.getValue());
        verify(frListMapper).toEntity(frListRequest);
        verify(frListRepository).save(frList);
    }

    @Test
    void givenIdAndFrListRequest_whenUpdateFrList_thenReturnFrListDto() {
        // Given
        FrListRequest frListRequest = this.buildFrListRequest();
        FrList frList = this.buildFrList();
        FrListDto frListDto = this.buildFrListDto();

        Integer id = 1;
        when(frListRepository.findById(id)).thenReturn(Optional.of(frList));
        when(frListMapper.update(any(FrListRequest.class), any(FrList.class))).thenReturn(frList);
        when(frListRepository.save(any(FrList.class))).thenReturn(frList);
        when(frListMapper.toDto(any(FrList.class))).thenReturn(frListDto);

        // When
        BaseValueResponse<FrListDto> response = frListService.updateFrList(id, frListRequest);

        // Then
        assertNotNull(response);
        assertEquals(frListDto, response.getValue());
        verify(frListRepository).findById(id);
        verify(frListMapper).update(frListRequest, frList);
    }

    @Test
    void givenId_whenDeleteFrList_thenReturnEmptyResponse() {
        // Given
        FrList frList = this.buildFrList();
        Integer id = 1;
        when(frListRepository.findById(id)).thenReturn(Optional.of(frList));

        // When
        BaseResponse response = frListService.deleteFrList(id);

        // Then
        assertNotNull(response);
        verify(frListRepository).delete(frList);
    }

    @Test
    void givenId_whenDeleteFrList_thenThrowException() {
        // Given
        Integer id = 1;
        when(frListRepository.findById(id)).thenReturn(Optional.empty());

        // When Then
        assertThrows(ServiceException.class, () -> frListService.deleteFrList(id));
    }

    @Test
    void givenId_whenGetFrListById_thenReturnFrListDto() {
        // Given
        Integer id = 1;
        FrList frList = this.buildFrList();
        FrListDto frListDto = this.buildFrListDto();
        when(frListRepository.findById(id)).thenReturn(Optional.of(frList));
        when(frListMapper.toDto(any(FrList.class))).thenReturn(frListDto);

        // When
        BaseValueResponse<FrListDto> response = frListService.getFrListById(id);

        // Then
        assertNotNull(response);
        assertEquals(frListDto, response.getValue());
        verify(frListRepository).findById(id);
    }

    @Test
    void whenGetFrList_thenReturnListOfFrListDtos() {
        // Given
        FrList frList = this.buildFrList();
        FrListDto frListDto = this.buildFrListDto();

        List<FrList> frLists = Collections.singletonList(frList);

        when(frListRepository.findAll()).thenReturn(frLists);
        when(frListMapper.toDto(any(FrList.class))).thenReturn(frListDto);

        // When
        BaseListResponse<FrListDto> response = frListService.getFrList();

        // Then
        assertNotNull(response);
        assertEquals(1, response.getList().size());
        assertEquals(frListDto, response.getList().get(0));

        verify(frListRepository).findAll();
        verify(frListMapper).toDto(frList);
    }

    @Test
    void givenFrListRequestAndPageable_whenSearchFrList_thenReturnPageOfFrListDtos() {
        // Given
        FrListProjection frListProjection = mock(FrListProjection.class);
        FrListSearchRequest searchRequest = this.buildFrSearchRequest();
        FrListDto frListDto = this.buildFrListDto();

        Pageable pageable = Pageable.unpaged();
        Page<FrListProjection> frListPage = new PageImpl<>(
            Collections.singletonList(frListProjection),
            pageable, 1);
        when(frListRepository.search(
            any(FrListSearchRequest.class), any(Pageable.class)))
            .thenReturn(frListPage);
        when(frListMapper.toDto(frListProjection)).thenReturn(frListDto);

        // When
        BasePageResponse<FrListDto> response = frListService.searchFrList(searchRequest, pageable);

        // Then
        assertNotNull(response);
        verify(frListRepository)
            .search(
                searchRequest,
                pageable);
    }
}