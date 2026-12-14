package fr.tp.librairie.catalogue;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @NotNull
    private Client client;
    private LocalDateTime dateCommande;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut")
    private StatutCommande statut;

    @NotNull
    private BigDecimal total;

    @OneToMany(mappedBy =
            "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<LigneCommande> ligneCommandeSet = new HashSet<>();

}
