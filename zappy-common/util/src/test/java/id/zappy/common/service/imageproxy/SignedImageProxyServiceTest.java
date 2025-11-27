package id.zappy.common.service.imageproxy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;
import id.zappy.common.util.HmacUtils;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
class SignedImageProxyServiceTest {

    private SignedImageProxyService signedImageProxyService;

    private static final String VALID_FILE_PATH = "images/sample.png";
    private static final String IMAGE_PROXY_URL = "http://imageproxy.com";
    private static final String SALT = "randomSalt";
    private static final String KEY = "randomKey";
    private static final String SIGNATURE = "testSignature";

    @BeforeEach
    void setUp() {
        signedImageProxyService = new SignedImageProxyService.Builder()
            .withProxyUrl(IMAGE_PROXY_URL)
            .withKey(KEY)
            .withSalt(SALT)
            .build();
    }

    @Test
    void testGenerateImageProxyUrl_WithValidData_ShouldReturnSignedUrl()
            throws NoSuchAlgorithmException, InvalidKeyException {
        // Mock HmacUtils to return a pre-generated signature
        final MockedStatic<HmacUtils> mocked = mockStatic(HmacUtils.class);
        when(HmacUtils.generateSignature(
                SALT, "/rs:fill:300:400/plain/s3://images/sample.png", KEY))
                .thenReturn(SIGNATURE);

        // Execute the method
        String result = signedImageProxyService.generateImageProxyUrl(VALID_FILE_PATH, 300, 400);

        // Verify the result
        assertNotNull(result);
        assertEquals("http://imageproxy.com/testSignature/rs:fill:300:400/plain/s3://images/sample.png",
                result);
        mocked.close();
    }

    @Test
    void testGenerateImageProxyUrl_OverloadMethod_ShouldGeneratePlainUrl()
        throws NoSuchAlgorithmException, InvalidKeyException {
        // Mock HmacUtils to return a pre-generated signature
        final MockedStatic<HmacUtils> mocked = mockStatic(HmacUtils.class);
        when(HmacUtils.generateSignature(
            SALT, "/plain/s3://images/sample.png", KEY))
            .thenReturn(SIGNATURE);

        // Execute the overloaded method without width and height
        String result = signedImageProxyService.generateImageProxyUrl(VALID_FILE_PATH);

        // Verify the result
        assertNotNull(result);
        assertEquals("http://imageproxy.com/testSignature/plain/s3://images/sample.png", result);
        mocked.close();
    }

    @Test
    void testGenerateImageProxyUrl_WithNullFilePath_ShouldReturnNull() {
        // Test null input for file path
        String result = signedImageProxyService.generateImageProxyUrl(null, 300, 400);

        // Verify the result
        assertNull(result);
    }

    @Test
    void testGenerateImageProxyUrl_WithInvalidKey_ShouldThrowServiceException()
        throws NoSuchAlgorithmException, InvalidKeyException {
        // Mock HmacUtils to throw an InvalidKeyException
        MockedStatic<HmacUtils> mocked = mockStatic(HmacUtils.class);
        when(HmacUtils.generateSignature(
            SALT, "/rs:fill:300:400/plain/s3://images/sample.png", KEY))
                .thenThrow(new InvalidKeyException("Invalid key"));

        // Verify exception is thrown
        String url = signedImageProxyService.generateImageProxyUrl(VALID_FILE_PATH, 300, 400);
        assertNull(url);
        mocked.close();
    }

    @Test
    void testGenerateImageProxyUrl_WithNoWidthOrHeight_ShouldGeneratePlainUrl()
        throws NoSuchAlgorithmException, InvalidKeyException {
        // Mock HmacUtils to return a pre-generated signature
        final MockedStatic<HmacUtils> mocked = mockStatic(HmacUtils.class);
        when(HmacUtils.generateSignature(
            SALT, "/plain/s3://images/sample.png", KEY))
                .thenReturn(SIGNATURE);

        // Execute the method with 0 width and height
        String result = signedImageProxyService.generateImageProxyUrl(VALID_FILE_PATH, 0, 0);

        // Verify the result
        assertNotNull(result);
        assertEquals("http://imageproxy.com/testSignature/plain/s3://images/sample.png", result);
        mocked.close();
    }
}