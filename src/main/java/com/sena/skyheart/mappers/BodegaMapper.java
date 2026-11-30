package com.sena.skyheart.mappers;

import com.sena.skyheart.dtos.BodegaDto;
import com.sena.skyheart.models.usuario.Bodega;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BodegaMapper {

    // De Bodega a BodegaDto
    @Mapping(source = "bodega", target = "bodega")
    BodegaDto toDto(Bodega bodega);

    // De BodegaDto a Bodega
    @Mapping(target = "bodega", ignore = true)
    Bodega toEntidad(BodegaDto bodegaDto);
}