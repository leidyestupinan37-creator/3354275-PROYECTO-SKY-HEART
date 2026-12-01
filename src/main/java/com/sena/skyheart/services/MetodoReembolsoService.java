package com.sena.skyheart.services;

import com.sena.skyheart.dtos.MetodoReembolsoDto;
import java.util.List;

public interface MetodoReembolsoService {
    List<MetodoReembolsoDto> listarTodos();
    List<MetodoReembolsoDto> listarActivos();
    MetodoReembolsoDto buscarPorId(Integer id);
    MetodoReembolsoDto guardar(MetodoReembolsoDto dto);
    MetodoReembolsoDto actualizar(Integer id, MetodoReembolsoDto dto);
    void eliminar(Integer id);
}