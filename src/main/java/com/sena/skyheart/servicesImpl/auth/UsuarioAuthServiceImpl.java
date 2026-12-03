
package com.sena.skyheart.servicesImpl.auth;

import com.sena.skyheart.dtos.auth.LoginRequestDto;
import com.sena.skyheart.dtos.auth.UsuarioAuthCreateDto;
import com.sena.skyheart.dtos.auth.UsuarioAuthResponseDto;
import com.sena.skyheart.mappers.auth.UsuarioAuthMapper;
import com.sena.skyheart.models.auth.Rol;
import com.sena.skyheart.models.auth.UsuarioAuth;
import com.sena.skyheart.models.auth.UsuarioAuthRol;
import com.sena.skyheart.models.auth.UsuarioAuthRolId;
import com.sena.skyheart.models.usuarios.Usuario;
import com.sena.skyheart.repository.auth.UsuarioAuthRepository;
import com.sena.skyheart.repository.auth.UsuarioAuthRolRepository;
import com.sena.skyheart.repository.usuarios.RolRepository;
import com.sena.skyheart.repository.usuarios.UsuarioRepository;
import com.sena.skyheart.services.auth.UsuarioAuthService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UsuarioAuthServiceImpl implements UsuarioAuthService {

    private final UsuarioAuthRepository usuarioAuthRepository;
    private final UsuarioAuthRolRepository usuarioAuthRolRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final UsuarioAuthMapper usuarioAuthMapper;
    private final PasswordEncoder passwordEncoder;

    // 1. Registrar usuario de autenticación
    @Override
    public UsuarioAuthResponseDto guardar(UsuarioAuthCreateDto dto) {

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario con ID: " + dto.getUsuarioId()));

        if (usuarioAuthRepository.existsByUsuario_Id(dto.getUsuarioId())) {
            throw new IllegalArgumentException(
                    "El usuario ya tiene credenciales registradas");
        }

        if (usuarioAuthRepository.existsByUser(dto.getUser())) {
            throw new IllegalArgumentException(
                    "El nombre de usuario ya está registrado");
        }

        if (dto.getRoles() == null || dto.getRoles().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe asignar al menos un rol");
        }

        UsuarioAuth usuarioAuth = UsuarioAuth.builder()
                .usuario(usuario)
                .user(dto.getUser())
                .pass(passwordEncoder.encode(dto.getPass()))
                .habilitado(dto.getHabilitado() == null || dto.getHabilitado())
                .intentosFallidos(0)
                .build();

        Set<UsuarioAuthRol> relaciones = new HashSet<>();

        for (String nombreRol : dto.getRoles()) {

            String nombre = nombreRol.trim().toUpperCase(Locale.ROOT);

            Rol rol = rolRepository.findByNombre(nombre)
                    .orElseThrow(() -> new EntityNotFoundException(
                            "No se encontró el rol: " + nombre));

            UsuarioAuthRol relacion = new UsuarioAuthRol();

            relacion.setId(new UsuarioAuthRolId(
                    usuario.getId(),
                    rol.getId()
            ));

            relacion.setUsuarioAuth(usuarioAuth);
            relacion.setRol(rol);
            relacion.setActivo(true);
            relacion.setFechaAsignacion(LocalDateTime.now());

            relaciones.add(relacion);
        }

        usuarioAuth.setRoles(relaciones);

        UsuarioAuth guardado = usuarioAuthRepository.save(usuarioAuth);

        return usuarioAuthMapper.toResponseDto(guardado);
    }

    // 2. Listar todos los usuarios de autenticación
    @Override
    public List<UsuarioAuthResponseDto> listarTodos() {
        throw new UnsupportedOperationException(
                "Pendiente implementar el listado");
    }

    // 3. Consultar usuario de autenticación por ID
    @Override
    public UsuarioAuthResponseDto buscarPorId(Long id) {
        throw new UnsupportedOperationException(
                "Pendiente implementar la consulta");
    }

    // 4. Iniciar sesión
    @Override
    public UsuarioAuthResponseDto login(LoginRequestDto request) {
        throw new UnsupportedOperationException(
                "Pendiente implementar el inicio de sesión");
    }

    // 5. Eliminar usuario de autenticación
    @Override
    public void eliminar(Long id) {

        UsuarioAuth usuarioAuth = usuarioAuthRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario de autenticación con ID: " + id));

        usuarioAuthRepository.delete(usuarioAuth);
    }
}
