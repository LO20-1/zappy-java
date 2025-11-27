package id.zappy.server.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import id.zappy.common.service.StorageService;
import id.zappy.server.entity.Media;
import id.zappy.server.model.dto.UploadMediaDto;
import id.zappy.server.model.request.UploadMediaRequest;
import id.zappy.server.model.response.BaseValueResponse;
import id.zappy.server.repository.MediaRepository;
import id.zappy.server.service.impl.MediaServiceImpl;
import jakarta.activation.MimetypesFileTypeMap;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Media Service Unit Test Class.
 */
@ExtendWith(MockitoExtension.class)
class MediaServiceTest {

    @Mock
    private StorageService storageService;

    @Mock
    private MediaRepository mediaRepository;

    @InjectMocks
    private MediaServiceImpl mediaService;

    private UploadMediaRequest request;

    @BeforeEach
    void setUp() {
        request = new UploadMediaRequest();
        request.setFileName("test-file.jpg");
    }

    @Test
    void testGenerateUploadUrl_Success() {
        String filePath =
            LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd")) + "/test-file.jpg";
        Media media = new Media();
        media.setId(1);
        media.setFileName(request.getFileName());
        media.setPath(filePath);
        media.setMimeType("image/jpeg");

        String uploadUrl = "https://storage.url/upload-url";
        when(storageService.generateUploadPreSignedUrl(anyString())).thenReturn(uploadUrl);
        when(mediaRepository.save(any(Media.class))).thenReturn(media);

        BaseValueResponse<UploadMediaDto> response = mediaService.generateUploadUrl(request);

        assertTrue(response.getSuccess());
        assertNotNull(response.getValue());
        assertEquals(1, response.getValue().getMediaId());
        assertEquals(uploadUrl, response.getValue().getUploadUrl());
        verify(storageService).generateUploadPreSignedUrl(anyString());
        verify(mediaRepository).save(any(Media.class));
    }

    @Test
    void testGenerateUploadUrl_InvalidMimeType() {
        // Given
        request.setFileName("test-file.unknown");

        // Mock behavior
        Media media = new Media();
        media.setId(1);
        media.setFileName(request.getFileName());
        media.setPath("path");
        media.setMimeType("image/jpeg");
        when(mediaRepository.save(any(Media.class))).thenReturn(media);

        when(storageService.generateUploadPreSignedUrl(anyString()))
            .thenReturn("https://storage.url/upload-url");

        // When
        BaseValueResponse<UploadMediaDto> response = mediaService.generateUploadUrl(request);

        // Then
        assertTrue(response.getSuccess());
        assertNotNull(response.getValue());
        assertEquals("https://storage.url/upload-url", response.getValue().getUploadUrl());
    }

}
