package fr.tp.librairie.catalogue;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface LivreRepository extends JpaRepository<Livre, Long> {

    List<Livre> findLivresByTitreContainsIgnoreCase(String titre);

    List<Livre> findLivresByPrixIsBetweenOrderByPrixDesc(BigDecimal prixMin, BigDecimal prixMax);

    List<Livre> findLivresByAuteur_Nom(String auteurNom);

    int countByCategorie_Nom(String categorieNom);

    Optional<Livre> findLivreByIsbn(String isbn);

    Boolean existsLivreByIsbn(String isbn);

    @Query(value = "SELECT * FROM Livre l WHERE l.stock = 0 ORDER BY lower(l.titre)",
            nativeQuery = true)
    List<Livre> findLivresEnRuptureDeStock();

    @EntityGraph(attributePaths = "auteur")
    Page<Livre> findLivresByTitreContainsIgnoreCaseAndPrixIsLessThanEqual(String titre, BigDecimal prix, Pageable pageable);

    @Query(value = "SELECT l from Livre l join fetch l.auteur a")
    List<Livre> findTousLesLivresAvecLeurAuteur();
}