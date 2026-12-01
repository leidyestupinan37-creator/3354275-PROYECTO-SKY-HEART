package com.sena.skyheart.services;

import com.sena.skyheart.dtos.DireccionDto;
import java.util.List;

public interface DireccionService {
    List<DireccionDto> listarTodos();
    List<DireccionDto> listarPorUsuario(Long idUsuario);
    DireccionDto buscarPorId(Long id);
    DireccionDto guardar(DireccionDto dto);
    DireccionDto actualizar(Long id, DireccionDto dto);
    void eliminar(Long id);
}