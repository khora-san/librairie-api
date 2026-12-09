package fr.tp.librairie.bonjour;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    private final LibrairieProperties librairieProperties;

    public MessageService(LibrairieProperties librairieProperties) {
        this.librairieProperties = librairieProperties;
    }

    public Reponse bonjour(String nom) {
        return new Reponse((StringUtils.isBlank(nom)) ?
                "Bonjour visiteur, bienvenue à " + librairieProperties.nom() + " !" :
                "Bonjour " + nom + ", bienvenue à " + librairieProperties.nom() + " !");
    }

}

