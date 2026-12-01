package com.sena.skyheart.controllers;

import com.sena.skyheart.dtos.PedidoDto;
import com.sena.skyheart.services.PedidoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Listar todos los pedidos
    @GetMapping
    public ResponseEntity<List<PedidoDto>> listarTodos() {
        return ResponseEntity.ok(pedidoService.listarTodos());
    }

    // Buscar pedido por ID
    @PostMapping("/buscar")
    public ResponseEntity<PedidoDto> buscarPorId(@RequestBody PedidoDto dto) {
        return ResponseEntity.ok(pedidoService.buscarPorId(dto.getPedido()));
    }

    // Crear un pedido
    @PostMapping
    public ResponseEntity<PedidoDto> crear(@RequestBody PedidoDto dto) {
        PedidoDto creado = pedidoService.guardar(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(creado);

    }
    @PutMapping("/{id}")
    public ResponseEntity<PedidoDto> actualizar(@PathVariable Integer id,
            @RequestBody PedidoDto dto) {
        return ResponseEntity.ok(pedidoService.actualizar(id, dto));
    }

    @PatchMapping("/{id}/total")
    public ResponseEntity<BigDecimal> calcularTotal(@PathVariable Integer id,
            @RequestParam BigDecimal monto) {
        return ResponseEntity.ok(pedidoService.calcularTotal(id, monto));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<PedidoDto> cambiarEstado(@PathVariable Integer id,
            @RequestParam String estado) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(id, estado));
    }

    // Actualizar un pedido por ID en la ruta
    @PutMapping("/{id}")
    public ResponseEntity<PedidoDto> actualizarPorId(
            @PathVariable Integer id,
            @RequestBody PedidoDto dto) {
        return ResponseEntity.ok(pedidoService.actualizar(id, dto));
    }

    // Calcular total del pedido por ID y monto en query param
    @PatchMapping("/{id}/total")
    public ResponseEntity<BigDecimal> calcularTotalPorId(
            @PathVariable Integer id,
            @RequestParam BigDecimal monto) {
        return ResponseEntity.ok(pedidoService.calcularTotal(id, monto));
    }

    // Cambiar estado del pedido por ID y estado en query param
    @PatchMapping("/{id}/estado")
    public ResponseEntity<PedidoDto> cambiarEstadoPorId(
            @PathVariable Integer id,
            @RequestParam String estado) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(id, estado));
    }

    // Actualizar un pedido enviando el ID en el cuerpo
    @PutMapping("/actualizar")
    public ResponseEntity<PedidoDto> actualizar(@RequestBody PedidoDto dto) {
        return ResponseEntity.ok(pedidoService.actualizar(dto.getPedido(), dto));
    }

    // Calcular total del pedido enviando ID y total en el cuerpo
    @PatchMapping("/total")
    public ResponseEntity<BigDecimal> calcularTotal(@RequestBody PedidoDto dto) {
        return ResponseEntity.ok(pedidoService.calcularTotal(dto.getPedido(), dto.getTotal()));
    }

    // Cambiar estado del pedido enviando ID y estado en el cuerpo
    @PatchMapping("/estado")
    public ResponseEntity<PedidoDto> cambiarEstado(@RequestBody PedidoDto dto) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(dto.getPedido(), dto.getEstado()));
    }

    // Eliminar un pedido
    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminar(@RequestBody PedidoDto dto) {
        pedidoService.eliminar(dto.getPedido());
        return ResponseEntity.noContent().build();
    }
}