package fr.tp.librairie.catalogue;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public class LivreJdbcDao {

    private final JdbcTemplate jdbcTemplate;
    private static final String sql = "SELECT *, CONCAT(prenom, ' ', nom) as auteur " +
            "FROM livre INNER JOIN auteur ON livre.auteur_id = auteur.id ";

    public LivreJdbcDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int compter() {
        Integer resultat = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM livre", Integer.class);
        return (resultat == null ? 0 : resultat);
    }

    public List<LivreResume> lesPLusChers(int nombre) {
        return jdbcTemplate.query(
                sql + " ORDER by prix DESC LIMIT ?;",
                (rs, rowNum) -> new LivreResume(rs.getLong("id"),
                        rs.getString("titre"),
                        rs.getString("auteur"),
                        rs.getBigDecimal("prix"),
                        rs.getInt("stock")),
                nombre
        );
    }

    public Optional<LivreResume> trouver(long id) {
        return Optional.ofNullable(jdbcTemplate.queryForObject(
                sql + "WHERE livre.id = ?;",
                (rs, rowNum) -> new LivreResume(rs.getLong("id"),
                        rs.getString("titre"),
                        rs.getString("auteur"),
                        rs.getBigDecimal("prix"),
                        rs.getInt("stock")),
                id
        ));
    }

    public int modifierPrix(long id, BigDecimal prix) {
        String requeteModif = "UPDATE livre SET prix = ? WHERE id = ?";
        return jdbcTemplate.update(requeteModif, prix, id);
    }
}
