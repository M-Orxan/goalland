package az.goalland.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.validation.ValidationAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;

class BusinessHoursPropertiesTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(ValidationAutoConfiguration.class))
            .withUserConfiguration(TestConfig.class);

    @Test
    void bind_configuredHours_exposesOpeningAndClosingTimes() {
        contextRunner
                .withPropertyValues(
                        "goalland.business.opening-time=09:00",
                        "goalland.business.closing-time=23:00")
                .run(context -> {
                    assertThat(context).hasSingleBean(BusinessHoursProperties.class);
                    BusinessHoursProperties properties = context.getBean(BusinessHoursProperties.class);
                    assertThat(properties.opening()).isEqualTo(LocalTime.of(9, 0));
                    assertThat(properties.closing()).isEqualTo(LocalTime.of(23, 0));
                });
    }

    @Test
    void bind_blankOpeningTime_failsStartup() {
        contextRunner
                .withPropertyValues(
                        "goalland.business.opening-time=",
                        "goalland.business.closing-time=23:00")
                .run(context -> assertThat(context).hasFailed());
    }

    @Configuration
    @EnableConfigurationProperties(BusinessHoursProperties.class)
    static class TestConfig {
    }
}
