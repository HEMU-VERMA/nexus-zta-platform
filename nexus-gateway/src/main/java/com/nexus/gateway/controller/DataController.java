package com.nexus.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class DataController {

    @GetMapping("/api/data/sensitive")
    public List<Map<String, String>> getSensitiveData() {
        return List.of(
                Map.of("id", "101", "project", "Alpha", "revenue", "$1.2M"),
                Map.of("id", "102", "project", "Omega", "revenue", "$0.8M")
        );
    }
}