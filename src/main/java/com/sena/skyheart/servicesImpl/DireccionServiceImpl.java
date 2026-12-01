package com.sena.skyheart.servicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.DireccionDto;
import com.sena.skyheart.mappers.DireccionMapper;
import com.sena.skyheart.models.Ciudad;
import com.sena.skyheart.models.Direccion;
import com.sena.skyheart.models.usuario.Usuario;
import com.sena.skyheart.repository.CiudadRepository;
import com.sena.skyheart.repository.DireccionRepository;
import com.sena.skyheart.repository.UsuarioRepository;
import com.sena.skyheart.services.DireccionService;

@Service
@RequiredArgsConstructor
public class DireccionServiceImpl implements DireccionService {

    private final DireccionRepository direccionRepository;
    private final CiudadRepository ciudadRepository;
    private final UsuarioRepository usuarioRepository;
    private final DireccionMapper direccionMapper;

    // 1. Registrar una nueva dirección
    @Override
    public DireccionDto guardar(DireccionDto dto) {

        Ciudad ciudad = ciudadRepository.findById(dto.getIdCiudad())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la ciudad con ID: " + dto.getIdCiudad()));

        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario con ID: " + dto.getIdUsuario()));

        Direccion direccion = direccionMapper.toEntidad(dto);
        direccion.setIdDir(null);
        direccion.setCiudad(ciudad);
        direccion.setUsuario(usuario);

        return direccionMapper.toDto(
                direccionRepository.save(direccion));
    }

    // 2. Listar todas las direcciones
    @Override
    public List<DireccionDto> listarTodos() {

        return direccionRepository.findAll()
                .stream()
                .map(direccionMapper::toDto)
                .toList();
    }

    // Listar direcciones por usuario
    @Override
    public List<DireccionDto> listarPorUsuario(Long idUsuario) {

        return direccionRepository.findByUsuario_IdUsuario(idUsuario)
                .stream()
                .map(direccionMapper::toDto)
                .toList();
    }

    // 3. Consultar dirección por ID
    @Override
    public DireccionDto buscarPorId(Long id) {

        Direccion direccion = direccionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la dirección con ID: " + id));

        return direccionMapper.toDto(direccion);
    }

    // 4. Actualizar dirección
    @Override
    public DireccionDto actualizar(Long id, DireccionDto dto) {

        Direccion direccionExistente = direccionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la dirección con ID: " + id));

        Ciudad ciudad = ciudadRepository.findById(dto.getIdCiudad())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la ciudad con ID: " + dto.getIdCiudad()));

        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario con ID: " + dto.getIdUsuario()));

        Direccion direccion = direccionMapper.toEntidad(dto);

        direccionExistente.setDirecExac(direccion.getDirecExac());
        direccionExistente.setBarrio(direccion.getBarrio());
        direccionExistente.setCodPost(direccion.getCodPost());
        direccionExistente.setCiudad(ciudad);
        direccionExistente.setUsuario(usuario);

        return direccionMapper.toDto(
                direccionRepository.save(direccionExistente));
    }

    // 5. Eliminar dirección
    @Override
    public void eliminar(Long id) {

        Direccion direccion = direccionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró la dirección con ID: " + id));

        direccionRepository.delete(direccion);
    }
}