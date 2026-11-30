
package com.sena.skyheart.controllers;

import com.sena.skyheart.dtos.EstadoPedidoDto;
import com.sena.skyheart.services.EstadoPedidoService;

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
@RequestMapping("/api/estados-pedido")
@RequiredArgsConstructor
public class EstadoPedidoController {

    private final EstadoPedidoService estadoPedidoService;

    // Registrar nuevo estado de pedido
    @PostMapping
    public ResponseEntity<EstadoPedidoDto> guardar(
            @Valid @RequestBody EstadoPedidoDto estadoPedidoDto) {

        EstadoPedidoDto guardado = estadoPedidoService.guardar(estadoPedidoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(guardado);
    }

    // Listar todos los estados de pedido
    @GetMapping
    public ResponseEntity<List<EstadoPedidoDto>> listarTodos() {
        return ResponseEntity.ok(estadoPedidoService.listarTodos());
    }

    // Consultar estado de pedido por ID
    @PostMapping("/buscar")
    public ResponseEntity<EstadoPedidoDto> consultaIdPost(
            @RequestBody EstadoPedidoDto dto) {

        EstadoPedidoDto encontrado =
                estadoPedidoService.buscarPorId(dto.getId());

        return ResponseEntity.ok(encontrado);
    }

    // Actualizar estado de pedido
    @PutMapping("/actualizar")
    public ResponseEntity<EstadoPedidoDto> actualizar(
            @Valid @RequestBody EstadoPedidoDto dto) {

        EstadoPedidoDto actualizado =
                estadoPedidoService.actualizar(dto.getId(), dto);

        return ResponseEntity.ok(actualizado);
    }

    // Eliminar estado de pedido
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @RequestBody EstadoPedidoDto dto) {

        estadoPedidoService.eliminar(dto.getId());

        return ResponseEntity.ok("Estado de pedido eliminado correctamente");
    }
}
