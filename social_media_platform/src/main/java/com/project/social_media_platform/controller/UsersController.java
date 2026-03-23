package com.project.social_media_platform.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UsersController {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public UsersController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public ResponseEntity<?> listSomeUsers() {
        try {
            // try common unquoted identifier first
            List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT username, email FROM Users LIMIT 10");
            return ResponseEntity.ok(rows);
        } catch (Exception e1) {
            try {
                // fallback to quoted table name (preserves case)
                List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT username, email FROM \"Users\" LIMIT 10");
                return ResponseEntity.ok(rows);
            } catch (Exception e2) {
                return ResponseEntity.status(500).body(Map.of(
                        "ok", false,
                        "error_primary", e1.getMessage(),
                        "error_fallback", e2.getMessage()
                ));
            }
        }
    }

}
