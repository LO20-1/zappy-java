package id.zappy.server.lite.service;

import id.zappy.common.service.imageproxy.ImageProxyService;
import id.zappy.server.lite.constant.LicensePlateConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * The type Image url service.
 */
@Component
@RequiredArgsConstructor
public class ImageUrlService {

    private final ImageProxyService imageProxyService;

    /**
     * Generate vehicle image url string.
     *
     * @param url the url
     * @return the string
     */
    public String generateVehicleImageUrl(String url) {
        return imageProxyService.generateImageProxyUrl(url,
            LicensePlateConstants.VEHICLE_IMAGE_WIDTH,
            LicensePlateConstants.VEHICLE_IMAGE_HEIGHT);
    }

    /**
     * Generate full frame image url string.
     *
     * @param url the url
     * @return the string
     */
    public String generateFullFrameImageUrl(String url) {
        return imageProxyService.generateImageProxyUrl(url,
            LicensePlateConstants.FULL_FRAME_WIDTH,
            LicensePlateConstants.FULL_FRAME_HEIGHT);
    }

    /**
     * Generate license plate image url string.
     *
     * @param url the url
     * @return the string
     */
    public String generateLicensePlateImageUrl(String url) {
        return imageProxyService.generateImageProxyUrl(url,
            LicensePlateConstants.LICENSE_PLATE_IMAGE_WIDTH,
            LicensePlateConstants.LICENSE_PLATE_IMAGE_HEIGHT);
    }
}
