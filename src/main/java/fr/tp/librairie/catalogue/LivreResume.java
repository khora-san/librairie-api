package fr.tp.librairie.catalogue;

import java.math.BigDecimal;

public record LivreResume(long id, String titre, String auteur, BigDecimal prix, int stock) {
}
