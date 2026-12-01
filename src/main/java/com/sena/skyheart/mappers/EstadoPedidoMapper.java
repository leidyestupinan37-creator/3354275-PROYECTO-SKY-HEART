package com.sena.skyheart.mappers;

import com.sena.skyheart.dtos.EstadoPedidoDto;
import com.sena.skyheart.models.EstadoPedido;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EstadoPedidoMapper {

    // De EstadoPedido a EstadoPedidoDto
    @Mapping(source = "id_Estado_pedido", target = "id")
    @Mapping(source = "nombre", target = "nombreEstado")
    EstadoPedidoDto toDto(EstadoPedido estadoPedido);

    // De EstadoPedidoDto a EstadoPedido
    @Mapping(source = "nombreEstado", target = "nombre")
    @Mapping(target = "id_Estado_pedido", ignore = true)
    EstadoPedido toEntidad(EstadoPedidoDto estadoPedidoDto);
}