package fr.tp.librairie.catalogue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LivreJdbcDaoTest {

    @Autowired
    private LivreJdbcDao livreJdbcDao;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void compterLesLivres() {
        assertEquals(89, livreJdbcDao.compter());
    }

    @Test
    void lesPLusChersRenvoieUneListeDeNLivres() {
        assertEquals(3, livreJdbcDao.lesPLusChers(3).size());
    }

    @Test
    void trouverUnLivreParSonId() {
        assertEquals("Mort sur le Nil", livreJdbcDao.trouver(11).orElseThrow().titre());
    }

    @Test
    void modifierPrixModifieCorrectementEtRenvoieLeNombreDEntreesModifiees() {
        assertEquals(1, livreJdbcDao.modifierPrix(11, new BigDecimal("45")));
        assertEquals(new BigDecimal("45.00"), livreJdbcDao.trouver(11).orElseThrow().prix());
    }

    @Test
    void modifierPrixRenvoieZeroSiIdNExistePas() {
        assertEquals(0, livreJdbcDao.modifierPrix(9999, new BigDecimal("45")));
    }
}