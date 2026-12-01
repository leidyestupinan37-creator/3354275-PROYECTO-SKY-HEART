package com.sena.skyheart.mappers;

import com.sena.skyheart.dtos.UsuarioDto;
import com.sena.skyheart.models.usuario.Usuario;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    // De Usuario a UsuarioDto
    @Mapping(source = "numIde", target = "numIden")
    @Mapping(source = "nom", target = "nomb")
    @Mapping(source = "ape", target = "apell")
    @Mapping(source = "corr", target = "corre")
    @Mapping(source = "dir", target = "direc")
    @Mapping(source = "fechaNac", target = "fechaNaci")
    @Mapping(source = "tel", target = "tele")
    @Mapping(target = "contras", ignore = true)
    UsuarioDto toDto(Usuario usuario);

    // De UsuarioDto a Usuario
    @Mapping(source = "numIden", target = "numIde")
    @Mapping(source = "nomb", target = "nom")
    @Mapping(source = "apell", target = "ape")
    @Mapping(source = "corre", target = "corr")
    @Mapping(source = "direc", target = "dir")
    @Mapping(source = "fechaNaci", target = "fechaNac")
    @Mapping(source = "tele", target = "tel")
    @Mapping(target = "id", ignore = true)
    Usuario toEntidad(UsuarioDto usuarioDto);
}