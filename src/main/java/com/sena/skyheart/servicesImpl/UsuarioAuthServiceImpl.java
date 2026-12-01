
package com.sena.skyheart.servicesImpl;

import com.sena.skyheart.dtos.UsuarioAuthCreateDto;
import com.sena.skyheart.dtos.UsuarioAuthResponseDto;
import com.sena.skyheart.dtos.LoginRequestDto;
import com.sena.skyheart.models.auth.UsuarioAuth;
import com.sena.skyheart.repository.UsuarioAuthRepository;
import com.sena.skyheart.services.UsuarioAuthService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioAuthServiceImpl implements UsuarioAuthService {

    private final UsuarioAuthRepository usuarioAuthRepository;

    // 1. Registrar usuario de autenticación
    @Override
    public UsuarioAuthResponseDto guardar(UsuarioAuthCreateDto dto) {

        // Pendiente: encriptar contraseña y asignar roles.
        throw new UnsupportedOperationException(
                "Falta implementar la creación de UsuarioAuth");
    }

    // 2. Listar todos los usuarios de autenticación
    @Override
    public List<UsuarioAuthResponseDto> listarTodos() {

        // Pendiente: conversión mediante mapper.
        throw new UnsupportedOperationException(
                "Falta implementar el listado de UsuarioAuth");
    }

    // 3. Consultar usuario de autenticación por ID
    @Override
    public UsuarioAuthResponseDto buscarPorId(Long id) {

        UsuarioAuth usuarioAuth = usuarioAuthRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No se encontró el usuario de autenticación con ID: " + id));

        // Pendiente: conversión mediante mapper.
        throw new UnsupportedOperationException(
                "Falta implementar la conversión de UsuarioAuth");
    }

    // 4. Iniciar sesión
    @Override
    public UsuarioAuthResponseDto login(LoginRequestDto request) {

        // Pendiente: validar credenciales y contraseña.
        throw new UnsupportedOperationException(
                "Falta implementar el inicio de sesión");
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
