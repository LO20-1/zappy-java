package id.zappy.server.lite.service.impl;

import id.zappy.server.lite.entity.Tag;
import id.zappy.server.lite.exception.ApplicationErrorCode;
import id.zappy.server.lite.exception.ServiceException;
import id.zappy.server.lite.mapper.TagMapper;
import id.zappy.server.lite.model.request.TagRequest;
import id.zappy.server.lite.model.response.BaseListResponse;
import id.zappy.server.lite.model.response.BaseResponse;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.TagResponse;
import id.zappy.server.lite.repository.TagRepository;
import id.zappy.server.lite.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * The type Tag service.
 */
@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;
    private final TagMapper tagMapper;

    @Override
    public BaseListResponse<TagResponse> findAll() {
        List<Tag> tags = tagRepository.findAll();
        return BaseListResponse.<TagResponse>builder()
                .list(tags.stream().map(tagMapper::toDto).toList())
                .build();
    }

    @Override
    public BaseValueResponse<TagResponse> findById(Integer id) {
        Tag tag = this.findByIdOrElseThrowException(id);
        TagResponse response = tagMapper.toDto(tag);
        return BaseValueResponse.<TagResponse>builder()
                .value(response)
                .build();
    }

    @Override
    public BaseValueResponse<TagResponse> update(Integer id, TagRequest request) {
        Tag tag = this.findByIdOrElseThrowException(id);
        tag = tagMapper.update(request, tag);
        tag = tagRepository.save(tag);
        TagResponse response = tagMapper.toDto(tag);
        return BaseValueResponse.<TagResponse>builder()
                .value(response)
                .build();
    }

    @Override
    public BaseValueResponse<TagResponse> save(TagRequest request) {
        Tag tag = tagMapper.toEntity(request);
        tag = tagRepository.save(tag);
        TagResponse response = tagMapper.toDto(tag);
        return BaseValueResponse.<TagResponse>builder()
                .value(response)
                .build();
    }

    @Override
    public BaseResponse deleteById(Integer id) {
        tagRepository.deleteById(id);
        return BaseResponse.builder().build();
    }

    private Tag findByIdOrElseThrowException(Integer id) {
        return tagRepository.findById(id)
                .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
    }
}
