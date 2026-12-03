package com.sena.skyheart.mappers.pedidos;

import com.sena.skyheart.dtos.pedidos.TrazabilidadPedidoDto;
import com.sena.skyheart.models.pedidos.TrazabilidadPedido;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TrazabilidadPedidoMapper {



   @Mapping(source = "idTraz", target = "idTrazabilidad")

    @Mapping(source = "fecCam", target = "fechaCambio")
    @Mapping(source = "obser", target = "observacion")
    @Mapping(source = "ubiAc", target = "ubicacionActual")
    @Mapping(source = "pedido.id_pedido", target = "idPedido")
    @Mapping(source = "estadoPedido.id_EstaPe", target = "idEstadoPedido")
    TrazabilidadPedidoDto toDto(TrazabilidadPedido entity);

    @Mapping(target = "idTraz", ignore = true)
@Mapping(source = "fechaCambio", target = "fecCam")
@Mapping(source = "observacion", target = "obser")
@Mapping(source = "ubicacionActual", target = "ubiAc")
@Mapping(target = "pedido", ignore = true)
@Mapping(target = "estadoPedido", ignore = true)
TrazabilidadPedido toEntidad(TrazabilidadPedidoDto dto);
}