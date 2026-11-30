package com.sena.skyheart.controllers;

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

import com.sena.skyheart.dtos.ProductoDto;
import com.sena.skyheart.services.ProductoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    // Registrar nuevo producto
    @PostMapping
    public ResponseEntity<ProductoDto> guardar(
            @Valid @RequestBody ProductoDto productoDto) {

        ProductoDto productoGuardado = productoService.guardar(productoDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(productoGuardado);
    }

    // Listar todos los productos
    @GetMapping
    public ResponseEntity<List<ProductoDto>> listarTodos() {
        return ResponseEntity.ok(productoService.listarProductos());
    }

    // Consultar producto por ID
    @PostMapping("/buscar")
    public ResponseEntity<ProductoDto> consultaIdPost(
            @RequestBody ProductoDto dto) {

        ProductoDto encontrado =
                productoService.buscarPorId(dto.getProducto());

        return ResponseEntity.ok(encontrado);
    }

    // Actualizar producto
    @PutMapping("/actualizar")
    public ResponseEntity<ProductoDto> actualizar(
            @Valid @RequestBody ProductoDto dto) {

        ProductoDto productoActualizado =
                productoService.actualizarProducto(dto.getProducto(), dto);

        return ResponseEntity.ok(productoActualizado);
    }

    // Eliminar producto
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @RequestBody ProductoDto dto) {

        productoService.eliminarProducto(dto.getProducto());

        return ResponseEntity.ok("Producto eliminado correctamente");
    }
}