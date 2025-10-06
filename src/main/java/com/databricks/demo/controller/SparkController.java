package com.databricks.demo.controller;

import com.databricks.demo.service.SparkService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;

@Controller
public class SparkController {

    private final SparkService sparkService;

    public SparkController(SparkService sparkService) {
        this.sparkService = sparkService;
    }

    @GetMapping("/tables")
    public List<Map<String, Object>> listTables() {
        return sparkService.getTables();
    }

    @GetMapping("/init")
    public ResponseEntity<?> initData() {
        try{
            sparkService.createTestTable();
            return ResponseEntity.ok("Table created & data inserted!");
        } catch (Exception ex){
            ex.printStackTrace(); // or use a logger
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to initialize data: " + ex.getMessage());
        }
    }

    @GetMapping("/data")
    public ResponseEntity<?> getData() {
        try {
            List<Map<String, Object>> data = sparkService.getData();
            return ResponseEntity.ok(data);
        } catch (Exception ex) {
            ex.printStackTrace(); // or use a logger
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to get data: " + ex.getMessage());
        }
    }
}