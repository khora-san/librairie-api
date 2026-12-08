package fr.tp.librairie;

import fr.tp.librairie.bonjour.LibrairieProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Profile;

@Profile("dev")
@SpringBootApplication
@EnableConfigurationProperties(LibrairieProperties.class)
public class LibrairieApiApplication {

    static void main(String[] args) {
        SpringApplication.run(LibrairieApiApplication.class, args);
    }

}
