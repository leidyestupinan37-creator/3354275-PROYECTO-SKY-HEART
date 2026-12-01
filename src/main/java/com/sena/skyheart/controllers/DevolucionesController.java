
package com.sena.skyheart.controllers;

import com.sena.skyheart.dtos.DevolucionesDto;
import com.sena.skyheart.services.DevolucionesService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/devoluciones")
public class DevolucionesController {

    private final DevolucionesService devolucionService;

    public DevolucionesController(DevolucionesService devolucionService) {
        this.devolucionService = devolucionService;
    }

    // Listar todas las devoluciones
    @GetMapping
    public ResponseEntity<List<DevolucionesDto>> listarTodas() {
        return ResponseEntity.ok(devolucionService.listarTodas());
    }

    // Buscar devolución por ID
    @PostMapping("/buscar")
    public ResponseEntity<DevolucionesDto> buscarPorId(@RequestBody DevolucionesDto dto) {
        return ResponseEntity.ok(devolucionService.buscarPorId(dto.getIdDevoluciones()));
    }

    // Crear devolución
    @PostMapping
    public ResponseEntity<DevolucionesDto> crear(@RequestBody DevolucionesDto dto) {
        DevolucionesDto creada = devolucionService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // Actualizar devolución
    @PutMapping("/actualizar")
    public ResponseEntity<DevolucionesDto> actualizar(@RequestBody DevolucionesDto dto) {
        return ResponseEntity.ok(
                devolucionService.actualizar(dto.getIdDevoluciones(), dto));
    }

    // Autorizar reembolso
    @PatchMapping("/autorizar-reembolso")
    public ResponseEntity<DevolucionesDto> autorizarReembolso(@RequestBody DevolucionesDto dto) {
        return ResponseEntity.ok(
                devolucionService.autorizarReembolso(dto.getIdDevoluciones()));
    }

    // Validar motivo de devolución
    @PostMapping("/validar-motivo")
    public ResponseEntity<Boolean> validarMotivo(@RequestBody DevolucionesDto dto) {
        return ResponseEntity.ok(
                devolucionService.validarMotivo(dto.getIdDevoluciones()));
    }

    // Eliminar devolución
    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminar(@RequestBody DevolucionesDto dto) {
        devolucionService.eliminar(dto.getIdDevoluciones());
        return ResponseEntity.noContent().build();
    }
}
