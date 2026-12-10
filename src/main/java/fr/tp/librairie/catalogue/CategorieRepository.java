package fr.tp.librairie.catalogue;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {

    Optional<Categorie> findByNom(String nom);

    @Query(value = "SELECT new fr.tp.librairie.catalogue.PrixMoyenCategorie(c, AVG(l.prix), count(l)) " +
            " from Categorie c, Livre l " +
            " join l.categorie sc " +
            " where c = :categorie AND (sc = c OR sc.parent = c) " +
            " group by c ")
    Optional<PrixMoyenCategorie> findPrixMoyenByCategorie(@Param("categorie") Categorie categorie);
}
