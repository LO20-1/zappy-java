package id.zappy.server.lite.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import id.zappy.server.lite.mapper.SnapshotMapper;
import id.zappy.server.lite.model.response.BaseValueResponse;
import id.zappy.server.lite.model.response.SnapshotResponse;
import id.zappy.server.lite.service.SnapshotService;
import id.zappy.server.lite.service.integration.zappyai.ZappyAiHttpClient;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.MessagingException;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.zeromq.ZMsg;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static id.zappy.server.lite.service.impl.CameraServiceImpl.CAMERA_TOPIC_PATTERN;


/**
 * The type License plate recognition handler.
 */
@Component
@RequiredArgsConstructor
public class LicensePlateRecognitionHandler implements MessageHandler {

    private final SnapshotMapper snapshotMapper;
    private final ObjectMapper mapper;
    private final SnapshotService snapshotService;
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final ZappyAiHttpClient zappyAiHttpClient;

    private static final Logger log = LoggerFactory.getLogger(LicensePlateRecognitionHandler.class);


    @Override
    public void handleMessage(ZMsg message) {
        String receivedTopic = message.popString();
        String receivedMessage = message.popString();

        try {
            LicensePlateRecognitionMessage licensePlate = mapper.readValue(receivedMessage, LicensePlateRecognitionMessage.class);
            BaseValueResponse<SnapshotResponse> response = snapshotService.save(licensePlate, receivedTopic);

            if (Boolean.FALSE.equals(response.getSuccess())) {
                log.warn("Failed to save license plate message");
            }

            if (Boolean.TRUE.equals(response.getSuccess())) {
                log.trace("Successfully saved license plate to database");
                String destination = "/topic/%s".formatted(receivedTopic);
                LicensePlateRecognitionMessage payload = snapshotMapper.toLicensePlateRecognitionMessage(response.getValue());
                simpMessagingTemplate.convertAndSend(destination, payload);
            }

        } catch (JsonProcessingException e) {
            log.error("Error parsing license plate", e);
        } catch (MessagingException e) {
            log.error("Error send license plate through websocket", e);
        }
    }

    @Override
    public void onClose(String topic) {
        Pattern pattern = Pattern.compile(CAMERA_TOPIC_PATTERN);
        Matcher matcher = pattern.matcher(topic);
        if (matcher.matches()) {
            String cameraId = matcher.group(1);
            zappyAiHttpClient.stopInference(cameraId);
        }
    }
}
