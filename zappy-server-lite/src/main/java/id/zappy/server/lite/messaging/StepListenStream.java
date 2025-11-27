package id.zappy.server.lite.messaging;

import org.zeromq.SocketType;
import org.zeromq.ZContext;
import org.zeromq.ZMQ;
import org.zeromq.ZMQException;
import org.zeromq.ZMsg;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The type Step listen stream.
 */
public class StepListenStream implements Runnable {

    private static final Logger logger = LoggerFactory.getLogger(StepListenStream.class);

    private final String address;
    private final String topic;
    private final ZContext context;
    private final MessageHandler handler;

    /**
     * Instantiates a new Step listen stream.
     *
     * @param address the address
     * @param topic   the topic
     * @param context the context
     * @param handler the handler
     */
    public StepListenStream(String address, String topic, ZContext context, MessageHandler handler) {
        this.address = address;
        this.topic = topic;
        this.context = context;
        this.handler = handler;
    }

    @Override
    public void run() {
        try (ZMQ.Socket socket = context.createSocket(SocketType.SUB)) {
            socket.connect(address);
            socket.subscribe(topic.getBytes(ZMQ.CHARSET));
            while (!Thread.currentThread().isInterrupted()) {
                ZMsg message = ZMsg.recvMsg(socket);
                if (message != null) handler.handleMessage(message);
            }

        } catch (ZMQException e) {
            if (e.getErrorCode() == 4) {
                logger.warn("Task was interrupted");
                handler.onClose(topic);
            } else {
                logger.error("ZMQException occurred", e);
            }
        }
    }
}
