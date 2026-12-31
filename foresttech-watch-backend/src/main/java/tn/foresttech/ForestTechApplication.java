package tn.foresttech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ForestTechApplication {
    public static void main(String[] args) {
        SpringApplication.run(ForestTechApplication.class, args);
    }
}
