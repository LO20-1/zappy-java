package id.zappy.server.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * Custom annotation to validate that all points in a nested list are within a range of 0 to 1.
 * This annotation is used on fields that represent lists of coordinates (points).
 * It uses the {@link PointRangeList3dValidator} {@link PointRangeList2dValidator} class
 * to perform the actual validation.
 */
@Constraint(validatedBy = {
    PointRangeList3dValidator.class,
    PointRangeList2dValidator.class,
})
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidPointRange {

    /**
     * Error message that will be shown when validation fails.
     *
     * @return the default error message
     */
    String message() default "Point values must be between 0 and 1";

    /**
     * Groups of constraints that can be applied together.
     * Typically used for grouping related constraints.
     *
     * @return an array of groups
     */
    Class<?>[] groups() default {};

    /**
     * Payload that can be attached to the annotation, providing additional information
     * about the validation, typically used for severity or other metadata.
     *
     * @return an array of payload classes
     */
    Class<? extends Payload>[] payload() default {};
}