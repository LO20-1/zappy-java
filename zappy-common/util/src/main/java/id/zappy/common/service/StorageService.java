package id.zappy.common.service;


import io.minio.GetObjectArgs;
import io.minio.GetObjectResponse;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.StatObjectArgs;
import io.minio.errors.ErrorResponseException;
import io.minio.errors.InsufficientDataException;
import io.minio.errors.InternalException;
import io.minio.errors.InvalidResponseException;
import io.minio.errors.ServerException;
import io.minio.errors.XmlParserException;
import io.minio.http.Method;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * The type Storage service.
 */
@Slf4j
@Service
public class StorageService {

    /**
     * The constant NO_SUCH_KEY minio client.
     */
    public static final String NO_SUCH_KEY = "NoSuchKey";
    private static final String FILE_NOT_EXIST = "File %s does not exist in bucket %s";

    private final MinioClient minioClient;
    private final String bucketName;

    /**
     * Instantiates a new Storage service.
     *
     * @param minioClient the minio client
     * @param bucketName      the bucket name
     */
    public StorageService(MinioClient minioClient, String bucketName) {
        this.minioClient = minioClient;
        this.bucketName = bucketName;
    }

    /**
     * Generate pre-signed object url string.
     *
     * @param filepath the filepath
     * @param method   the method
     * @return the string
     * @throws InvalidKeyException       the invalid key exception
     * @throws ErrorResponseException    the error response exception
     * @throws InsufficientDataException the insufficient data exception
     * @throws InternalException         the internal exception
     * @throws InvalidResponseException  the invalid response exception
     * @throws NoSuchAlgorithmException  the no such algorithm exception
     * @throws XmlParserException        the xml parser exception
     * @throws ServerException           the server exception
     * @throws IllegalArgumentException  the illegal argument exception
     * @throws IOException               the io exception
     */
    public String generatePreSignedObjectUrl(String filepath, Method method)
            throws InvalidKeyException,
            ErrorResponseException,
            InsufficientDataException,
            InternalException,
            InvalidResponseException,
            NoSuchAlgorithmException,
            XmlParserException,
            ServerException,
            IllegalArgumentException,
            IOException {
        return this.minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                        .method(method)
                        .bucket(this.bucketName)
                        .object(filepath)
                        .expiry(60 * 60 * 24)
                        .build());
    }

    /**
     * Generate upload pre-signed url string.
     *
     * @param filepath the filepath
     * @return the string
     */
    public String generateUploadPreSignedUrl(String filepath) {
        try {
            return this.generatePreSignedObjectUrl(filepath, Method.PUT);
        } catch (Exception e) {
            log.error("Error on generating filepath for upload", e);
        }

        return null;
    }

    /**
     * Generate download pre-signed url string.
     *
     * @param filepath the filepath
     * @return the string
     */
    public String generateDownloadPreSignedUrl(String filepath) {
        try {
            return this.generatePreSignedObjectUrl(filepath, Method.GET);
        } catch (Exception e) {
            log.error("Error on generating filepath for upload", e);
        }

        return null;
    }

    /**
     * Get file as byte byte [ ].
     *
     * @param filePath the file path
     * @return the byte [ ]
     * @throws ServerException           the server exception
     * @throws InsufficientDataException the insufficient data exception
     * @throws ErrorResponseException    the error response exception
     * @throws IOException               the io exception
     * @throws NoSuchAlgorithmException  the no such algorithm exception
     * @throws InvalidKeyException       the invalid key exception
     * @throws InvalidResponseException  the invalid response exception
     * @throws XmlParserException        the xml parser exception
     * @throws InternalException         the internal exception
     */
    public byte[] getFileAsByte(String filePath)
            throws ServerException, InsufficientDataException, ErrorResponseException,
            IOException, NoSuchAlgorithmException, InvalidKeyException,
            InvalidResponseException, XmlParserException,
            InternalException {
        if (!objectExist(filePath)) {
            throw new FileNotFoundException(
                String.format(FILE_NOT_EXIST, filePath, this.bucketName));
        }
        GetObjectResponse objectResponse = minioClient.getObject(GetObjectArgs.builder()
                .bucket(this.bucketName)
                .object(filePath)
                .build());
        return objectResponse.readAllBytes();
    }

    /**
     * Gets file as input stream.
     *
     * @param filePath the file path
     * @return the file as input stream
     * @throws ServerException           the server exception
     * @throws InsufficientDataException the insufficient data exception
     * @throws ErrorResponseException    the error response exception
     * @throws IOException               the io exception
     * @throws NoSuchAlgorithmException  the no such algorithm exception
     * @throws InvalidKeyException       the invalid key exception
     * @throws InvalidResponseException  the invalid response exception
     * @throws XmlParserException        the xml parser exception
     * @throws InternalException         the internal exception
     */
    public InputStream getFileAsInputStream(String filePath)
            throws ServerException, InsufficientDataException,
            ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException,
            InvalidResponseException, XmlParserException, InternalException {
        if (!objectExist(filePath)) {
            throw new FileNotFoundException(
                    String.format(FILE_NOT_EXIST, filePath, this.bucketName));
        }
        return minioClient.getObject(GetObjectArgs.builder()
                .bucket(this.bucketName)
                .object(filePath)
                .build());
    }

    /**
     * Object exists boolean.
     *
     * @param filePath the file path
     * @return the boolean
     */
    public boolean objectExist(String filePath) {
        try {
            minioClient.statObject(StatObjectArgs.builder()
                    .bucket(this.bucketName)
                    .object(filePath)
                    .build());
            return true;
        } catch (ErrorResponseException exception) {
            return !NO_SUCH_KEY.equals(exception.errorResponse().code());
        } catch (Exception e) {
            log.error("Error while getting object information from MinIO", e);
            return false;
        }
    }

}
