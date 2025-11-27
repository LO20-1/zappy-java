package id.zappy.server.messaging;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.server.entity.elastic.FaceRecognitionEntity;
import id.zappy.server.messaging.dto.FaceObjectsDto;
import id.zappy.server.messaging.dto.FaceRecognitionMessageDto;
import id.zappy.server.messaging.dto.FrameObjectDto;
import id.zappy.server.repository.elastic.FaceRecognitionRepository;
import java.io.IOException;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;

@ExtendWith(MockitoExtension.class)
class FrMessageHandlerTest {

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private FaceRecognitionRepository frRepository;

    @InjectMocks
    private FrMessageHandler frMessageHandler;

    @Test
    void testHandleMessage_success() throws Exception {
        // Arrange
        FaceRecognitionMessageDto dto = new FaceRecognitionMessageDto();
        dto.setStreamName("test_stream");
        dto.setFramePath("/path/to/frame.jpg");
        dto.setFrameObjects(Collections.singletonList(new FrameObjectDto())); // Add some objects

        FaceObjectsDto faceObjectsDto = new FaceObjectsDto();
        dto.setObjects(faceObjectsDto); // Add objects DTO

        // Using """ to define the JSON payload
        String jsonPayload = """
            {
                "stream_name": "test_stream",
                "frame_path": "/path/to/frame.jpg"
            }
            """;

        byte[] payload = jsonPayload.getBytes();

        Message<byte[]> message = MessageBuilder.withPayload(payload).build();
        when(objectMapper.readValue(payload, FaceRecognitionMessageDto.class)).thenReturn(dto);

        FaceRecognitionEntity entity = new FaceRecognitionEntity();
        when(frRepository.save(any(FaceRecognitionEntity.class))).thenReturn(entity);

        // Act
        frMessageHandler.handleMessage(message);

        // Assert
        verify(objectMapper).readValue(payload, FaceRecognitionMessageDto.class);
        verify(frRepository).save(any(FaceRecognitionEntity.class));
    }

    @Test
    void testHandleMessage_failure() throws Exception {
        // Arrange
        // Using """ to define the JSON payload
        String jsonPayload = """
            {
                "stream_name": "test_stream",
                "frame_path": "/path/to/frame.jpg"
            }
            """;

        byte[] payload = jsonPayload.getBytes();

        Message<byte[]> message = MessageBuilder.withPayload(payload).build();

        // Simulate ObjectMapper throwing an exception
        when(objectMapper.readValue(any(byte[].class), eq(FaceRecognitionMessageDto.class)))
            .thenThrow(new IOException("Parsing error"));

        // Act & Assert
        frMessageHandler.handleMessage(message);

        // Verify that the save method is never called due to the parsing error
        verify(frRepository, never()).save(any(FaceRecognitionEntity.class));
    }

}