package id.zappy.server.service.integration.zappyai;

import id.zappy.server.model.request.integration.zappyai.InitInferenceRequest;
import id.zappy.server.model.request.integration.zappyai.StreamInferenceRequest;
import id.zappy.server.model.response.BaseResponse;

/**
 * The interface AI service.
 */
public interface AiService {

    /**
     * Start ai process base response.
     *
     * @param request the request
     * @return the base response
     */
    BaseResponse start(InitInferenceRequest request);

    /**
     * Stop ai process base response.
     *
     * @param name the name
     * @return the base response
     */
    BaseResponse stop(String name);

    /**
     * Stream ai process base response.
     *
     * @param request the request
     * @return the base response
     */
    BaseResponse stream(StreamInferenceRequest request);
}
