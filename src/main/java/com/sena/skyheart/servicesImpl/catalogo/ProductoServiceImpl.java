
package com.sena.skyheart.servicesImpl.catalogo;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.skyheart.dtos.catalogo.ProductoDto;
import com.sena.skyheart.mappers.catalogo.ProductoMapper;
import com.sena.skyheart.models.catalogo.Producto;
import com.sena.skyheart.repository.catalogo.ProductoRepository;
import com.sena.skyheart.services.catalogo.ProductoService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;

    // 1. Guardar producto
    @Override
    public ProductoDto guardar(ProductoDto productoDto) {
        Producto producto = productoMapper.toEntidad(productoDto);

        producto.setId_pro(null);

        Producto productoGuardado = productoRepository.save(producto);

        return productoMapper.toDto(productoGuardado);
    }

    // 2. Listar todos los productos
    @Override
    public List<ProductoDto> listarProductos() {
        return productoRepository.findAll()
                .stream()
                .map(productoMapper::toDto)
                .toList();
    }

    // 3. Consultar producto por ID
    @Override
    public ProductoDto buscarPorId(Integer id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Producto no encontrado: " + id));

        return productoMapper.toDto(producto);
    }

    // 4. Actualizar producto
    @Override
    public ProductoDto actualizarProducto(Integer id, ProductoDto productoDto) {
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encuentra producto con ID: " + id));

        productoExistente.setNombreProducto(productoDto.getNombreProducto());
        productoExistente.setPrecio(productoDto.getPrecioProducto());
        productoExistente.setEstadoProducto(productoDto.getEstadoProducto());
        productoExistente.setStock(productoDto.getStock());

        Producto productoActualizado = productoRepository.save(productoExistente);

        return productoMapper.toDto(productoActualizado);
    }

    // 5. Eliminar producto
    @Override
    public void eliminarProducto(Integer id) {
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encuentra producto con ID: " + id));

        productoRepository.delete(productoExistente);
    }
}
