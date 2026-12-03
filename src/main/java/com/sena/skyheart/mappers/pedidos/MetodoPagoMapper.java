package com.sena.skyheart.mappers.pedidos;

import com.sena.skyheart.dtos.pedidos.MetodoPagoDto;
import com.sena.skyheart.models.pedidos.MetodoPago;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MetodoPagoMapper {

    // De MetodoPago a MetodoPagoDto
    @Mapping(source = "id_Metodo_Pago", target = "id")
    MetodoPagoDto toDto(MetodoPago metodoPago);

    // De MetodoPagoDto a MetodoPago
    @Mapping(source = "id", target = "id_Metodo_Pago")
    MetodoPago toEntidad(MetodoPagoDto metodoPagoDto);
}