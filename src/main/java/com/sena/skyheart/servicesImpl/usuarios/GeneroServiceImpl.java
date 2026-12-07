
package com.sena.skyheart.servicesImpl.usuarios;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sena.skyheart.dtos.usuarios.GeneroDto;
import com.sena.skyheart.mappers.usuarios.GeneroMapper;
import com.sena.skyheart.models.usuarios.Genero;
import com.sena.skyheart.repository.usuarios.GeneroRepository;
import com.sena.skyheart.services.usuarios.GeneroService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GeneroServiceImpl implements GeneroService {

    private final GeneroRepository generoRepository;
    private final GeneroMapper generoMapper;

    // 1. Guardar género
    @Override
    public GeneroDto crearGenero(GeneroDto generoDto) {
        Genero genero = generoMapper.toEntidad(generoDto);

        genero.setId_gen(null);

        Genero generoGuardado = generoRepository.save(genero);

        return generoMapper.toDto(generoGuardado);
    }

    // 2. Listar todos los géneros
    @Override
    public List<GeneroDto> listarGeneros() {
        return generoRepository.findAll()
                .stream()
                .map(generoMapper::toDto)
                .toList();
    }

    // 3. Consultar género por ID
    @Override
    public GeneroDto buscarPorId(Integer id) {
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Género no encontrado: " + id));

        return generoMapper.toDto(genero);
    }

    // 4. Actualizar género
    @Override
    public GeneroDto actualizarGenero(Integer id, GeneroDto generoDto) {
        Genero generoExistente = generoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encuentra género con ID: " + id));

        generoExistente.setNombre(generoDto.getNombre());
        generoExistente.setDescripcion(generoDto.getDescripcion());

        Genero generoActualizado = generoRepository.save(generoExistente);

        return generoMapper.toDto(generoActualizado);
    }

    // 5. Eliminar género
    @Override
    public void eliminarGenero(Integer id) {
        Genero generoExistente = generoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encuentra género con ID: " + id));

        generoRepository.delete(generoExistente);
    }
}
