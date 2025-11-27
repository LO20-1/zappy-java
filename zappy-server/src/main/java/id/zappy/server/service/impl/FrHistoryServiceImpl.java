package id.zappy.server.service.impl;

import id.zappy.server.entity.elastic.FaceRecognitionEntity;
import id.zappy.server.model.request.FrHistoryRequest;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.repository.elastic.FaceRecognitionRepository;
import id.zappy.server.service.FrHistoryService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * The type FR History service.
 */
@Service
@RequiredArgsConstructor
public class FrHistoryServiceImpl implements FrHistoryService {
    private final FaceRecognitionRepository faceRecognitionRepository;

    @Override
    public BaseValueResponse<List<FaceRecognitionEntity>> getFrHistoryList(
        FrHistoryRequest request) {
        List<FaceRecognitionEntity> frHistoryList = faceRecognitionRepository.getFrHistory(request);

        BaseValueResponse response = BaseValueResponse.builder().success(true)
            .value(frHistoryList).build();

        return response;
    }
}
