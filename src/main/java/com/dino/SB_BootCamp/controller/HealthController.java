package com.dino.SB_BootCamp.controller;

import java.util.Map;
import java.time.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> healthCheck() {
        return Map.of(
                "status", "Ok",
                "message", "SB_BootCamp is running smoothly!",
                "timestamp", String.valueOf(LocalDateTime.now()));
    }

}