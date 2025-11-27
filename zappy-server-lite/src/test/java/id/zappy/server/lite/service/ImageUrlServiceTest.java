package id.zappy.server.lite.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import id.zappy.common.service.imageproxy.ImageProxyService;
import id.zappy.server.lite.constant.LicensePlateConstants;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;



@ExtendWith(MockitoExtension.class)
class ImageUrlServiceTest {

    @Mock
    private ImageProxyService imageProxyService;

    @InjectMocks
    private ImageUrlService imageUrlService;

    private final String testUrl = "http://example.com/image.jpg";

    @Test
    void testGenerateVehicleImageUrl() {
        String expectedUrl = "http://proxy.example.com/vehicle_image.jpg";

        // Mock the behavior of imageProxyService
        when(imageProxyService.generateImageProxyUrl(
            testUrl, LicensePlateConstants.VEHICLE_IMAGE_WIDTH,
            LicensePlateConstants.VEHICLE_IMAGE_HEIGHT))
                .thenReturn(expectedUrl);

        // Test the method
        String result = imageUrlService.generateVehicleImageUrl(testUrl);

        // Verify the method was called with expected parameters
        verify(imageProxyService).generateImageProxyUrl(
            testUrl, LicensePlateConstants.VEHICLE_IMAGE_WIDTH,
            LicensePlateConstants.VEHICLE_IMAGE_HEIGHT);

        // Assert the result
        assertEquals(expectedUrl, result);
    }

    @Test
    void testGenerateFullFrameImageUrl() {
        String expectedUrl = "http://proxy.example.com/full_frame_image.jpg";

        // Mock the behavior of imageProxyService
        when(imageProxyService.generateImageProxyUrl(
            testUrl, LicensePlateConstants.FULL_FRAME_WIDTH,
            LicensePlateConstants.FULL_FRAME_HEIGHT))
                .thenReturn(expectedUrl);

        // Test the method
        String result = imageUrlService.generateFullFrameImageUrl(testUrl);

        // Verify the method was called with expected parameters
        verify(imageProxyService).generateImageProxyUrl(
            testUrl, LicensePlateConstants.FULL_FRAME_WIDTH,
            LicensePlateConstants.FULL_FRAME_HEIGHT);

        // Assert the result
        assertEquals(expectedUrl, result);
    }

    @Test
    void testGenerateLicensePlateImageUrl() {
        String expectedUrl = "http://proxy.example.com/license_plate_image.jpg";

        // Mock the behavior of imageProxyService
        when(imageProxyService.generateImageProxyUrl(
            testUrl, LicensePlateConstants.LICENSE_PLATE_IMAGE_WIDTH,
            LicensePlateConstants.LICENSE_PLATE_IMAGE_HEIGHT))
                .thenReturn(expectedUrl);

        // Test the method
        String result = imageUrlService.generateLicensePlateImageUrl(testUrl);

        // Verify the method was called with expected parameters
        verify(imageProxyService).generateImageProxyUrl(
            testUrl, LicensePlateConstants.LICENSE_PLATE_IMAGE_WIDTH,
            LicensePlateConstants.LICENSE_PLATE_IMAGE_HEIGHT);

        // Assert the result
        assertEquals(expectedUrl, result);
    }
}