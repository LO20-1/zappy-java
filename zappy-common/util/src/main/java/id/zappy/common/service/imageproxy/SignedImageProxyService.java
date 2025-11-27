package id.zappy.common.service.imageproxy;

import id.zappy.common.util.HmacUtils;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * The type Signed image proxy service.
 */
public class SignedImageProxyService extends AbstractImageProxyService {

    public static final Logger log = LoggerFactory.getLogger(SignedImageProxyService.class);

    private final String imgProxyUrl;
    private final String salt;
    private final String key;

    /**
     * Instantiates a new Signed image proxy service.
     *
     * @param imgProxyUrl the proxy URL
     * @param salt     the salt
     * @param key      the key
     */
    private SignedImageProxyService(String imgProxyUrl, String salt, String key) {
        this.imgProxyUrl = imgProxyUrl;
        this.salt = salt;
        this.key = key;
    }

    @Override
    public String generateImageProxyUrl(String filePath, int width, int height) {
        if (Objects.isNull(filePath)) {
            return null;
        }

        String path = this.generateImageProxyPath(filePath, width, height, true);
        StringBuilder url = new StringBuilder(imgProxyUrl);

        try {
            String signature = HmacUtils.generateSignature(salt, path, key);
            url.append("/").append(signature).append(path);
            return url.toString();
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            log.error("Error generating signature for image proxy URL", e);
        } catch (IllegalArgumentException e) {
            log.error("Error invalid salt or key for image proxy", e);
        }

        return null;
    }

    @Override
    public String generateImageProxyUrl(String filePath) {
        return this.generateImageProxyUrl(filePath, 0, 0);
    }

    /**
     * Builder class for SignedImageProxyService.
     */
    public static class Builder {
        private String url;
        private String salt;
        private String key;

        public Builder withProxyUrl(String url) {
            this.url = url;
            return this;
        }

        public Builder withSalt(String salt) {
            this.salt = salt;
            return this;
        }

        public Builder withKey(String key) {
            this.key = key;
            return this;
        }

        /**
         * Builds the SignedImageProxyService instance with the configuration set.
         *
         * @return the SignedImageProxyService instance
         */
        public SignedImageProxyService build() {
            Objects.requireNonNull(url, "url must not be null");
            Objects.requireNonNull(salt, "salt must not be null");
            Objects.requireNonNull(key, "key must not be null");
            return new SignedImageProxyService(url, salt, key);
        }
    }
}
