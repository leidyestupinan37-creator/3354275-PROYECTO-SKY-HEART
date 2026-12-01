
package com.sena.skyheart.controllers;

import com.sena.skyheart.dtos.LoginRequestDto;
import com.sena.skyheart.dtos.UsuarioAuthResponseDto;
import com.sena.skyheart.services.UsuarioAuthService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final UsuarioAuthService usuarioAuthService;

    // Iniciar sesión
    @PostMapping("/login")
    public ResponseEntity<UsuarioAuthResponseDto> login(
            @Valid @RequestBody LoginRequestDto request) {

        UsuarioAuthResponseDto respuesta =
                usuarioAuthService.login(request);

        return ResponseEntity.ok(respuesta);
    }
}
