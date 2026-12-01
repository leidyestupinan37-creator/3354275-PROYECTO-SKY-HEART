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

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.TrazabilidadPedidoDto;
import com.sena.skyheart.services.TrazabilidadPedidoService;

@RestController
@RequestMapping("/api/trazabilidad-pedido")
@RequiredArgsConstructor
public class TrazabilidadPedidoController {

    private final TrazabilidadPedidoService trazabilidadPedidoService;

    @GetMapping
    public ResponseEntity<List<TrazabilidadPedidoDto>> listarTodos() {
        return ResponseEntity.ok(trazabilidadPedidoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrazabilidadPedidoDto> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(trazabilidadPedidoService.buscarPorId(id));
    }

    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<List<TrazabilidadPedidoDto>> buscarPorPedido(@PathVariable Integer idPedido) {
        return ResponseEntity.ok(trazabilidadPedidoService.buscarPorPedido(idPedido));
    }

    @PostMapping
    public ResponseEntity<TrazabilidadPedidoDto> guardar(
            @Valid @RequestBody TrazabilidadPedidoDto dto) {
        TrazabilidadPedidoDto creado = trazabilidadPedidoService.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrazabilidadPedidoDto> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody TrazabilidadPedidoDto dto) {
        return ResponseEntity.ok(trazabilidadPedidoService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        trazabilidadPedidoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}