package com.sena.skyheart.servicesImpl.devoluciones;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.devoluciones.EstadoReembolsoDto;
import com.sena.skyheart.mappers.devoluciones.EstadoReembolsoMapper;
import com.sena.skyheart.models.devoluciones.EstadoReembolso;
import com.sena.skyheart.repository.devoluciones.EstadoReembolsoRepository;
import com.sena.skyheart.services.devoluciones.EstadoReembolsoService;

@Service
@RequiredArgsConstructor
public class EstadoReembolsoServiceImpl implements EstadoReembolsoService {

    private final EstadoReembolsoRepository estadoReembolsoRepository;
    private final EstadoReembolsoMapper estadoReembolsoMapper;

    @Override
    public List<EstadoReembolsoDto> listarTodos() {
        return estadoReembolsoRepository.findAll()
                .stream()
                .map(estadoReembolsoMapper::toDto)
                .toList();
    }

    @Override
    public EstadoReembolsoDto buscarPorId(Integer id) {
        EstadoReembolso estado = estadoReembolsoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el estado de reembolso con ID: " + id));

        return estadoReembolsoMapper.toDto(estado);
    }

    @Override
    public EstadoReembolsoDto guardar(EstadoReembolsoDto dto) {
        EstadoReembolso estado = estadoReembolsoMapper.toEntidad(dto);
        estado.setIdEstadoReembolso(null);

        return estadoReembolsoMapper.toDto(
                estadoReembolsoRepository.save(estado));
    }

    @Override
    public EstadoReembolsoDto actualizar(Integer id, EstadoReembolsoDto dto) {
        EstadoReembolso estadoExistente = estadoReembolsoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el estado de reembolso con ID: " + id));

        EstadoReembolso datosActualizados = estadoReembolsoMapper.toEntidad(dto);

        estadoExistente.setNombre(datosActualizados.getNombre());
        estadoExistente.setDescripcion(datosActualizados.getDescripcion());

        return estadoReembolsoMapper.toDto(
                estadoReembolsoRepository.save(estadoExistente));
    }

    @Override
    public void eliminar(Integer id) {
        EstadoReembolso estado = estadoReembolsoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el estado de reembolso con ID: " + id));

        estadoReembolsoRepository.delete(estado);
    }
}