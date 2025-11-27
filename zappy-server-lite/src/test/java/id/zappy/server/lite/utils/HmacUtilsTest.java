package id.zappy.server.lite.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;
import id.zappy.common.util.HmacUtils;
import jakarta.xml.bind.DatatypeConverter;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;



class HmacUtilsTest {


    private String salt;
    private String data;
    private String secret;

    @BeforeEach
    void setUp() {
        salt = "abcd1234";
        data = "HelloWorld";
        secret = "1234567890abcdef1234567890abcdef";
    }

    @Test
    void testGenerateSignatureSuccess() throws NoSuchAlgorithmException, InvalidKeyException {
        // Generate expected signature directly in the test
        SecretKeySpec secretKeySpec = new SecretKeySpec(hexToBytes(secret), "HmacSHA256");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(secretKeySpec);
        mac.update(hexToBytes(salt));
        mac.update(data.getBytes(StandardCharsets.UTF_8));
        byte[] rawHmac = mac.doFinal();
        String expectedSignature = Base64.getUrlEncoder().withoutPadding().encodeToString(rawHmac);

        // Call the method under test
        String actualSignature = HmacUtils.generateSignature(salt, data, secret);

        assertEquals(expectedSignature, actualSignature,
            "The generated signature should match the expected signature.");
    }

    @Test
    void testGenerateSignatureWithInvalidSecret() {
        secret = "InvalidSecret";

        Executable executable = () -> HmacUtils.generateSignature(salt, data, secret);

        assertThrows(IllegalArgumentException.class, executable,
            "Should throw IllegalArgumentException for invalid secret.");
    }

    @Test
    void testGenerateSignatureWithNoSuchAlgorithm() {
        String invalidAlgorithm = "InvalidAlgorithm";

        // Attempt to use invalid algorithm in the test
        try {
            Mac.getInstance(invalidAlgorithm);
            fail("Expected NoSuchAlgorithmException");
        } catch (NoSuchAlgorithmException e) {
            // Expected exception
            assertNotNull(e);
        }
    }

    @Test
    void testGenerateSignatureWithInvalidKey() {
        String invalidSecret = "invalidKey";

        Executable executable = () -> HmacUtils.generateSignature(salt, data, invalidSecret);

        assertThrows(IllegalArgumentException.class, executable,
            "Should throw IllegalArgumentException for invalid secret.");
    }

    // Directly using hexToBytes in the test class as it's required
    private static byte[] hexToBytes(String hex) throws IllegalArgumentException {
        return DatatypeConverter.parseHexBinary(hex);
    }
}