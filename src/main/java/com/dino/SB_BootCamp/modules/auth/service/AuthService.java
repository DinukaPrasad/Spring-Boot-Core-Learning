package com.dino.SB_BootCamp.modules.auth.service;

import org.springframework.stereotype.Service;

import com.dino.SB_BootCamp.modules.auth.dto.LoginRequest;
import com.dino.SB_BootCamp.security.JwtService;

@Service
public class AuthService {

    private final JwtService jwtService;

    public AuthService(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    public String login(LoginRequest request) {

        if ("admin".equals(request.getUsername()) && "password".equals(request.getPassword())) {

            return jwtService.generateToken(request.getUsername(), "ADMIN");
        } else if ("user".equals(request.getUsername()) && "password".equals(request.getPassword())) {

            return jwtService.generateToken(request.getUsername(), "USER");
        }

        else {
            return "Invalid username or password";
        }
    }

}
