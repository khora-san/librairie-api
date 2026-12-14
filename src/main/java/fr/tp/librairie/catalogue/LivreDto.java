package fr.tp.librairie.catalogue;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LivreDto(
        Long id,

        String isbn,

        String titre,

        BigDecimal prix,

        int stock,

        LocalDate datePublication,

        String auteur, //concaténer nom + prénom ?

        String categorie

) {
    public static LivreDto depuisLivre(Livre livre) {
        return new LivreDto(livre.getId(), livre.getIsbn(), livre.getTitre(), livre.getPrix(), livre.getStock(),
                livre.getDatePublication(), nomComplet(livre.getAuteur()), nomCategorie(livre.getCategorie()));
    }

    private static String nomComplet(Auteur auteur) {
        if (auteur == null) return null;
        return auteur.getPrenom() == null || auteur.getPrenom().isBlank() ?
                auteur.getNom().trim() :
                auteur.getPrenom().trim() + " " + auteur.getNom().trim();
    }

    private static String nomCategorie(Categorie categorie) {
        if (categorie == null) return null;
        return categorie.getNom() == null || categorie.getNom().isBlank() ?
                null :
                categorie.getNom().trim();
    }

}
