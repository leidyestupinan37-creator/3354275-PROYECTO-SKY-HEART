package com.sena.skyheart.servicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.skyheart.dtos.AdministradorDto;
import com.sena.skyheart.mappers.AdministradorMapper;
import com.sena.skyheart.models.auth.UsuarioAuth;
import com.sena.skyheart.models.usuario.Administrador;
import com.sena.skyheart.repository.AdministradorRepository;
import com.sena.skyheart.repository.UsuarioAuthRepository;
import com.sena.skyheart.services.AdministradorService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdministradorServiceImpl implements AdministradorService {

    private final AdministradorRepository administradorRepository;
    private final UsuarioAuthRepository usuarioAuthRepository;
    private final AdministradorMapper administradorMapper;

    @Override
    @Transactional
    public AdministradorDto guardar(AdministradorDto dto) {
        Administrador entidad = administradorMapper.toEntidad(dto);
        Administrador guardado = administradorRepository.save(entidad);

        UsuarioAuth auth = UsuarioAuth.builder()
                .usuario(guardado)
                .user(dto.getCorre())
                .habilitado(true)
                .intentosFallidos(0)
                .build();

        usuarioAuthRepository.save(auth);
        return administradorMapper.toDto(guardado);
    }

    @Override
    @Transactional
    public List<AdministradorDto> guardarTodos(List<AdministradorDto> dtos) {
        return dtos.stream()
                .map(this::guardar)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdministradorDto> listarTodos() {
        return administradorRepository.findAll().stream()
                .map(administradorMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AdministradorDto buscarPorId(long id) {
        Administrador entidad = administradorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrador no encontrado con id: " + id));
        return administradorMapper.toDto(entidad);
    }

    @Override
    @Transactional
    public AdministradorDto actualizar(Long id, AdministradorDto dto) {
        Administrador existente = administradorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrador no encontrado con id: " + id));

        Administrador actualizada = administradorMapper.toEntidad(dto);
        actualizada.setId(existente.getId());
        Administrador guardada = administradorRepository.save(actualizada);

        usuarioAuthRepository.findById(existente.getId()).ifPresent(auth -> {
            if (dto.getCorre() != null && !dto.getCorre().isBlank()) {
                auth.setUser(dto.getCorre());
            }

            usuarioAuthRepository.save(auth);
        });

        return administradorMapper.toDto(guardada);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Administrador existente = administradorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrador no encontrado con id: " + id));

        usuarioAuthRepository.findById(existente.getId()).ifPresent(usuarioAuthRepository::delete);
        administradorRepository.delete(existente);
    }
}