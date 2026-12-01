package com.sena.skyheart.mappers;

import com.sena.skyheart.dtos.DomiciliarioDto;
import com.sena.skyheart.dtos.DomiciliarioDtoResponse;
import com.sena.skyheart.models.usuario.Domiciliario;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DomiciliarioMapper {

    // De Domiciliario a DomiciliarioDtoResponse
    @Mapping(source = "id", target = "domiciliario")
    @Mapping(source = "nom", target = "nombre")
    @Mapping(source = "zonaEntrega", target = "zonaEntrega")
    @Mapping(source = "tel", target = "telefono")
    DomiciliarioDtoResponse toDto(Domiciliario domiciliario);

    // De DomiciliarioDto a Domiciliario
    @Mapping(source = "domiciliario", target = "id")
    @Mapping(source = "numIden", target = "numIde")
    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "corre", target = "corr")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "fechaNaci", target = "fechaNac")
    @Mapping(source = "tele", target = "tel")
    @Mapping(source = "zonaEntrega", target = "zonaEntrega")
    Domiciliario toEntidad(DomiciliarioDto domiciliarioDto);
}