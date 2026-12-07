
package com.sena.skyheart.servicesImpl.usuarios;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.usuarios.DomiciliarioDto;
import com.sena.skyheart.dtos.usuarios.DomiciliarioDtoResponse;
import com.sena.skyheart.mappers.usuarios.DomiciliarioMapper;
import com.sena.skyheart.models.usuarios.Domiciliario;
import com.sena.skyheart.repository.usuarios.DomiciliarioRepository;
import com.sena.skyheart.services.usuarios.DomiciliarioService;

@Service
@RequiredArgsConstructor
public class DomiciliarioServiceImpl implements DomiciliarioService {

    private final DomiciliarioRepository domiciliarioRepository;
    private final DomiciliarioMapper domiciliarioMapper;

    // 1. Registrar un nuevo domiciliario
    @Override
    public DomiciliarioDtoResponse guardar(DomiciliarioDto domiciliarioDto) {

        Domiciliario domiciliario = domiciliarioMapper.toEntidad(domiciliarioDto);
        domiciliario.setId(null);

        return domiciliarioMapper.toDto(
                domiciliarioRepository.save(domiciliario));
    }

    // 2. Listar todos los domiciliarios
    @Override
    public List<DomiciliarioDtoResponse> listarTodos() {

        return domiciliarioRepository.findAll()
                .stream()
                .map(domiciliarioMapper::toDto)
                .toList();
    }

    // 3. Consultar domiciliario por ID
    @Override
    public DomiciliarioDtoResponse buscarPorId(Long id) {

        Domiciliario domiciliario = domiciliarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el domiciliario con ID: " + id));

        return domiciliarioMapper.toDto(domiciliario);
    }

    // 4. Actualizar domiciliario
    @Override
    public DomiciliarioDtoResponse actualizar(Long id, DomiciliarioDto domiciliarioDto) {

        Domiciliario domiciliarioExistente = domiciliarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el domiciliario con ID: " + id));

        Domiciliario domiciliario = domiciliarioMapper.toEntidad(domiciliarioDto);

        domiciliarioExistente.setZonaEntrega(domiciliario.getZonaEntrega());

        return domiciliarioMapper.toDto(
                domiciliarioRepository.save(domiciliarioExistente));
    }

    // 5. Eliminar domiciliario
    @Override
    public void eliminar(Long id) {

        Domiciliario domiciliario = domiciliarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el domiciliario con ID: " + id));

        domiciliarioRepository.delete(domiciliario);
    }
}
