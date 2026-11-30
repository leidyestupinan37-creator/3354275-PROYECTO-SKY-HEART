package com.sena.skyheart.services;

import java.util.List;

import com.sena.skyheart.dtos.ProductoDto;

public interface ProductoService {

    // Registrar un nuevo producto
    ProductoDto guardar(ProductoDto productoDto);

    // Listar todos los productos
    List<ProductoDto> listarProductos();

    // Consultar producto por ID
    ProductoDto buscarPorId(Integer id);

    // Actualizar producto
    ProductoDto actualizarProducto(Integer id, ProductoDto productoDto);

    // Eliminar producto
    void eliminarProducto(Integer id);
}