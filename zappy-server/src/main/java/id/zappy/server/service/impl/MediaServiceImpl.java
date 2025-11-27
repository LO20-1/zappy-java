package id.zappy.server.service.impl;

import id.zappy.common.service.StorageService;
import id.zappy.server.entity.Media;
import id.zappy.server.model.dto.UploadMediaDto;
import id.zappy.server.model.enums.ObjectFolder;
import id.zappy.server.model.request.UploadMediaRequest;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.repository.MediaRepository;
import id.zappy.server.service.MediaService;
import jakarta.activation.MimetypesFileTypeMap;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Media Service Implementation Class.
 */
@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {

    private final StorageService storageService;
    private final MediaRepository mediaRepository;

    @Override
    public BaseValueResponse<UploadMediaDto> generateUploadUrl(UploadMediaRequest request) {
        String path = generateFilePath(request.getFileName(), request.getObjectFolder());

        MimetypesFileTypeMap fileTypeMap = new MimetypesFileTypeMap();
        String mimeType = fileTypeMap.getContentType(request.getFileName());

        Media media = new Media();
        media.setPath(path);
        media.setFileName(request.getFileName());
        media.setMimeType(mimeType);
        media.setFileSize(0);
        media = mediaRepository.save(media);

        String uploadUrl = storageService.generateUploadPreSignedUrl(path);

        UploadMediaDto dto = UploadMediaDto.builder()
            .mediaId(media.getId())
            .uploadUrl(uploadUrl)
            .build();

        return BaseValueResponse.<UploadMediaDto>builder()
            .success(true)
            .value(dto)
            .build();
    }

    private String generateFilePath(String fileName, ObjectFolder objectFolder) {
        LocalDate currentDate = LocalDate.now();
        String formattedDate = currentDate.format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        return objectFolder.getValue() + "/" + formattedDate + "/" + fileName;
    }
}
