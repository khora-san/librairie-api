package fr.tp.librairie.catalogue;

import org.springframework.data.jpa.repository.JpaRepository;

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
}
