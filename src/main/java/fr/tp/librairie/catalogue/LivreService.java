package fr.tp.librairie.catalogue;

import fr.tp.librairie.commun.RessourceIntrouvableException;
import org.springframework.transaction.annotation.Transactional;


@Transactional(readOnly = true)
public class LivreService {

    private final LivreRepository livreRepository;

    public LivreService(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    public LivreDto trouver(Long id) {
        return LivreDto.depuisLivre(livreRepository.findById(id).orElseThrow(() -> new RessourceIntrouvableException("Livre introuvable")));
    }


}
