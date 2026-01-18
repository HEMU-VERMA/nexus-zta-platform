package com.nexus.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/secure")
public class SecureDataController {

    @GetMapping("/data")
    public Map<String, Object> getSensitiveData() {
        return Map.of(
                "securityLevel", "MAXIMUM",
                "status", "ZERO-TRUST-VERIFIED",
                "content", List.of(
                        "Project Alpha: Revenue $5.2M",
                        "Internal Server IP: 10.0.0.45",
                        "Next-Gen Firewall: ACTIVE"
                )
        );
    }
}