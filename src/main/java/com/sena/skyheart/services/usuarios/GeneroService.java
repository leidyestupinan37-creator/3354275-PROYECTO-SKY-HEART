package com.sena.skyheart.services.usuarios;

import java.util.List;

import com.sena.skyheart.dtos.usuarios.GeneroDto;

public interface GeneroService {

    // Listar todos los géneros
    List<GeneroDto> listarGeneros();

    // Consultar género por ID
    GeneroDto buscarPorId(Integer id);

    // Registrar un nuevo género
    GeneroDto crearGenero(GeneroDto generoDto);

    // Actualizar género
    GeneroDto actualizarGenero(Integer id, GeneroDto generoDto);

    // Eliminar género
    void eliminarGenero(Integer id);
}