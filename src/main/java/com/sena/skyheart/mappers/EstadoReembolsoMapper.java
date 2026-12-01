package com.sena.skyheart.mappers;

import com.sena.skyheart.dtos.EstadoReembolsoDto;
import com.sena.skyheart.models.EstadoReembolso;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EstadoReembolsoMapper {

    EstadoReembolsoDto toDto(EstadoReembolso entity);

    @Mapping(target = "idEstadoReembolso", ignore = true)
    EstadoReembolso toEntidad(EstadoReembolsoDto dto);
}
