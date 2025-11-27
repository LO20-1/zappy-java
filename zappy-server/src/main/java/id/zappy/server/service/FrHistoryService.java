package id.zappy.server.service;

import id.zappy.server.entity.elastic.FaceRecognitionEntity;
import id.zappy.server.model.request.FrHistoryRequest;
import id.zappy.server.model.response.BaseValueResponse;
import java.util.List;

/**
 * The interface FR list service.
 */
public interface FrHistoryService {

    BaseValueResponse<List<FaceRecognitionEntity>> getFrHistoryList(
        FrHistoryRequest request);

}
