package com.sena.skyheart.services;

import java.util.List;

import com.sena.skyheart.dtos.LoginRequestDto;
import com.sena.skyheart.dtos.UsuarioAuthCreateDTO;
import com.sena.skyheart.dtos.UsuarioAuthResponseDto;

public interface UsuarioAuthService {

    // Registrar un nuevo usuario de autenticación
    UsuarioAuthResponseDto guardar(UsuarioAuthCreateDTO usuarioAuthCreateDTO);

    // Listar todos los usuarios de autenticación
    List<UsuarioAuthResponseDto> listarTodos();

    // Consultar usuario de autenticación por ID
    UsuarioAuthResponseDto buscarPorId(Long id);

    // Iniciar sesión
    UsuarioAuthResponseDto login(LoginRequestDto request);

    // Eliminar usuario de autenticación
    void eliminar(Long id);
}