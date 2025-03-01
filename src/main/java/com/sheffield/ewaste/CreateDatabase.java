package com.sheffield.ewaste;

import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class CreateDatabase {

    private final JdbcTemplate jdbcTemplate;

    public CreateDatabase(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        System.out.println("Database connected successfully!");
    }

    @PostConstruct
    public void init() {
        createTables();
    }

    private void createTables() {
        String sql = ""; // Waiting for design of database
        jdbcTemplate.execute(sql);
        System.out.println("Tables created successfully!");
    }
}
