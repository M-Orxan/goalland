package az.goalland;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class GoalLandApplication {

    public static void main(String[] args) {
        SpringApplication.run(GoalLandApplication.class, args);
    }
}
