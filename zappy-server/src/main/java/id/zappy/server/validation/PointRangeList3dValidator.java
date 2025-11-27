package id.zappy.server.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;


/**
 * Validator class for the {@link ValidPointRange} annotation.
 * This class checks if all points (represented as Double values in nested lists)
 * are within the valid range of 0 to 1.
 */
public class PointRangeList3dValidator implements
    ConstraintValidator<ValidPointRange, List<List<List<Double>>>> {

    /**
     * Initializes the validator for the {@link ValidPointRange} annotation.
     * This method can be used to retrieve any attributes from the annotation if needed.
     */
    @Override
    public void initialize(ValidPointRange constraintAnnotation) {
        // No initialization necessary in this case
    }

    /**
     * Validates that all points in the provided nested list are within the valid range of 0 to 1.
     *
     * @param points The 3D list of Double values (representing points) to validate.
     * @param context Provides contextual data and operations for the validation process.
     * @return {@code true} if all points are between 0 and 1, {@code false} otherwise.
     */
    @Override
    public boolean isValid(List<List<List<Double>>> points, ConstraintValidatorContext context) {
        if (points == null) {
            // Null values are considered valid, but this can be changed based on requirements.
            return true;
        }

        // Iterate over the list of points to ensure each value is between 0 and 1
        for (List<List<Double>> outerList : points) {
            for (List<Double> innerList : outerList) {
                for (Double point : innerList) {
                    if (point == null || point < 0 || point > 1) {
                        return false; // Invalid if any point is out of range
                    }
                }
            }
        }
        return true;
    }
}