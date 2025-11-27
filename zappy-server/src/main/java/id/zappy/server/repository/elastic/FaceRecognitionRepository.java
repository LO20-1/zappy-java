package id.zappy.server.repository.elastic;

import id.zappy.server.entity.elastic.FaceRecognitionEntity;
import id.zappy.server.model.request.FrHistoryRequest;
import java.util.List;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

/**
 * Repository for {@link FaceRecognitionEntity}.
 */
public interface FaceRecognitionRepository extends
    ElasticsearchRepository<FaceRecognitionEntity, String> {

    List<FaceRecognitionEntity> getFrHistory(FrHistoryRequest request);
}