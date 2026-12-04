package tg.enpck.textsplit_demo;

import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DatabaseCheckController {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseCheckController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/api/database-check")
    public Map<String, String> databaseCheck() {
        String database = jdbcTemplate.queryForObject(
                "SELECT current_database()", String.class);
        String user = jdbcTemplate.queryForObject(
                "SELECT current_user", String.class);
        return Map.of(
                "status", "connected",
                "database", database,
                "user", user
        );
    }
}