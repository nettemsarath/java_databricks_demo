package com.databricks.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.Map;

@Service
public class SparkService {

    private final JdbcTemplate jdbcTemplate;

    public SparkService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> getTables() {
        return jdbcTemplate.queryForList("SHOW TABLES");
    }

    public void createTestTable() {
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS demo_table (id INT, name VARCHAR(255))");
        jdbcTemplate.execute("INSERT INTO demo_table VALUES (1, 'Alice'), (2, 'Bob')");
    }

    public List<Map<String, Object>> getData() {
        return jdbcTemplate.queryForList("SELECT * FROM demo_table");
    }
}