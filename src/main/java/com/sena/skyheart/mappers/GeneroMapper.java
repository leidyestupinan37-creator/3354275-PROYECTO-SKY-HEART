package com.sena.skyheart.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sena.skyheart.dtos.GeneroDto;
import com.sena.skyheart.models.Genero;

@Mapper(componentModel = "spring")
public interface GeneroMapper {

    // De Genero a GeneroDto
    @Mapping(source = "id_gen", target = "idGenero")
    GeneroDto toDto(Genero genero);

    // De GeneroDto a Genero
    @Mapping(target = "id_gen", ignore = true)
    Genero toEntidad(GeneroDto generoDto);

    // Convertir lista de generos
    List<GeneroDto> toDtoList(List<Genero> generos);
}