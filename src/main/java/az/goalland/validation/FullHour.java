package az.goalland.validation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = FullHourValidator.class)
public @interface FullHour {
    String message() default "The time must be on the hour (e.g., 14:00)";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
