package id.zappy.server.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.server.entity.elastic.FaceRecognitionEntity;
import id.zappy.server.messaging.dto.FaceRecognitionMessageDto;
import id.zappy.server.repository.elastic.FaceRecognitionRepository;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHandler;
import org.springframework.messaging.MessagingException;
import org.springframework.stereotype.Component;

/**
 * The type Face recognition message handler.
 */
@Component
@RequiredArgsConstructor
public class FrMessageHandler implements MessageHandler {

    public static final Logger log = LoggerFactory.getLogger(FrMessageHandler.class);

    private final ObjectMapper mapper;
    private final FaceRecognitionRepository frRepository;

    @Override
    public void handleMessage(@NotNull Message<?> message) throws MessagingException {
        try {
            FaceRecognitionMessageDto parsed = mapper.readValue(
                (byte[]) message.getPayload(),
                FaceRecognitionMessageDto.class);

            log.info("Received face recognition message: {}", parsed);

            FaceRecognitionEntity fr = new FaceRecognitionEntity();
            BeanUtils.copyProperties(parsed, fr);
            frRepository.save(fr);
        } catch (IOException e) {
            log.error("Error parsing face recognition message", e);
        }
    }

}
