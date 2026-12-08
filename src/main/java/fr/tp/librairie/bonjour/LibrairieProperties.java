package fr.tp.librairie.bonjour;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@ConfigurationPropertiesScan
@ConfigurationProperties(prefix = "librairie")
public record LibrairieProperties(String nom, double seuilRemise, double tauxRemise) {
}

