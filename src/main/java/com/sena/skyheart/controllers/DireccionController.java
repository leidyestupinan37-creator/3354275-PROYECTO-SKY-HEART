package com.sena.skyheart.controllers;


import com.sena.skyheart.dtos.DireccionDto;
import com.sena.skyheart.services.DireccionService;

import jakarta.validation.Valid;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/direcciones")
@RequiredArgsConstructor
public class DireccionController {

    private final DireccionService direccionService;

    // Registrar nueva dirección
    @PostMapping
    public ResponseEntity<DireccionDto> guardar(
            @Valid @RequestBody DireccionDto direccionDto) {

        DireccionDto direccionGuardada = direccionService.guardar(direccionDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(direccionGuardada);
    }

    // Listar todas las direcciones
    @GetMapping
    public ResponseEntity<List<DireccionDto>> listarTodos() {
        return ResponseEntity.ok(direccionService.listarTodos());
    }

    // Consultar dirección por ID
    @PostMapping("/buscar")
    public ResponseEntity<DireccionDto> consultaIdPost(
            @RequestBody DireccionDto dto) {

        DireccionDto encontrada = direccionService.buscarPorId(dto.getIdDireccion());

        return ResponseEntity.ok(encontrada);
    }

    // Actualizar dirección
    @PutMapping("/actualizar")
    public ResponseEntity<DireccionDto> actualizar(
            @Valid @RequestBody DireccionDto dto) {

        DireccionDto direccionActualizada =
                direccionService.actualizar(dto.getIdDireccion(), dto);

        return ResponseEntity.ok(direccionActualizada);
    }

    // Eliminar dirección
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @RequestBody DireccionDto dto) {

        direccionService.eliminar(dto.getIdDireccion());

        return ResponseEntity.ok("Dirección eliminada correctamente");
    }
}