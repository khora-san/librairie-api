package fr.tp.librairie.bonjour;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MessageServiceTest {

    @Test
    void bonjourDoitRenvoyerLeBonMessageEnFonctionDuNom() {
        String nom = "Bidule";
        String nom2 = "";
        MessageService messageService = new MessageService(new LibrairieProperties("La Librairie", 1, 1));

        assertEquals("Bonjour Bidule, bienvenue à La Librairie !", messageService.bonjour(nom).message());
        assertEquals("Bonjour visiteur, bienvenue à La Librairie !", messageService.bonjour(nom2).message());
    }
}