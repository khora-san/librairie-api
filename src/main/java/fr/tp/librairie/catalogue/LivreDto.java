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
        String categorie = livre.getCategorie() == null || livre.getCategorie().getNom().isBlank() ? null :
                livre.getCategorie().getNom();

        String auteur = livre.getAuteur() == null ? null :
                livre.getAuteur().getPrenom().isBlank() ?
                        livre.getAuteur().getNom() : livre.getAuteur().getPrenom() + " " + livre.getAuteur().getNom();

        return new LivreDto(livre.getId(), livre.getIsbn(), livre.getTitre(), livre.getPrix(), livre.getStock(),
                livre.getDatePublication(), auteur, categorie);
    }
}
