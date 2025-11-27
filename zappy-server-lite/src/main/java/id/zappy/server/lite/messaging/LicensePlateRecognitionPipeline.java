package id.zappy.server.lite.messaging;

import id.zappy.server.lite.config.properties.CameraProperties;
import id.zappy.server.lite.config.properties.MessagingProperties;
import id.zappy.server.lite.config.properties.ZappyProperties;
import id.zappy.server.lite.exception.ApplicationErrorCode;
import id.zappy.server.lite.exception.ServiceException;
import java.io.Closeable;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.zeromq.ZContext;


/**
 * The type License plate recognition pipeline.
 */
@RequiredArgsConstructor
public class LicensePlateRecognitionPipeline implements Closeable {

    private final ZappyProperties zappyProperties;
    private final MessagingProperties messagingProperties;
    private final MessageHandler messageHandler;

    private final ConcurrentHashMap<String, ExecutorService> executors = new ConcurrentHashMap<>();
    private static final Logger logger = LoggerFactory.getLogger(LicensePlateRecognitionPipeline.class);


    /**
     * Start to listen to stream from zero mq.
     *
     * @param topic the topic
     */
    public void start(String topic) {
        CameraProperties cameraProperties = zappyProperties.getCamera();
        logger.info("Starting license plate recognition pipeline for {}", topic);
        if (executors.containsKey(topic)) {
            throw new ServiceException(ApplicationErrorCode.LICENSE_PLATE_STREAM_ALREADY_EXISTS);
        }

        if (executors.size() >= cameraProperties.getMaxCount()) {
            throw new ServiceException(ApplicationErrorCode.LICENSE_PLATE_STREAM_EXCEED_LIMIT);
        }

        try (ZContext context = new ZContext()) {
            ExecutorService executor = Executors.newSingleThreadExecutor();
            String endpoint = messagingProperties.getAiTcpEndpoint();

            Runnable stream = new StepListenStream(endpoint, topic, context, messageHandler);
            // Execute tasks using TaskExecutor
            executor.execute(stream);
            executors.put(topic, executor);
        }
    }

    /**
     * Stop.
     *
     * @param topic the topic
     */
    public void stop(String topic) {
        logger.info("Stopping license plate recognition pipeline for {}", topic);
        ExecutorService executor = executors.get(topic);
        if (Objects.isNull(executor)) {
            throw new ServiceException(ApplicationErrorCode.LICENSE_PLATE_STREAM_NOT_FOUND);
        }

        executor.shutdown();
        try {
            boolean awaited = executor.awaitTermination(5, TimeUnit.SECONDS);
            if (!awaited) {
                executor.shutdownNow();
            }
            executors.remove(topic);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            executor.shutdownNow();
        }
    }

    @Override
    public void close() throws IOException {
        executors.forEach((topic, executor) -> executor.shutdownNow());
    }
}
