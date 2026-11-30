
package com.sena.skyheart.controllers;

import com.sena.skyheart.dtos.DetallePedidoDto;
import com.sena.skyheart.services.DetallePedidoService;

import java.math.BigDecimal;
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

@RestController
@RequestMapping("/api/detalle-pedidos")
public class DetallePedidoController {

    private final DetallePedidoService detallePedidoService;

    public DetallePedidoController(DetallePedidoService detallePedidoService) {
        this.detallePedidoService = detallePedidoService;
    }

    // Listar todos los detalles de pedido
    @GetMapping
    public ResponseEntity<List<DetallePedidoDto>> listarTodos() {
        return ResponseEntity.ok(detallePedidoService.listarTodos());
    }

    // Buscar detalle de pedido por ID
    @PostMapping("/buscar")
    public ResponseEntity<DetallePedidoDto> buscarPorId(@RequestBody DetallePedidoDto dto) {
        return ResponseEntity.ok(detallePedidoService.buscarPorId(dto.getIdDetallePedido()));
    }

    // Crear detalle de pedido
    @PostMapping
    public ResponseEntity<DetallePedidoDto> crear(@RequestBody DetallePedidoDto dto) {
        DetallePedidoDto creado = detallePedidoService.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // Actualizar detalle de pedido
    @PutMapping("/actualizar")
    public ResponseEntity<DetallePedidoDto> actualizar(@RequestBody DetallePedidoDto dto) {
        return ResponseEntity.ok(
                detallePedidoService.actualizar(dto.getIdDetallePedido(), dto));
    }

    // Calcular subtotal por ID
    @PostMapping("/subtotal")
    public ResponseEntity<BigDecimal> calcularSubtotal(@RequestBody DetallePedidoDto dto) {
        return ResponseEntity.ok(
                detallePedidoService.calcularSubtotal(dto.getIdDetallePedido()));
    }

    // Calcular total de todos los detalles
    @GetMapping("/total")
    public ResponseEntity<BigDecimal> calcularTotalDetalles() {
        return ResponseEntity.ok(detallePedidoService.calcularTotalDetalles());
    }

    // Eliminar detalle de pedido
    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminar(@RequestBody DetallePedidoDto dto) {
        detallePedidoService.eliminar(dto.getIdDetallePedido());
        return ResponseEntity.noContent().build();
    }
}
