package id.zappy.common.service.imageproxy;

/**
 * The type Abstract image proxy service.
 */
public abstract class AbstractImageProxyService implements ImageProxyService {

    /**
     * Generate image proxy path string.
     *
     * @param filePath the file path
     * @param width    the width
     * @param height   the height
     * @param isSigned the is signed
     * @return the string
     */
    protected String generateImageProxyPath(
        String filePath, int width, int height, boolean isSigned) {
        StringBuilder urlBuilder = new StringBuilder();

        if (!isSigned) {
            urlBuilder.append("/unsigned");
        }

        appendResizePart(urlBuilder, width, height);
        appendFilePath(urlBuilder, filePath);

        return urlBuilder.toString();
    }

    private void appendResizePart(StringBuilder urlBuilder, int width, int height) {
        if (width > 0 && height > 0) {
            urlBuilder.append("/rs:fill:")
                      .append(width).append(":").append(height)
                      .append("/plain/s3://");
        } else {
            urlBuilder.append("/plain/s3://");
        }
    }

    private void appendFilePath(StringBuilder urlBuilder, String filePath) {
        urlBuilder.append(filePath);
    }
}
