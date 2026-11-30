package com.sena.skyheart.controllers;

import com.sena.skyheart.dtos.IngresoDto;
import com.sena.skyheart.services.IngresoService;

import jakarta.validation.Valid;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ingresos")
@RequiredArgsConstructor
public class IngresoController {

    private final IngresoService ingresoService;

    // Registrar un nuevo ingreso
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IngresoDto guardar(@Valid @RequestBody IngresoDto dto) {
        return ingresoService.guardar(dto);
    }

    // Listar todos los ingresos
    @GetMapping
    public List<IngresoDto> listarTodos() {
        return ingresoService.listarTodos();
    }

    // Buscar un ingreso por su número
    @PostMapping("/buscar")
    public IngresoDto buscarPorId(@RequestBody IngresoDto dto) {
        return ingresoService.buscarPorId(dto.getNumero().intValue());
    }

    // Actualizar un ingreso
    @PutMapping("/actualizar")
    public IngresoDto actualizar(@Valid @RequestBody IngresoDto dto) {
        return ingresoService.actualizar(dto.getNumero().intValue(), dto);
    }

    // Eliminar un ingreso
    @DeleteMapping("/eliminar")
    public void eliminar(@RequestBody IngresoDto dto) {
        ingresoService.eliminar(dto.getNumero().intValue());
    }
}