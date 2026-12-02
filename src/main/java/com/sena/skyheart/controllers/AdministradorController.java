package com.sena.skyheart.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.skyheart.dtos.AdministradorDto;
import com.sena.skyheart.services.AdministradorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/administrador")
@RequiredArgsConstructor
public class AdministradorController {

    private final AdministradorService administradorService;

    // Guardar administrador
    @PostMapping
    public ResponseEntity<AdministradorDto> guardar(@Valid @RequestBody AdministradorDto administradorDto) {
        AdministradorDto administradorGuardado = administradorService.guardar(administradorDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(administradorGuardado);
    }

    // Listar administradores
    @GetMapping
    public ResponseEntity<List<AdministradorDto>> listarTodos() {
        return ResponseEntity.ok(administradorService.listarTodos());
    }

    // Consultar administrador por ID
    @PostMapping("/buscar")
    public ResponseEntity<AdministradorDto> consultarIdPost(@RequestBody AdministradorDto dto) {
        AdministradorDto encontrado = administradorService.buscarPorId(dto.getId());
        return ResponseEntity.ok(encontrado);
    }

    // Actualizar administrador por ID en la ruta
    @PutMapping("/{id}")
    public ResponseEntity<AdministradorDto> actualizarPorId(
            @PathVariable Long id,
            @Valid @RequestBody AdministradorDto administradorDto) {
        AdministradorDto administradorActualizado = administradorService.actualizar(id, administradorDto);
        return ResponseEntity.ok(administradorActualizado);
    }

    // Actualizar administrador enviando el ID dentro del DTO
    @PutMapping("/actualizar")
    public ResponseEntity<AdministradorDto> update(@Valid @RequestBody AdministradorDto administradorDto) {
        AdministradorDto administradorActualizado = administradorService.actualizar(
                administradorDto.getId(), administradorDto);
        return ResponseEntity.ok(administradorActualizado);
    }

    // Eliminar administrador
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(@RequestBody AdministradorDto administradorDto) {
        administradorService.eliminar(administradorDto.getId());
        return ResponseEntity.ok("Administrador eliminado correctamente");
    }
}