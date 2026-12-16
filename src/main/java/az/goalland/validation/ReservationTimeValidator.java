package az.goalland.validation;

import az.goalland.config.BusinessHoursProperties;
import az.goalland.exception.ErrorCode;
import az.goalland.exception.OutsideOperatingHoursException;
import az.goalland.exception.PastDateOrTimeException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Shared date/time rules for reservations: working hours and not in the past.
 */
@Component
@RequiredArgsConstructor
public class ReservationTimeValidator {

    private final BusinessHoursProperties businessHoursProperties;
    private final Clock clock;

    public void validate(LocalDate date, LocalTime time) {
        if (time.isBefore(businessHoursProperties.opening()) || time.isAfter(businessHoursProperties.closing())) {
            throw new OutsideOperatingHoursException(ErrorCode.OUTSIDE_OPERATING_HOURS);
        }

        if (LocalDateTime.of(date, time).isBefore(LocalDateTime.now(clock))) {
            throw new PastDateOrTimeException(ErrorCode.PAST_DATE_OR_TIME);
        }
    }
}
