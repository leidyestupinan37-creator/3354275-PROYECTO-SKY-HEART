
package com.sena.skyheart.services.auth;

import java.util.List;

import com.sena.skyheart.dtos.auth.LoginRequestDto;
import com.sena.skyheart.dtos.auth.RegistroClienteDto;
import com.sena.skyheart.dtos.auth.UsuarioAuthCreateDto;
import com.sena.skyheart.dtos.auth.UsuarioAuthResponseDto;

public interface UsuarioAuthService {

    // Registrar un nuevo usuario de autenticación
    UsuarioAuthResponseDto guardar(UsuarioAuthCreateDto usuarioAuthCreateDTO);

    // Registrar cliente nuevo junto con sus credenciales de acceso
    UsuarioAuthResponseDto registrarCliente(RegistroClienteDto dto);

    // Listar todos los usuarios de autenticación
    List<UsuarioAuthResponseDto> listarTodos();

    // Consultar usuario de autenticación por ID
    UsuarioAuthResponseDto buscarPorId(Long id);

    // Iniciar sesión
    UsuarioAuthResponseDto login(LoginRequestDto request);

    // Eliminar usuario de autenticación
    void eliminar(Long id);

    // Solicitar recuperación de contraseña
    void solicitarRecuperacion(String correo);

    // Verificar código de recuperación
    void verificarCodigo(String correo, String codigo);

    // Restablecer contraseña
    void restablecerPassword(
            String correo,
            String codigo,
            String nuevaPassword);
}
