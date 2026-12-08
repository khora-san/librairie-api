package fr.tp.librairie.bonjour;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BonjourController {

    private final MessageService messageService;

    // Injection par constructeur
    public BonjourController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/bonjour")
    public Reponse getMessage(@RequestParam(required = false) String nom) {
        return messageService.bonjour(nom);
    }
}
