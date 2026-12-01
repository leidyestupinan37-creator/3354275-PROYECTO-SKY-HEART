package com.sena.skyheart.controllers;

import com.sena.skyheart.dtos.EstadoReembolsoDto;
import com.sena.skyheart.services.EstadoReembolsoService;

import jakarta.validation.Valid;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estados-reembolso")
@RequiredArgsConstructor
public class EstadoReembolsoController {

    private final EstadoReembolsoService estadoReembolsoService;

    // Registrar nuevo estado de reembolso
    @PostMapping
    public ResponseEntity<EstadoReembolsoDto> guardar(
            @Valid @RequestBody EstadoReembolsoDto estadoReembolsoDto) {

        EstadoReembolsoDto estadoGuardado =
                estadoReembolsoService.guardar(estadoReembolsoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(estadoGuardado);
    }

    // Listar todos los estados de reembolso
    @GetMapping
    public ResponseEntity<List<EstadoReembolsoDto>> listarTodos() {
        return ResponseEntity.ok(estadoReembolsoService.listarTodos());
    }

    // Consultar estado de reembolso por ID
    @PostMapping("/buscar")
    public ResponseEntity<EstadoReembolsoDto> consultaIdPost(
            @RequestBody EstadoReembolsoDto dto) {

        EstadoReembolsoDto encontrado =
                estadoReembolsoService.buscarPorId(dto.getIdEstadoReembolso());

        return ResponseEntity.ok(encontrado);
    }

   
}
