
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

    @Mapping(source = "numIde", target = "numIden")
    @Mapping(source = "nom", target = "nomb")
    @Mapping(source = "ape", target = "apell")
    @Mapping(source = "corr", target = "corre")
    @Mapping(source = "dir", target = "direc")
    @Mapping(source = "fechaNac", target = "fechaNaci")
    @Mapping(source = "tel", target = "tele")
    @Mapping(target = "contras", ignore = true)
    BodegaDto toDto(Bodega bodega);

    // De BodegaDto a Bodega
    @Mapping(source = "numIden", target = "numIde")
    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "corre", target = "corr")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "fechaNaci", target = "fechaNac")
    @Mapping(source = "tele", target = "tel")
    @Mapping(target = "id", ignore = true)
    Bodega toEntidad(BodegaDto bodegaDto);
}

