package com.sena.skyheart.controllers;

import com.sena.skyheart.dtos.MetodoReembolsoDto;
import com.sena.skyheart.services.MetodoReembolsoService;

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
@RequestMapping("/api/metodos-reembolso")
@RequiredArgsConstructor
public class MetodoReembolsoController {

    private final MetodoReembolsoService metodoReembolsoService;

    // Registrar nuevo método de reembolso
    @PostMapping
    public ResponseEntity<MetodoReembolsoDto> guardar(
            @Valid @RequestBody MetodoReembolsoDto metodoReembolsoDto) {

        MetodoReembolsoDto metodoGuardado =
                metodoReembolsoService.guardar(metodoReembolsoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(metodoGuardado);
    }

    // Listar todos los métodos de reembolso
    @GetMapping
    public ResponseEntity<List<MetodoReembolsoDto>> listarTodos() {
        return ResponseEntity.ok(metodoReembolsoService.listarTodos());
    }

    // Consultar método de reembolso por ID
    @PostMapping("/buscar")
    public ResponseEntity<MetodoReembolsoDto> consultaIdPost(
            @RequestBody MetodoReembolsoDto dto) {

        MetodoReembolsoDto encontrado =
                metodoReembolsoService.buscarPorId(dto.getIdMetodoReembolso());

        return ResponseEntity.ok(encontrado);
    }

    // Actualizar método de reembolso
    @PutMapping("/actualizar")
    public ResponseEntity<MetodoReembolsoDto> actualizar(
            @Valid @RequestBody MetodoReembolsoDto dto) {

        MetodoReembolsoDto metodoActualizado =
                metodoReembolsoService.actualizar(dto.getIdMetodoReembolso(), dto);

        return ResponseEntity.ok(metodoActualizado);
    }

    // Eliminar método de reembolso
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @RequestBody MetodoReembolsoDto dto) {

        metodoReembolsoService.eliminar(dto.getIdMetodoReembolso());

        return ResponseEntity.ok("Método de reembolso eliminado correctamente");
    }
}