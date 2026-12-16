package az.goalland.dto;

import az.goalland.validation.FullHour;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.time.LocalTime;

public record CreateReservationRequest(
        @NotBlank
        String customerName,

        @NotBlank
        @Pattern(regexp = "^[0-9+]+$")
        String customerPhone,

        @NotNull
        Long branchId,

        @NotNull
        Long fieldId,

        @NotNull
        LocalDate reservationDate,

        @NotNull
        @FullHour
        LocalTime reservationTime

) {
}
