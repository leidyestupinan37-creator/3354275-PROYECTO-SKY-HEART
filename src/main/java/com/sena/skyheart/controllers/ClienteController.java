
package com.sena.skyheart.controllers;

import com.sena.skyheart.dtos.ClienteDto;
import com.sena.skyheart.services.ClienteService;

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
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    // Registrar nuevo cliente
    @PostMapping
    public ResponseEntity<ClienteDto> guardar(
            @Valid @RequestBody ClienteDto clienteDto) {

        ClienteDto clienteGuardado = clienteService.guardar(clienteDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clienteGuardado);
    }

    // Listar todos los clientes
    @GetMapping
    public ResponseEntity<List<ClienteDto>> listarTodos() {
        return ResponseEntity.ok(clienteService.listarTodos());
    }

    // Consultar cliente por ID
    @PostMapping("/buscar")
    public ResponseEntity<ClienteDto> consultaIdPost(
            @RequestBody ClienteDto dto) {

        ClienteDto encontrado = clienteService.buscarPorId(dto.getId());

        return ResponseEntity.ok(encontrado);
    }

    // Actualizar cliente
    @PutMapping("/actualizar")
    public ResponseEntity<ClienteDto> actualizar(
            @Valid @RequestBody ClienteDto dto) {

        ClienteDto clienteActualizado =
                clienteService.actualizar(dto.getId(), dto);

        return ResponseEntity.ok(clienteActualizado);
    }

    // Eliminar cliente
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @RequestBody ClienteDto dto) {

        clienteService.eliminar(dto.getId());

        return ResponseEntity.ok("Cliente eliminado correctamente");
    }
}
