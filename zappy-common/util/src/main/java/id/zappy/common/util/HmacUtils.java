package id.zappy.common.util;

import jakarta.xml.bind.DatatypeConverter;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;


/**
 * The type Hmac utils.
 */
public class HmacUtils {

    private HmacUtils() {
        throw new IllegalStateException("Utility class");
    }

    private static final String HMAC_SHA256_ALGORITHM = "HmacSHA256";

    /**
     * Generate signature string.
     *
     * @param salt   the salt
     * @param data   the data
     * @param secret the secret
     * @return the string
     * @throws NoSuchAlgorithmException the no such algorithm exception
     * @throws InvalidKeyException      the invalid key exception
     * @throws IllegalArgumentException the illegal argument exception
     */
    public static String generateSignature(String salt, String data, String secret)
            throws NoSuchAlgorithmException, InvalidKeyException, IllegalArgumentException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(hexToBytes(secret), HMAC_SHA256_ALGORITHM);
        Mac mac = Mac.getInstance(HMAC_SHA256_ALGORITHM);
        mac.init(secretKeySpec);
        mac.update(hexToBytes(salt));
        mac.update(data.getBytes(StandardCharsets.UTF_8));

        byte[] rawHmac = mac.doFinal();
        return Base64.getUrlEncoder().withoutPadding().encodeToString(rawHmac);
    }

    private static byte[] hexToBytes(String hex) throws IllegalArgumentException {
        return DatatypeConverter.parseHexBinary(hex);
    }

}
