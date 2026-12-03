package com.sena.skyheart.mappers.catalogo;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.skyheart.dtos.catalogo.ProductoDto;
import com.sena.skyheart.models.catalogo.Producto;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    // De Producto a ProductoDto
    @Mapping(source = "id_pro", target = "producto")
    @Mapping(source = "precio", target = "precioProducto")
    ProductoDto toDto(Producto producto);

    // De ProductoDto a Producto
    @Mapping(source = "producto", target = "id_pro")
    @Mapping(source = "precioProducto", target = "precio")
    Producto toEntidad(ProductoDto productoDto);

    // Convertir lista de productos
    List<ProductoDto> toDtoList(List<Producto> productos);
}