package fr.tp.librairie.catalogue;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 13, max = 13, message = "L'isbn doit être d'exactement 13 caractères")
    private String isbn;

    @NotNull
    private String titre;

    @NotNull
    @Min(value = 0, message = "Le prix ne peut pas être négatif")
    private BigDecimal prix;

    @NotNull
    @Min(value = 0, message = "Le stock ne peut pas être négatif")
    private int stock;

    private LocalDate date_publication;

    @ManyToOne(fetch = FetchType.LAZY)
    @NotNull
    private Auteur auteur;

    @ManyToOne(fetch = FetchType.LAZY)
    private Categorie categorie;

    protected Livre() {
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
