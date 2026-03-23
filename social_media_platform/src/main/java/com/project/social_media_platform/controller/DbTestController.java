package com.project.social_media_platform.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/db-test")
public class DbTestController {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public DbTestController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> testConnection() {
        Map<String, Object> resp = new HashMap<>();
        try {
            Integer val = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            resp.put("ok", true);
            resp.put("result", val);
            return ResponseEntity.ok(resp);
        } catch (Exception e) {
            resp.put("ok", false);
            resp.put("error", e.getMessage());
            return ResponseEntity.status(500).body(resp);
        }
    }

}
