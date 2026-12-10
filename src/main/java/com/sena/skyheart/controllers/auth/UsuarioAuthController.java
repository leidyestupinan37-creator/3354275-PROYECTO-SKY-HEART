
package com.sena.skyheart.controllers.auth;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.skyheart.dtos.auth.LoginRequestDto;
import com.sena.skyheart.dtos.auth.RegistroClienteDto;
import com.sena.skyheart.dtos.auth.UsuarioAuthCreateDto;
import com.sena.skyheart.dtos.auth.UsuarioAuthResponseDto;
import com.sena.skyheart.dtos.auth.RecuperarPasswordDto;
import com.sena.skyheart.dtos.auth.VerificarCodigoDto;
import com.sena.skyheart.dtos.auth.RestablecerPasswordDto;
import com.sena.skyheart.services.auth.UsuarioAuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuarios-auth")
@RequiredArgsConstructor

@Tag(
    name = "Autenticación",
    description = "Operaciones para el registro, inicio de sesión y recuperación de contraseña de Sky Heart"
)
public class UsuarioAuthController {

    private final UsuarioAuthService usuarioAuthService;

    // ==================================================
    // 1. REGISTRAR CREDENCIALES DE USUARIO
    // ==================================================

    @Operation(
        summary = "Registrar credenciales de usuario",
        description = """
                Permite registrar las credenciales de acceso
                de un usuario en el sistema Sky Heart.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Credenciales registradas correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = UsuarioAuthResponseDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos o usuario no permitido"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/registro")
    public ResponseEntity<?> crear(@RequestBody UsuarioAuthCreateDto dto) {

        try {
            UsuarioAuthResponseDto respuesta = usuarioAuthService.guardar(dto);

            return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ==================================================
    // 2. REGISTRAR CLIENTE NUEVO
    // ==================================================

    @Operation(
        summary = "Registrar cliente nuevo",
        description = """
                Permite registrar un nuevo cliente en el sistema Sky Heart,
                creando su perfil y sus credenciales de acceso con el rol CLIENTE.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Cliente registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = UsuarioAuthResponseDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos o correo ya registrado"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Rol o recurso relacionado no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/registro-cliente")
    public ResponseEntity<?> registrarCliente(@RequestBody RegistroClienteDto dto) {

        try {
            UsuarioAuthResponseDto respuesta =
                    usuarioAuthService.registrarCliente(dto);

            return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());

        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // ==================================================
    // 3. INICIAR SESIÓN
    // ==================================================

    @Operation(
        summary = "Iniciar sesión",
        description = """
                Permite a un usuario iniciar sesión en Sky Heart
                mediante sus credenciales.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Inicio de sesión exitoso",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = UsuarioAuthResponseDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "401",
            description = "Credenciales incorrectas"
        ),

        @ApiResponse(
            responseCode = "403",
            description = "Usuario bloqueado o sin permiso para ingresar"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto request) {

        try {
            UsuarioAuthResponseDto respuesta = usuarioAuthService.login(request);

            return ResponseEntity.ok(respuesta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(e.getMessage());

        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(e.getMessage());
        }
    }

    // ==================================================
    // 4. SOLICITAR CÓDIGO DE RECUPERACIÓN
    // ==================================================

    @Operation(
        summary = "Solicitar recuperación de contraseña",
        description = """
                Recibe el correo electrónico del usuario y envía
                un código de recuperación de seis dígitos.
                El código tiene una duración de diez minutos.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Solicitud procesada correctamente"
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Correo inválido"
        )
    })
    @PostMapping("/recuperar-password")
    public ResponseEntity<?> recuperarPassword(
            @RequestBody RecuperarPasswordDto dto) {

        try {
            usuarioAuthService.solicitarRecuperacion(dto.getCorreo());

            return ResponseEntity.ok(
                    Map.of(
                            "mensaje",
                            "Si el correo está registrado, recibirás un código de recuperación."
                    )
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ==================================================
    // 5. VERIFICAR CÓDIGO DE RECUPERACIÓN
    // ==================================================

    @Operation(
        summary = "Verificar código de recuperación",
        description = """
                Comprueba que el código enviado al correo
                sea correcto y que no haya expirado.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Código verificado correctamente"
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Código incorrecto o expirado"
        )
    })
    @PostMapping("/verificar-codigo")
    public ResponseEntity<?> verificarCodigo(
            @RequestBody VerificarCodigoDto dto) {

        try {
            usuarioAuthService.verificarCodigo(
                    dto.getCorreo(),
                    dto.getCodigo()
            );

            return ResponseEntity.ok(
                    Map.of("mensaje", "Código verificado correctamente")
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ==================================================
    // 6. RESTABLECER CONTRASEÑA
    // ==================================================

    @Operation(
        summary = "Restablecer contraseña",
        description = """
                Permite cambiar la contraseña del usuario
                cuando el código de recuperación es válido.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Contraseña restablecida correctamente"
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos inválidos o código incorrecto"
        )
    })
    @PostMapping("/restablecer-password")
    public ResponseEntity<?> restablecerPassword(
            @RequestBody RestablecerPasswordDto dto) {

        try {
            usuarioAuthService.restablecerPassword(
                    dto.getCorreo(),
                    dto.getCodigo(),
                    dto.getNuevaPassword()
            );

            return ResponseEntity.ok(
                    Map.of("mensaje", "Tu contraseña fue restablecida correctamente")
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
