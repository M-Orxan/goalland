package az.goalland.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.time.LocalTime;

@Validated
@ConfigurationProperties(prefix = "goalland.business")
public record BusinessHoursProperties(
        @NotBlank String openingTime,
        @NotBlank String closingTime
) {
    public LocalTime opening() {
        return LocalTime.parse(openingTime);
    }

    public LocalTime closing() {
        return LocalTime.parse(closingTime);
    }
}
