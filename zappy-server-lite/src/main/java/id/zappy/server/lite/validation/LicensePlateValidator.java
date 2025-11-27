package id.zappy.server.lite.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.regex.Pattern;

/**
 * The type License plate validator.
 */
public class LicensePlateValidator implements ConstraintValidator<LicensePlate, String> {

    // Define the regex pattern for license plate format
    private static final String LICENSE_PLATE_PATTERN = "^([a-zA-Z]{1,3})(\\d{1,4})([a-zA-Z]{0,3})$";
    private static final Pattern pattern = Pattern.compile(LICENSE_PLATE_PATTERN);

    @Override
    public boolean isValid(String licensePlate, ConstraintValidatorContext context) {
        if (licensePlate == null || licensePlate.isEmpty()) {
            return true; // or true if null should be considered valid
        }
        // Validate license plate against the pattern
        return pattern.matcher(licensePlate).matches();
    }

}
