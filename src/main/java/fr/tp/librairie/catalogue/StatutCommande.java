package fr.tp.librairie.catalogue;

public enum StatutCommande {

    EN_ATTENTE("En attente"),
    EXPEDIEE("Expédiée"),
    LIVREE("Livrée"),
    ANNULEE("Annulée");

    public final String label;

    StatutCommande(String label) {
        this.label = label;
    }

    public boolean peutPasserA(StatutCommande suivant) {

        return switch (this.label) {
            case "En attente" -> suivant == EXPEDIEE || suivant == ANNULEE;
            case "Expédiée" -> suivant == LIVREE;
            default -> false;
        };
    }

    public boolean estTerminal() {
        return (this.label.equals("Livrée") || this.label.equals("Annulée"));
    }

}
