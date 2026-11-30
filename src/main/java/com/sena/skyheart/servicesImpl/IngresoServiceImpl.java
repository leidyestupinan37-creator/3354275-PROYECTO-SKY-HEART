
package com.sena.skyheart.servicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.IngresoDto;
import com.sena.skyheart.mappers.IngresoMapper;
import com.sena.skyheart.models.Ingreso;
import com.sena.skyheart.repository.IngresoRepository;
import com.sena.skyheart.services.IngresoService;

@Service
@RequiredArgsConstructor
public class IngresoServiceImpl implements IngresoService {

    private final IngresoRepository ingresoRepository;
    private final IngresoMapper ingresoMapper;

    // 1. Registrar un nuevo ingreso
    @Override
    public IngresoDto guardar(IngresoDto ingresoDto) {

        Ingreso ingreso = ingresoMapper.toEntidad(ingresoDto);

        return ingresoMapper.toDto(
                ingresoRepository.save(ingreso));
    }

    // 2. Listar todos los ingresos
    @Override
    public List<IngresoDto> listarTodos() {

        return ingresoRepository.findAll()
                .stream()
                .map(ingresoMapper::toDto)
                .toList();
    }

    // 3. Consultar ingreso por ID
    @Override
    public IngresoDto buscarPorId(Integer id) {

        Ingreso ingreso = ingresoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el ingreso con ID: " + id));

        return ingresoMapper.toDto(ingreso);
    }

    // 4. Actualizar ingreso
    @Override
    public IngresoDto actualizar(Integer id, IngresoDto ingresoDto) {

        Ingreso ingresoExistente = ingresoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el ingreso con ID: " + id));

        Ingreso ingreso = ingresoMapper.toEntidad(ingresoDto);

        // Aquí se deben actualizar los atributos del ingreso existente.

        return ingresoMapper.toDto(
                ingresoRepository.save(ingresoExistente));
    }

    // 5. Eliminar ingreso
    @Override
    public void eliminar(Integer id) {

        Ingreso ingreso = ingresoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el ingreso con ID: " + id));

        ingresoRepository.delete(ingreso);
    }
}
