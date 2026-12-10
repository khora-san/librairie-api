package fr.tp.librairie.catalogue;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record PrixMoyenCategorie(Categorie categorie, BigDecimal prixMoyen, Long nombreDeLivres) {

    public PrixMoyenCategorie {
        Objects.requireNonNull(prixMoyen, "prixMoyen ne peut pas être null");
        prixMoyen = prixMoyen.setScale(2, RoundingMode.HALF_UP);
    }

    public PrixMoyenCategorie(Categorie categorie, Double prixMoyen, Long nombreDeLivres) {
        this(categorie, BigDecimal.valueOf(prixMoyen), nombreDeLivres);
    }
}
