package id.zappy.common.service.imageproxy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
class UnsignedImageProxyServiceTest {


    private UnsignedImageProxyService unsignedImageProxyService;

    private static final String IMAGE_PROXY_URL = "http://imageproxy.com";
    private static final String VALID_FILE_PATH = "images/sample.png";
    private static final String EXPECTED_PATH =
        "/unsigned/rs:fill:300:400/plain/s3://images/sample.png";

    @BeforeEach
    void setUp() {
        unsignedImageProxyService = new UnsignedImageProxyService(IMAGE_PROXY_URL);
    }

    @Test
    void testGenerateImageProxyUrl_WithValidData_ShouldReturnUnsignedUrl() {
        // Execute the method
        String result = unsignedImageProxyService.generateImageProxyUrl(VALID_FILE_PATH, 300, 400);

        // Verify the result
        assertNotNull(result);
        assertEquals(IMAGE_PROXY_URL + EXPECTED_PATH, result);
    }

    @Test
    void testGenerateImageProxyUrl_OverloadMethod_ShouldGeneratePlainUrl() {
        // Execute the overloaded method without width and height
        String result = unsignedImageProxyService.generateImageProxyUrl(VALID_FILE_PATH);

        // Verify the result
        assertNotNull(result);
        assertEquals(IMAGE_PROXY_URL + "/unsigned/plain/s3://images/sample.png", result);
    }

    @Test
    void testGenerateImageProxyUrl_WithNullFilePath_ShouldReturnNull() {
        // Test null input for file path
        String result = unsignedImageProxyService.generateImageProxyUrl(null, 300, 400);

        // Verify the result
        assertNull(result);
    }

    @Test
    void testGenerateImageProxyUrl_WithNoWidthOrHeight_ShouldGeneratePlainUrl() {
        // Mock the behavior to check no resizing is applied
        String result = unsignedImageProxyService.generateImageProxyUrl(VALID_FILE_PATH, 0, 0);

        // Verify the result
        assertNotNull(result);
        assertEquals(IMAGE_PROXY_URL + "/unsigned/plain/s3://images/sample.png", result);
    }
}