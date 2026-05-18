package com.reservas.ms_auth.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> credenciales) {
        String usuario = credenciales.get("usuario");
        String password = credenciales.get("password");

        // Simulamos una validación sencilla
        if ("admin".equals(usuario) && "1234".equals(password)) {
            String tokenFalso = "Bearer " + UUID.randomUUID().toString();
            return Map.of(
                    "mensaje", "Login exitoso",
                    "token", tokenFalso,
                    "rol", "ADMINISTRADOR"
            );
        } else {
            return Map.of("error", "Credenciales incorrectas");
        }
    }
}