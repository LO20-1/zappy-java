package id.zappy.server.service;

import id.zappy.server.model.dto.FrTargetFaceDto;
import id.zappy.server.model.request.FrTargetFaceRequest;
import id.zappy.server.model.request.FrTargetFaceSearchRequest;
import id.zappy.server.model.response.BasePageResponse;
import id.zappy.server.model.response.BaseValueResponse;
import org.springframework.data.domain.Pageable;


/**
 * FR Target face service interface.
 */
public interface FrTargetFaceService {

    BaseValueResponse<FrTargetFaceDto> getFrTargetFace(Integer id);

    BaseValueResponse<FrTargetFaceDto> createFrTargetFace(FrTargetFaceRequest request);

    BaseValueResponse<FrTargetFaceDto> updateFrTargetFace(Integer id, FrTargetFaceRequest request);

    void deleteFrTargetFace(Integer id);

    BasePageResponse<FrTargetFaceDto> searchFrTargetFaces(
        FrTargetFaceSearchRequest searchRequest, Pageable pageable);

}
