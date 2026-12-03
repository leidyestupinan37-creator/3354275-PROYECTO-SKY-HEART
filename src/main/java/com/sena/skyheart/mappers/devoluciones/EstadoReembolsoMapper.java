package com.sena.skyheart.mappers.devoluciones;

import com.sena.skyheart.dtos.devoluciones.EstadoReembolsoDto;
import com.sena.skyheart.models.devoluciones.EstadoReembolso;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EstadoReembolsoMapper {

    EstadoReembolsoDto toDto(EstadoReembolso entity);

    @Mapping(target = "idEstadoReembolso", ignore = true)
    EstadoReembolso toEntidad(EstadoReembolsoDto dto);
}
