package id.zappy.server.service.impl;

import id.zappy.common.service.imageproxy.ImageProxyService;
import id.zappy.server.entity.FrList;
import id.zappy.server.entity.FrTargetFace;
import id.zappy.server.entity.Media;
import id.zappy.server.exception.ApplicationErrorCode;
import id.zappy.server.exception.ServiceException;
import id.zappy.server.mapper.FrTargetFaceMapper;
import id.zappy.server.mapper.MediaMapper;
import id.zappy.server.model.dto.FrTargetFaceDto;
import id.zappy.server.model.dto.MediaDto;
import id.zappy.server.model.request.FrTargetFaceRequest;
import id.zappy.server.model.request.FrTargetFaceSearchRequest;
import id.zappy.server.model.response.BasePageResponse;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.projection.FrTargetFaceProjection;
import id.zappy.server.repository.FrListRepository;
import id.zappy.server.repository.FrTargetFaceRepository;
import id.zappy.server.repository.MediaRepository;
import id.zappy.server.service.FrTargetFaceService;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


/**
 * The type FR target face service.
 */
@Service
@RequiredArgsConstructor
public class FrTargetFaceServiceImpl implements FrTargetFaceService {

    private final FrTargetFaceMapper frTargetFaceMapper;
    private final MediaMapper mediaMapper;
    private final FrTargetFaceRepository frTargetFaceRepository;
    private final MediaRepository mediaRepository;
    private final FrListRepository frListRepository;
    private final ImageProxyService imageProxyService;

    @Override
    public BaseValueResponse<FrTargetFaceDto> getFrTargetFace(Integer id) {
        final FrTargetFace frTargetFace = this.findFrTargetFaceByIdOrThrow(id);
        return BaseValueResponse.<FrTargetFaceDto>builder()
            .value(this.toDto(frTargetFace))
            .build();
    }

    @Override
    public BaseValueResponse<FrTargetFaceDto> createFrTargetFace(FrTargetFaceRequest request) {
        final FrTargetFace frTargetFace = frTargetFaceMapper.toEntity(request);
        Optional<FrList> frList = frListRepository.findById(request.frListId());
        frList.ifPresent(frTargetFace::setFrList);

        List<Media> medias = mediaRepository.findAllById(request.mediaIds());
        frTargetFace.setMedias(new HashSet<>(medias));

        FrTargetFace saved = frTargetFaceRepository.save(frTargetFace);
        return BaseValueResponse.<FrTargetFaceDto>builder()
            .value(this.toDto(saved))
            .build();
    }

    @Override
    public BaseValueResponse<FrTargetFaceDto> updateFrTargetFace(
        Integer id, FrTargetFaceRequest request) {
        final FrTargetFace frTargetFace = this.findFrTargetFaceByIdOrThrow(id);
        Optional<FrList> frList = frListRepository.findById(request.frListId());
        frList.ifPresent(frTargetFace::setFrList);

        List<Media> medias = mediaRepository.findAllById(request.mediaIds());
        mediaRepository.softDelete(new HashSet<>(medias));
        frTargetFace.setMedias(new HashSet<>(medias));

        FrTargetFace updated = frTargetFaceMapper.update(request, frTargetFace);
        return BaseValueResponse.<FrTargetFaceDto>builder()
            .value(this.toDto(updated))
            .build();
    }

    @Override
    public void deleteFrTargetFace(Integer id) {
        FrTargetFace frTargetFace = this.findFrTargetFaceByIdOrThrow(id);
        mediaRepository.softDelete(new HashSet<>(frTargetFace.getMedias()));
        frTargetFaceRepository.delete(frTargetFace);
    }

    @Override
    public BasePageResponse<FrTargetFaceDto> searchFrTargetFaces(
        FrTargetFaceSearchRequest searchRequest, Pageable pageable) {
        Page<FrTargetFaceProjection> frLists = frTargetFaceRepository
            .search(searchRequest, pageable);

        Page<FrTargetFaceDto> response = frLists.map(this::toDto);
        return BasePageResponse.build(response);
    }

    @NotNull
    private FrTargetFaceDto toDto(FrTargetFace frTargetFace) {
        FrTargetFaceDto dto = frTargetFaceMapper.toDto(frTargetFace);
        dto.setMedias(frTargetFace.getMedias().stream()
            .map(this::toMediaDto)
            .collect(Collectors.toSet()));
        return dto;
    }

    @NotNull
    private FrTargetFaceDto toDto(FrTargetFaceProjection frTargetFace) {
        FrTargetFaceDto dto = frTargetFaceMapper.toDto(frTargetFace);
        dto.setMedias(frTargetFace.getMedias().stream()
            .map(this::toMediaDto)
            .collect(Collectors.toSet()));
        return dto;
    }

    @NotNull
    private MediaDto toMediaDto(Media media) {
        MediaDto mediaDto = mediaMapper.toDto(media);
        mediaDto.setMediaUrl(imageProxyService.generateImageProxyUrl(mediaDto.getPath()));
        return mediaDto;
    }

    private FrTargetFace findFrTargetFaceByIdOrThrow(Integer id) {
        return frTargetFaceRepository.findById(id)
            .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
    }

}
