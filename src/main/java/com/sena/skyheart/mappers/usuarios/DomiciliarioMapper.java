
package com.sena.skyheart.mappers.usuarios;

import com.sena.skyheart.dtos.usuarios.DomiciliarioDto;
import com.sena.skyheart.dtos.usuarios.DomiciliarioDtoResponse;
import com.sena.skyheart.models.usuarios.Domiciliario;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DomiciliarioMapper {

    // De Domiciliario a DomiciliarioDtoResponse
    @Mapping(source = "id", target = "domiciliario")
    @Mapping(source = "nom", target = "nombre")
    @Mapping(source = "zonaEntrega", target = "zonaEntrega")
    @Mapping(source = "telefono", target = "telefono")
    DomiciliarioDtoResponse toDto(Domiciliario domiciliario);

    // De DomiciliarioDto a Domiciliario
    @Mapping(source = "domiciliario", target = "id")
    @Mapping(source = "zonaEntrega", target = "zonaEntrega")
    Domiciliario toEntidad(DomiciliarioDto domiciliarioDto);
}
