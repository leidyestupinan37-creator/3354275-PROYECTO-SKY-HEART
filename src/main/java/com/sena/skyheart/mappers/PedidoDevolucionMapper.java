package com.sena.skyheart.mappers;

import com.sena.skyheart.dtos.PedidoDevolucionDto;
import com.sena.skyheart.models.PedidoDevolucion;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PedidoDevolucionMapper {

    // De PedidoDevolucion a PedidoDevolucionDto
    @Mapping(source = "id_pedido_Devolucion", target = "idPedidoDevolucion")
    PedidoDevolucionDto toDto(PedidoDevolucion entity);

    // De PedidoDevolucionDto a PedidoDevolucion
    @Mapping(target = "id_pedido_Devolucion", ignore = true)
    PedidoDevolucion toEntity(PedidoDevolucionDto dto);
}