
package com.sena.skyheart.services.catalogo;

import java.util.List;

import com.sena.skyheart.dtos.catalogo.IngresoDto;

public interface IngresoService {

    // Registrar un nuevo ingreso
    IngresoDto guardar(IngresoDto ingresoDto);

    // Listar todos los ingresos
    List<IngresoDto> listarTodos();

    // Consultar ingreso por número
    IngresoDto buscarPorId(Integer id);

    // Actualizar ingreso
    IngresoDto actualizar(Integer id, IngresoDto ingresoDto);

    // Eliminar ingreso
    void eliminar(Integer id);
}
