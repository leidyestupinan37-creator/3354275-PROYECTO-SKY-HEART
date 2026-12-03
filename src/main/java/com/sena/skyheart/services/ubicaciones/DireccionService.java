package com.sena.skyheart.services.ubicaciones;

import java.util.List;

import com.sena.skyheart.dtos.ubicaciones.DireccionDto;

public interface DireccionService {
    List<DireccionDto> listarTodos();
    List<DireccionDto> listarPorUsuario(Long idUsuario);
    DireccionDto buscarPorId(Long id);
    DireccionDto guardar(DireccionDto dto);
    DireccionDto actualizar(Long id, DireccionDto dto);
    void eliminar(Long id);
}