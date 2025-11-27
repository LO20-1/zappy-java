package id.zappy.server.lite.validation;

import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

class LicensePlateValidatorTest {

    private LicensePlateValidator licensePlateValidator;
    private ConstraintValidatorContext constraintValidatorContext;

    @BeforeEach
    void setUp() {
        licensePlateValidator = new LicensePlateValidator();
        constraintValidatorContext = mock(ConstraintValidatorContext.class);
    }

    @Test
    void testValidLicensePlate() {
        assertTrue(licensePlateValidator.isValid("ABC1234", constraintValidatorContext),
                "Valid license plate should return true.");
        assertTrue(licensePlateValidator.isValid("A12B", constraintValidatorContext),
                "Valid short format license plate should return true.");
        assertTrue(licensePlateValidator.isValid("XYZ999X", constraintValidatorContext),
                "Valid license plate with both letters and numbers should return true.");
    }

    @Test
    void testInvalidLicensePlate() {
        assertFalse(licensePlateValidator.isValid("12345", constraintValidatorContext),
                "License plate with only numbers should return false.");
        assertFalse(licensePlateValidator.isValid("A12345B", constraintValidatorContext),
                "License plate with more digits than allowed should return false.");
        assertFalse(licensePlateValidator.isValid("1234ABCD", constraintValidatorContext),
                "License plate with too many characters should return false.");
        assertFalse(licensePlateValidator.isValid("!!!", constraintValidatorContext),
                "Invalid characters should return false.");
    }

    @Test
    void testNullLicensePlate() {
        // Test behavior for null or empty string should be valid as per current logic
        assertTrue(licensePlateValidator.isValid(null, constraintValidatorContext),
                "Null license plate should be valid.");
    }

    @Test
    void testEmptyLicensePlate() {
        assertTrue(licensePlateValidator.isValid("", constraintValidatorContext),
                "Empty license plate should be valid.");
    }
}