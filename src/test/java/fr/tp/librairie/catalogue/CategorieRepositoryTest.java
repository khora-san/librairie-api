package fr.tp.librairie.catalogue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CategorieRepositoryTest {

    private final CategorieRepository categorieRepository;

    @Autowired
    CategorieRepositoryTest(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    private Categorie categorie(String nom) {
        return categorieRepository.findByNom(nom).orElseThrow();
    }

    @Test
    void findByNomRenvoieUneCategorieSiElleExiste() {
        assertEquals("Thriller", categorieRepository.findByNom("Thriller").orElseThrow().getNom());
    }

    @Test
    void findByNomRenvoieUnOptionalVideSiCategorieInexistante() {
        assertTrue(categorieRepository.findByNom("Categorie_qui_n_existe_pas").isEmpty());
    }

    @Test
    void prixMoyenDUneCategorieExistanteRenvoieLesBonnesValeurs() {
        PrixMoyenCategorie resultat = categorieRepository.findPrixMoyenByCategorie(categorie("Manga")).orElseThrow();
        assertEquals(6, resultat.nombreDeLivres());
        assertEquals(BigDecimal.valueOf(10.18), resultat.prixMoyen());
    }

    @Test
    void prixMoyenDUneCategorieVideRenvoieUnOptionalVide() {
        Categorie vide = categorieRepository.save(new Categorie("categorie_vide"));
        assertTrue(categorieRepository.findPrixMoyenByCategorie(vide).isEmpty());
    }

    @Test
    void prixMoyenDUneCategorieParenteNeRenvoiePasRien() {
        assertFalse(categorieRepository.findPrixMoyenByCategorie(categorie("Informatique")).isEmpty());
    }

    @Test
    void prixMoyenDUneCategorieParenteRenvoieLesBonnesValeursDeTousSesEnfants() {
        PrixMoyenCategorie resultat = categorieRepository.findPrixMoyenByCategorie(categorie("Littérature")).orElseThrow();
        assertEquals(23, resultat.nombreDeLivres());
        assertEquals(BigDecimal.valueOf(15.29), resultat.prixMoyen());
    }

    @Test
    void prixMoyenEstArrondiADeuxDecimalesAuPlusProche() {
        PrixMoyenCategorie resultat = categorieRepository.findPrixMoyenByCategorie(categorie("Bases de données")).orElseThrow();
        assertEquals(BigDecimal.valueOf(45.89), resultat.prixMoyen());
    }
}