package id.zappy.common.service.imageproxy;

/**
 * The interface Image proxy service.
 */
public interface ImageProxyService {

    /**
     * Generate image proxy url string.
     *
     * @param filePath the file path
     * @param width    the width
     * @param height   the height
     * @return the string
     */
    String generateImageProxyUrl(String filePath, int width, int height);


    /**
     * Generate image proxy url string.
     *
     * @param filePath the file path
     * @return the string
     */
    String generateImageProxyUrl(String filePath);

}
