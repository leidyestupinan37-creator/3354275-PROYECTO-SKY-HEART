package com.sena.skyheart.controllers;

import com.sena.skyheart.dtos.PedidoDevolucionDto;
import com.sena.skyheart.services.PedidoDevolucionService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedido-devoluciones")
public class PedidoDevolucionController {

    private final PedidoDevolucionService pedidoDevolucionService;

    public PedidoDevolucionController(PedidoDevolucionService pedidoDevolucionService) {
        this.pedidoDevolucionService = pedidoDevolucionService;
    }

    // Listar todas las devoluciones de pedidos
    @GetMapping
    public ResponseEntity<List<PedidoDevolucionDto>> listarTodos() {
        return ResponseEntity.ok(pedidoDevolucionService.listarTodos());
    }

    // Buscar devolución por ID
    @PostMapping("/buscar")
    public ResponseEntity<PedidoDevolucionDto> buscarPorId(
            @RequestBody PedidoDevolucionDto dto) {

        return ResponseEntity.ok(
                pedidoDevolucionService.buscarPorId(dto.getIdPedidoDevolucion())
        );
    }

    // Crear una devolución
    @PostMapping
    public ResponseEntity<PedidoDevolucionDto> crear(
            @RequestBody PedidoDevolucionDto dto) {

        PedidoDevolucionDto creada = pedidoDevolucionService.guardar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(creada);
    }

    // Actualizar una devolución
    @PutMapping("/actualizar")
    public ResponseEntity<PedidoDevolucionDto> actualizar(
            @RequestBody PedidoDevolucionDto dto) {

        return ResponseEntity.ok(
                pedidoDevolucionService.actualizar(dto.getIdPedidoDevolucion(), dto)
        );
    }

    // Procesar una devolución
    @PatchMapping("/procesar")
    public ResponseEntity<PedidoDevolucionDto> procesarDevolucion(
            @RequestBody PedidoDevolucionDto dto) {

        return ResponseEntity.ok(
                pedidoDevolucionService.procesarDevolucion(dto.getIdPedidoDevolucion())
        );
    }

    // Eliminar una devolución
    @DeleteMapping("/eliminar")
    public ResponseEntity<Void> eliminar(
            @RequestBody PedidoDevolucionDto dto) {

        pedidoDevolucionService.eliminar(dto.getIdPedidoDevolucion());

        return ResponseEntity.noContent().build();
    }
}