package fr.tp.librairie.catalogue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class LivreRepositoryTest {

    private final LivreRepository livreRepository;

    @Autowired
    LivreRepositoryTest(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    @Test
    void findLivresByTitreContainsIgnoreCase() {
        assertEquals(3, livreRepository.findLivresByTitreContainsIgnoreCase("dune").size());
    }

    @Test
    void findLivresByPrixIsBetweenOrderByPrixDesc() {
        assertEquals(3, livreRepository.findLivresByPrixIsBetweenOrderByPrixDesc(new BigDecimal("60.00"), new BigDecimal("70.00")).size());
    }

    @Test
    void findLivresByAuteur_Nom() {
        assertEquals(3, livreRepository.findLivresByAuteur_Nom("Herbert").size());
    }

    @Test
    void countByCategorie_Nom() {
        assertEquals(6, livreRepository.countByCategorie_Nom("Manga"));
    }

    @Test
    void findLivreByIsbn() {
        assertEquals("One Piece - Tome 1", livreRepository.findLivreByIsbn("9787498941343").orElseThrow().getTitre());
        assertTrue(livreRepository.findLivreByIsbn("1112223334445").isEmpty());
    }

    @Test
    void existsLivreByIsbn() {
        assertTrue(livreRepository.existsLivreByIsbn("9786808760385"));
        assertFalse(livreRepository.existsLivreByIsbn("1122334455667"));
    }
}