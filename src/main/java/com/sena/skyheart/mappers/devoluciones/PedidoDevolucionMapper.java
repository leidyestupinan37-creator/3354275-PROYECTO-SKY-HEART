package com.sena.skyheart.mappers.devoluciones;

import com.sena.skyheart.dtos.devoluciones.PedidoDevolucionDto;
import com.sena.skyheart.models.devoluciones.PedidoDevolucion;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PedidoDevolucionMapper {

    PedidoDevolucionDto toDto(PedidoDevolucion entity);

    @Mapping(target = "idPedidoDevolucion", ignore = true)
    PedidoDevolucion toEntity(PedidoDevolucionDto dto);
}