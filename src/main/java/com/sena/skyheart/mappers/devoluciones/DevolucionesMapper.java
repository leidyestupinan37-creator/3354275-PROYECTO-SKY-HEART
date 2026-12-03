package com.sena.skyheart.mappers.devoluciones;

import com.sena.skyheart.dtos.devoluciones.DevolucionesDto;
import com.sena.skyheart.models.devoluciones.Devoluciones;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DevolucionesMapper {

    DevolucionesDto toDto(Devoluciones entity);

    @Mapping(target = "id_devolu", ignore = true)
    Devoluciones toEntidad(DevolucionesDto dto);
}