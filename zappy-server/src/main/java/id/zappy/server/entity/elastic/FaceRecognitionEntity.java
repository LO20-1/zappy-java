package id.zappy.server.entity.elastic;

import id.zappy.server.messaging.dto.FaceObjectsDto;
import id.zappy.server.messaging.dto.FrameObjectDto;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.elasticsearch.annotations.DateFormat;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;


/**
 * The type Face recognition.
 */
@Getter
@Setter
@Document(indexName = "#{@elasticIndex.generate('fr')}")
public class FaceRecognitionEntity {

    @Id
    private String id;

    @Field(type = FieldType.Nested)
    private FaceObjectsDto objects;

    @Field(type = FieldType.Text)
    private String streamName;

    @Field(type = FieldType.Text)
    private String framePath;

    @Field(type = FieldType.Nested)
    private List<FrameObjectDto> frameObjects;

    @Field(type = FieldType.Date, format = DateFormat.date_hour_minute_second)
    private LocalDateTime createdOn = LocalDateTime.now();

}
