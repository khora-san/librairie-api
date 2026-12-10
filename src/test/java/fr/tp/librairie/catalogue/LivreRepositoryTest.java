package fr.tp.librairie.catalogue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class LivreRepositoryTest {

    private final double PRIX_MAX_PERMISSIF = 1000.00;
    private final LivreRepository livreRepository;

    @Autowired
    LivreRepositoryTest(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    // Helper
    private Page<Livre> pageSansFiltre(Pageable pageable) {
        return livreRepository.findLivresByTitreContainsIgnoreCaseAndPrixIsLessThanEqual("", BigDecimal.valueOf(PRIX_MAX_PERMISSIF), pageable);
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

    @Test
    void findLivresEnRuptureDeStockRenvoieUneListeDeLivresTrieeParOrdreAlphabetique() {
        List<Livre> livresEnRupture = livreRepository.findLivresEnRuptureDeStock();
        assertFalse(livresEnRupture.isEmpty());
        assertTrue(livresEnRupture.stream().allMatch(livre -> livre.getStock() == 0));

        List<String> titresRenvoyesParLaRequete = livresEnRupture.stream().map(Livre::getTitre).toList();
        List<String> titresDansLOrdreAttendu = titresRenvoyesParLaRequete.stream().sorted(String.CASE_INSENSITIVE_ORDER).toList();
        assertEquals(titresDansLOrdreAttendu, titresRenvoyesParLaRequete);
    }

    @Test
    void paginationRenvoieLeTotalDesLivresEtBonNombreDePages() {
        Page<Livre> pageTest = pageSansFiltre(PageRequest.of(0, 10));
        assertEquals(89, pageTest.getTotalElements());
        assertEquals(9, pageTest.getTotalPages());
    }

    @Test
    void paginationRenvoieLeBonNombreDeLivresDeDernierePage() {
        Pageable dernierePage = PageRequest.of(8, 10);
        Page<Livre> pageTest = pageSansFiltre(dernierePage);
        assertEquals(9, pageTest.getNumberOfElements());
    }

    @Test
    void paginationRenvoieLeBonNombreDeLivresDUnePage() {
        Pageable unePage = PageRequest.of(3, 10);
        Page<Livre> pageTest = pageSansFiltre(unePage);
        assertEquals(10, pageTest.getNumberOfElements());
    }

    @Test
    void paginationRenvoieLesLivresTriesParPrixDecroissant() {
        Pageable premierePage = PageRequest.of(0, 10, Sort.by("prix").descending());
        Page<Livre> pageTest = pageSansFiltre(premierePage);
        List<BigDecimal> prixRenvoyes = pageTest.stream().map(Livre::getPrix).toList();
        List<BigDecimal> prixAttendus = prixRenvoyes.stream().sorted(Comparator.reverseOrder()).toList();
        assertEquals(prixAttendus, prixRenvoyes);

        BigDecimal prixMax = livreRepository.findAll().stream().map(Livre::getPrix).max(Comparator.naturalOrder()).orElseThrow();
        assertEquals(prixMax, pageTest.getContent().getFirst().getPrix());
    }

    @Test
    void paginationFiltreParTitreEtPrixMax() {
        Pageable pagination = PageRequest.of(0, 10);
        Page<Livre> pageFiltree = livreRepository.findLivresByTitreContainsIgnoreCaseAndPrixIsLessThanEqual("DUNE", BigDecimal.valueOf(20.00), pagination);
        // 2 livres sur 3 "%dune%", un exclu par prix
        assertEquals(2, pageFiltree.getNumberOfElements());


    }
}

/*

TITRE  	PRIX
Dune	7.13
Le Messie de Dune	19.47
Les Enfants de Dune	24.69
 */