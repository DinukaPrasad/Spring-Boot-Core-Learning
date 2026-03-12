package com.dino.SB_BootCamp.modules.auth.controller;

import org.springframework.web.bind.annotation.*;

import com.dino.SB_BootCamp.modules.auth.dto.LoginRequest;
import com.dino.SB_BootCamp.modules.auth.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginRequest request) {

        return authService.login(request);
    }

}
