package dev.matheuslf.desafio.inscritos.controllers;

import dev.matheuslf.desafio.inscritos.security.JwtUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/token")
    public Map<String, String> generateToken() {
        String token = JwtUtil.generateToken("test");
        return Map.of("token", token);
    }

}
