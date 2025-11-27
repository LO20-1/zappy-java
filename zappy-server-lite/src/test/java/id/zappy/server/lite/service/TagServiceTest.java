package id.zappy.server.lite.service;

import id.zappy.server.lite.entity.Tag;
import id.zappy.server.lite.exception.ApplicationErrorCode;
import id.zappy.server.lite.exception.ServiceException;
import id.zappy.server.lite.mapper.TagMapper;
import id.zappy.server.lite.model.request.TagRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.TagResponse;
import id.zappy.server.lite.repository.TagRepository;
import id.zappy.server.lite.service.impl.TagServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TagServiceTest {

    @Mock
    private TagRepository tagRepository;

    @Mock
    private TagMapper tagMapper;

    @InjectMocks
    private TagServiceImpl tagService;


    @Test
    void testFindAll() {
        // Given
        List<Tag> tags = List.of(new Tag()); // Mock the Tag list
        List<TagResponse> tagResponses = List.of(TagResponse.builder().build()); // Mock the DTO list
        when(tagRepository.findAll()).thenReturn(tags);
        when(tagMapper.toDto(any(Tag.class))).thenReturn(tagResponses.get(0));

        // When
        BaseListResponse<TagResponse> result = tagService.findAll();

        // Then
        assertEquals(1, result.getList().size());
        verify(tagRepository, times(1)).findAll();
        verify(tagMapper, times(1)).toDto(any(Tag.class));
    }

    @Test
    void testFindById() {
        // Given
        Tag tag = new Tag(); // Mock the entity
        TagResponse tagResponse = TagResponse.builder().build(); // Mock the DTO
        when(tagRepository.findById(anyInt())).thenReturn(Optional.of(tag));
        when(tagMapper.toDto(any(Tag.class))).thenReturn(tagResponse);

        // When
        BaseValueResponse<TagResponse> result = tagService.findById(1);

        // Then
        assertEquals(tagResponse, result.getValue());
        verify(tagRepository, times(1)).findById(1);
        verify(tagMapper, times(1)).toDto(tag);
    }

    @Test
    void testFindById_NotFound() {
        // Given
        when(tagRepository.findById(anyInt())).thenReturn(Optional.empty());

        // When & Then
        ServiceException exception = assertThrows(ServiceException.class, () -> tagService.findById(1));
        assertEquals(ApplicationErrorCode.ITEM_NOT_FOUND, exception.getErrorCode());
        verify(tagRepository, times(1)).findById(1);
    }

    @Test
    void testUpdate() {
        // Given
        Tag tag = new Tag(); // Mock the entity
        TagRequest tagRequest = TagRequest.builder().build(); // Mock the request
        TagResponse tagResponse = TagResponse.builder().build(); // Mock the DTO

        when(tagRepository.findById(anyInt())).thenReturn(Optional.of(tag));
        when(tagMapper.update(tagRequest, tag)).thenReturn(tag);
        when(tagRepository.save(any(Tag.class))).thenReturn(tag);
        when(tagMapper.toDto(any(Tag.class))).thenReturn(tagResponse);

        // When
        BaseValueResponse<TagResponse> result = tagService.update(1, tagRequest);

        // Then
        assertEquals(tagResponse, result.getValue());
        verify(tagRepository, times(1)).findById(1);
        verify(tagMapper, times(1)).update(tagRequest, tag);
        verify(tagRepository, times(1)).save(tag);
        verify(tagMapper, times(1)).toDto(tag);
    }

    @Test
    void testSave() {
        // Given
        Tag tag = new Tag(); // Mock the entity
        TagRequest tagRequest = TagRequest.builder().build(); // Mock the request
        TagResponse tagResponse = TagResponse.builder().build(); // Mock the DTO

        when(tagMapper.toEntity(any(TagRequest.class))).thenReturn(tag);
        when(tagRepository.save(any(Tag.class))).thenReturn(tag);
        when(tagMapper.toDto(any(Tag.class))).thenReturn(tagResponse);

        // When
        BaseValueResponse<TagResponse> result = tagService.save(tagRequest);

        // Then
        assertEquals(tagResponse, result.getValue());
        verify(tagMapper, times(1)).toEntity(tagRequest);
        verify(tagRepository, times(1)).save(tag);
        verify(tagMapper, times(1)).toDto(tag);
    }

    @Test
    void testDeleteById() {
        // When
        tagService.deleteById(1);

        // Then
        verify(tagRepository, times(1)).deleteById(1);
    }
}