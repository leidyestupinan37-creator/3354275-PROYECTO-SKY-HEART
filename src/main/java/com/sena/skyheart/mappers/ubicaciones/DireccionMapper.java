package com.sena.skyheart.mappers.ubicaciones;

import com.sena.skyheart.dtos.ubicaciones.DireccionDto;
import com.sena.skyheart.models.ubicaciones.Direccion;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DireccionMapper {

    @Mapping(source = "idDir", target = "idDireccion")
    @Mapping(source = "direcExac", target = "direccionExacta")
    @Mapping(source = "codPost", target = "codigoPostal")
    @Mapping(source = "ciudad.id_codigo", target = "idCiudad")
    @Mapping(source = "ciudad.nomb", target = "nombreCiudad")
    @Mapping(source = "usuario.id", target = "idUsuario")
    DireccionDto toDto(Direccion entity);

    @Mapping(target = "idDir", ignore = true)
    @Mapping(source = "direccionExacta", target = "direcExac")
    @Mapping(source = "barrio", target = "barrio")
    @Mapping(source = "codigoPostal", target = "codPost")
    @Mapping(target = "ciudad", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    Direccion toEntidad(DireccionDto dto);
}