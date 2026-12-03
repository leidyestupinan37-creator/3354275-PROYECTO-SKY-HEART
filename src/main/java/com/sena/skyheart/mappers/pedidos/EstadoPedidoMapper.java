package com.sena.skyheart.mappers.pedidos;

import com.sena.skyheart.dtos.pedidos.EstadoPedidoDto;
import com.sena.skyheart.models.pedidos.EstadoPedido;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EstadoPedidoMapper {

    // De EstadoPedido a EstadoPedidoDto
    @Mapping(source = "id_EstaPe", target = "id")
    @Mapping(source = "nombre", target = "nombreEstado")
    EstadoPedidoDto toDto(EstadoPedido estadoPedido);

    // De EstadoPedidoDto a EstadoPedido
    @Mapping(source = "nombreEstado", target = "nombre")
    @Mapping(target = "id_EstaPe", ignore = true)
    EstadoPedido toEntidad(EstadoPedidoDto estadoPedidoDto);
}