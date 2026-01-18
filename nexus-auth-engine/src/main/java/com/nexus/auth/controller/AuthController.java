package com.nexus.auth.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Allows the frontend to talk to the backend
public class AuthController {

    /**
     * Step 1: Request a Challenge
     * The UI calls this when you click "Establish Trust"
     */
    @PostMapping("/challenge")
    public Map<String, String> getChallenge(@RequestBody Map<String, String> request) {
        String user = request.getOrDefault("username", "Unknown");
        return Map.of(
                "status", "CHALLENGE_REQUIRED",
                "challengeId", UUID.randomUUID().toString(),
                "message", "Biometric Signature Requested for " + user
        );
    }

    /**
     * Step 2: Verify the Signature
     * The UI calls this after the "Scanning" animation
     */
    @PostMapping("/verify")
    public Map<String, String> verify(@RequestBody Map<String, String> request) {
        // In a real app, we would verify a cryptographic signature here.
        // For the demo, we generate the Zero-Trust Token (ZTT).
        String trustToken = "TmV4dXM=" + UUID.randomUUID().toString().substring(0, 8);

        return Map.of(
                "status", "TRUSTED",
                "trustToken", trustToken,
                "validUntil", "3600",
                "riskScore", "0.02"
        );
    }
}