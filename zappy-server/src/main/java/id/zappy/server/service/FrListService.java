package id.zappy.server.service;

import id.zappy.server.model.dto.FrListDto;
import id.zappy.server.model.request.FrListRequest;
import id.zappy.server.model.request.FrListSearchRequest;
import id.zappy.server.model.response.BaseListResponse;
import id.zappy.server.model.response.BasePageResponse;
import id.zappy.server.model.response.BaseResponse;
import id.zappy.server.model.response.BaseValueResponse;
import org.springframework.data.domain.Pageable;

/**
 * The interface FR list service.
 */
public interface FrListService {

    BaseValueResponse<FrListDto> createFrList(FrListRequest request);

    BaseValueResponse<FrListDto> updateFrList(Integer id, FrListRequest request);

    BaseResponse deleteFrList(Integer id);

    BaseValueResponse<FrListDto> getFrListById(Integer id);

    BaseListResponse<FrListDto> getFrList();

    BasePageResponse<FrListDto> searchFrList(FrListSearchRequest request, Pageable pageable);

}
