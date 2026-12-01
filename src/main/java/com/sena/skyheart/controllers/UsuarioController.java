
package com.sena.skyheart.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.skyheart.dtos.UsuarioDto;
import com.sena.skyheart.services.UsuarioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    // Registrar nuevo usuario
    @PostMapping
    public ResponseEntity<UsuarioDto> guardar(
            @Valid @RequestBody UsuarioDto usuarioDto) {

        UsuarioDto usuarioGuardado = usuarioService.guardar(usuarioDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuarioGuardado);
    }

    // Registrar múltiples usuarios por lote
    @PostMapping("/lote")
    public ResponseEntity<List<UsuarioDto>> guardarTodos(
            @Valid @RequestBody List<UsuarioDto> usuarioDtos) {

        List<UsuarioDto> usuariosGuardados =
                usuarioService.guardarTodos(usuarioDtos);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuariosGuardados);
    }

    // Listar todos los usuarios
    @GetMapping
    public ResponseEntity<List<UsuarioDto>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    // Buscar usuario por ID
    @PostMapping("/buscar")
    public ResponseEntity<UsuarioDto> consultaIdpost(
            @RequestBody UsuarioDto dto) {

        UsuarioDto encontrado =
                usuarioService.buscarPorId(dto.getId());

        return ResponseEntity.ok(encontrado);
    }

    // Actualizar usuario
    @PutMapping("/actualizar")
    public ResponseEntity<UsuarioDto> actualizar(
            @Valid @RequestBody UsuarioDto dto) {

        UsuarioDto usuarioActualizado =
                usuarioService.actualizar(dto.getId(), dto);

        return ResponseEntity.ok(usuarioActualizado);
    }

    // Eliminar usuario
    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminar(
            @RequestBody UsuarioDto dto) {

        usuarioService.eliminar(dto.getId());

        return ResponseEntity.noContent().build();
    }
}
