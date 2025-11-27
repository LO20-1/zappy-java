package id.zappy.server.lite.messaging;

import org.zeromq.ZMsg;

/**
 * The interface Message handler.
 */
public interface MessageHandler {

    /**
     * Handle message.
     *
     * @param message the message
     */
    void handleMessage(ZMsg message);

    /**
     * On close.
     *
     * @param topic the topic
     */
    void onClose(String topic);

}
