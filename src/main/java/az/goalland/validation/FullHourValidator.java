package az.goalland.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class FullHourValidator implements ConstraintValidator<FullHour, LocalTime> {
    @Override
    public boolean isValid(LocalTime value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }
        return value.equals(value.truncatedTo(ChronoUnit.HOURS));
    }
}