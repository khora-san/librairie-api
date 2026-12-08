package fr.tp.librairie.bonjour;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class MessageServiceSpringTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getMessageDevraitRenvoyerUnMessageEnPrenantLeParamNom() throws Exception {

        // Appels HTTP simulés + verification statut et contenu de la réponse
        this.mockMvc.perform(get("/api/bonjour?nom=Jeremie"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$['message']").value("Bonjour Jeremie, bienvenue à La Librairie !"));

        this.mockMvc.perform(get("/api/bonjour"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$['message']").value("Bonjour visiteur, bienvenue à La Librairie !"));

        this.mockMvc.perform(get("/api/bonjour?nom="))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$['message']").value("Bonjour visiteur, bienvenue à La Librairie !"));
    }
}

