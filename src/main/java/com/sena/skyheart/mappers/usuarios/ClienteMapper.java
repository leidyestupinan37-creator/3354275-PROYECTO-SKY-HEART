package com.sena.skyheart.mappers.usuarios;

import com.sena.skyheart.dtos.usuarios.ClienteDto;
import com.sena.skyheart.models.usuarios.Cliente;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = UsuarioMapper.class)
public interface ClienteMapper {

    // Convertir de Entidad a DTO
    @Mapping(source = "tipoCliente.id", target = "tipoClienteId")
    @Mapping(source = "tipoCliente.nombre", target = "tipoClienteNombre")
    ClienteDto toDto(Cliente cliente);

    // Convertir de DTO a Entidad
    @Mapping(source = "tipoClienteId", target = "tipoCliente.id")
    @Mapping(target = "tipoCliente", ignore = true)
    Cliente toEntidad(ClienteDto clienteDto);
}