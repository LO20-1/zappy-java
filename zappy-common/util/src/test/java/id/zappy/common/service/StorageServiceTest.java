package id.zappy.common.service;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import io.minio.GetObjectArgs;
import io.minio.GetObjectResponse;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.StatObjectArgs;
import io.minio.StatObjectResponse;
import io.minio.errors.ErrorResponseException;
import io.minio.errors.InsufficientDataException;
import io.minio.messages.ErrorResponse;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
class StorageServiceTest {

    @Mock
    private MinioClient minioClient;

    private StorageService storageService;

    private final String bucketName = "test-bucket";
    private final String filePath = "test-file.txt";

    @BeforeEach
    void setUp() {
        storageService = new StorageService(minioClient, bucketName);
    }

    @Test
    void testGenerateUploadPreSignedUrl() throws Exception {
        when(minioClient.getPresignedObjectUrl(any(GetPresignedObjectUrlArgs.class)))
                .thenReturn("http://example.com/upload-url");
        String uploadUrl = storageService.generateUploadPreSignedUrl(filePath);

        assertNotNull(uploadUrl);
        assertEquals("http://example.com/upload-url", uploadUrl);
        ArgumentCaptor<GetPresignedObjectUrlArgs> captor = ArgumentCaptor.forClass(GetPresignedObjectUrlArgs.class);
        verify(minioClient).getPresignedObjectUrl(captor.capture());
        assertEquals(bucketName, captor.getValue().bucket());
        assertEquals(filePath, captor.getValue().object());
    }

    @Test
    void testGenerateDownloadPreSignedUrl() throws Exception {
        when(minioClient.getPresignedObjectUrl(any(GetPresignedObjectUrlArgs.class)))
                .thenReturn("http://example.com/download-url");
        String downloadUrl = storageService.generateDownloadPreSignedUrl(filePath);

        assertNotNull(downloadUrl);
        assertEquals("http://example.com/download-url", downloadUrl);
        ArgumentCaptor<GetPresignedObjectUrlArgs> captor = ArgumentCaptor.forClass(GetPresignedObjectUrlArgs.class);
        verify(minioClient).getPresignedObjectUrl(captor.capture());
        assertEquals(bucketName, captor.getValue().bucket());
        assertEquals(filePath, captor.getValue().object());
    }

    @Test
    void testGetFileAsByte() throws Exception {
        byte[] expectedBytes = "test data".getBytes();

        when(minioClient.statObject(any(StatObjectArgs.class))).thenReturn(null);

        GetObjectResponse getObjectResponse = mock(GetObjectResponse.class);
        when(getObjectResponse.readAllBytes()).thenReturn(expectedBytes);

        when(minioClient.getObject(any(GetObjectArgs.class))).thenReturn(getObjectResponse);

        byte[] actualBytes = storageService.getFileAsByte(filePath);

        assertArrayEquals(expectedBytes, actualBytes);
    }

    @Test
    void testGetFileAsInputStream() throws Exception {

        when(minioClient.statObject(any(StatObjectArgs.class))).thenReturn(mock(StatObjectResponse.class));


        when(minioClient.getObject(any(GetObjectArgs.class)))
                .thenReturn(mock(GetObjectResponse.class));

        InputStream actualInputStream = storageService.getFileAsInputStream(filePath);
        assertNotNull(actualInputStream);
    }

    @Test
    void testObjectExistTrue() throws Exception {
        when(minioClient.statObject(any(StatObjectArgs.class))).thenReturn(null);

        boolean exists = storageService.objectExist(filePath);

        assertTrue(exists);
    }

    @Test
    void testObjectExistFalse() throws Exception {
        ErrorResponse errorResponse = mock(ErrorResponse.class);
        when(errorResponse.code()).thenReturn(StorageService.NO_SUCH_KEY);

        ErrorResponseException exception = mock(ErrorResponseException.class);
        when(exception.errorResponse()).thenReturn(errorResponse);

        doThrow(exception).when(minioClient).statObject(any(StatObjectArgs.class));

        boolean exists = storageService.objectExist(filePath);

        assertFalse(exists);
    }

    @Test
    void testGenerateUploadPreSignedUrlThrowsException() throws Exception {

        doThrow(new IOException("IO Error"))
                .when(minioClient).getPresignedObjectUrl(any(GetPresignedObjectUrlArgs.class));

        String uploadUrl = storageService.generateUploadPreSignedUrl(filePath);

        assertNull(uploadUrl);
    }

    @Test
    void testGenerateDownloadPreSignedUrlThrowsException() throws Exception {
        doThrow(new InvalidKeyException("Invalid key"))
                .when(minioClient).getPresignedObjectUrl(any(GetPresignedObjectUrlArgs.class));

        String downloadUrl = storageService.generateDownloadPreSignedUrl(filePath);

        assertNull(downloadUrl);
    }

    @Test
    void testGetFileAsByteThrowsException() throws Exception {
        when(minioClient.statObject(any(StatObjectArgs.class))).thenReturn(null);

        doThrow(new InsufficientDataException("Insufficient data"))
            .when(minioClient).getObject(any(GetObjectArgs.class));

        Exception exception = assertThrows(InsufficientDataException.class, () -> {
            storageService.getFileAsByte(filePath);
        });

        assertEquals("Insufficient data", exception.getMessage());
    }

    @Test
    void testGetFileAsInputStreamThrowsException() throws Exception {
        when(minioClient.statObject(any(StatObjectArgs.class)))
            .thenReturn(mock(StatObjectResponse.class));

        doThrow(new NoSuchAlgorithmException("No such algorithm")).when(minioClient)
            .getObject(any(GetObjectArgs.class));

        Exception exception = assertThrows(NoSuchAlgorithmException.class, () -> {
            storageService.getFileAsInputStream(filePath);
        });

        assertEquals("No such algorithm", exception.getMessage());
    }

    @Test
    void testObjectExistThrowsUnexpectedException() throws Exception {
        doThrow(new RuntimeException("Unexpected error")).when(minioClient)
            .statObject(any(StatObjectArgs.class));

        boolean exists = storageService.objectExist(filePath);

        assertFalse(exists);
    }

}