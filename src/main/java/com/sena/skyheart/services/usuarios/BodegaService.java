
package com.sena.skyheart.services.usuarios;

import java.util.List;

import com.sena.skyheart.dtos.usuarios.BodegaDto;

public interface BodegaService {

    // Registrar una nueva bodega
    BodegaDto guardar(BodegaDto bodegaDto);

    // Listar todas las bodegas
    List<BodegaDto> listarTodos();

    // Consultar bodega por ID
    BodegaDto buscarPorId(Long id);

    // Actualizar bodega
    BodegaDto actualizar(Long id, BodegaDto bodegaDto);

    // Eliminar bodega
    void eliminar(Long id);
}
