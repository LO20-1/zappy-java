package id.zappy.server.service;

import id.zappy.server.model.dto.UploadMediaDto;
import id.zappy.server.model.request.UploadMediaRequest;
import id.zappy.server.model.response.BaseValueResponse;

/**
 * Media Service Class.
 */
public interface MediaService {

    BaseValueResponse<UploadMediaDto> generateUploadUrl(UploadMediaRequest request);
}
