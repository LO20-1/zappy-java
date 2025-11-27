package id.zappy.common.service.imageproxy;

import java.util.Objects;


/**
 * The type Unsigned image proxy service.
 */
public class UnsignedImageProxyService extends AbstractImageProxyService {

    private final String url;

    /**
     * Instantiates a new Unsigned image proxy service.
     *
     * @param url the image proxy url
     */
    public UnsignedImageProxyService(String url) {
        this.url = url;
    }

    @Override
    public String generateImageProxyUrl(String filePath, int width, int height) {
        if (Objects.isNull(filePath)) {
            return null;
        }

        String path = this.generateImageProxyPath(filePath, width, height, false);
        return url + path;
    }

    @Override
    public String generateImageProxyUrl(String filePath) {
        return this.generateImageProxyUrl(filePath, 0, 0);
    }
}
