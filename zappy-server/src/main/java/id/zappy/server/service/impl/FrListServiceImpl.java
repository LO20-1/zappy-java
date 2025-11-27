package id.zappy.server.service.impl;

import id.zappy.server.entity.FrList;
import id.zappy.server.exception.ApplicationErrorCode;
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
import id.zappy.server.service.FrListService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * The type FR list service.
 */
@Service
@RequiredArgsConstructor
public class FrListServiceImpl implements FrListService {

    private final FrListRepository frListRepository;
    private final FrListMapper frListMapper;

    @Override
    public BaseValueResponse<FrListDto> createFrList(FrListRequest request) {
        FrList frList = frListMapper.toEntity(request);
        frList = frListRepository.save(frList);
        return BaseValueResponse.<FrListDto>builder()
            .value(frListMapper.toDto(frList))
            .build();
    }

    @Override
    public BaseValueResponse<FrListDto> updateFrList(Integer id, FrListRequest request) {
        FrList frList = this.findFrListByIdOrElseThrow(id);
        frList = frListMapper.update(request, frList);
        frList = frListRepository.save(frList);
        return BaseValueResponse.<FrListDto>builder()
            .value(frListMapper.toDto(frList))
            .build();
    }

    @Override
    public BaseResponse deleteFrList(Integer id) {
        FrList frList = this.findFrListByIdOrElseThrow(id);
        frListRepository.delete(frList);
        return BaseResponse.builder().build();
    }

    @Override
    public BaseValueResponse<FrListDto> getFrListById(Integer id) {
        FrList frList = this.findFrListByIdOrElseThrow(id);
        return BaseValueResponse.<FrListDto>builder()
            .value(frListMapper.toDto(frList))
            .build();
    }

    @Override
    public BaseListResponse<FrListDto> getFrList() {
        List<FrList> frLists = frListRepository.findAll();
        return BaseListResponse.<FrListDto>builder()
            .list(frLists.stream().map(frListMapper::toDto).toList())
            .build();
    }

    @Override
    public BasePageResponse<FrListDto> searchFrList(
        FrListSearchRequest request, Pageable pageable) {
        Page<FrListProjection> frLists = frListRepository.search(request, pageable);

        Page<FrListDto> response = frLists.map(frListMapper::toDto);
        return BasePageResponse.build(response);
    }

    private FrList findFrListByIdOrElseThrow(Integer id) {
        return frListRepository.findById(id)
            .orElseThrow(() -> new ServiceException(ApplicationErrorCode.ITEM_NOT_FOUND));
    }
}
