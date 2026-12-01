package com.sena.skyheart.services;

import com.sena.skyheart.dtos.EstadoReembolsoDto;
import java.util.List;

public interface EstadoReembolsoService {
    List<EstadoReembolsoDto> listarTodos();
    EstadoReembolsoDto buscarPorId(Integer id);
    EstadoReembolsoDto guardar(EstadoReembolsoDto dto);
    EstadoReembolsoDto actualizar(Integer id, EstadoReembolsoDto dto);
    void eliminar(Integer id);
}