
package com.sena.skyheart.controllers.usuarios;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.skyheart.dtos.usuarios.AdministradorDto;
import com.sena.skyheart.services.usuarios.AdministradorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

// Documentación Swagger - OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/administradores")
@RequiredArgsConstructor

@Tag(
    name = "Administradores",
    description = "Operaciones para registrar, consultar, actualizar y eliminar administradores del sistema"
)
public class AdministradorController {

    private final AdministradorService administradorService;

    // ==================================================
    // 1. GUARDAR ADMINISTRADOR
    // ==================================================

    @Operation(
        summary = "Registrar un administrador",
        description = """
                Permite registrar un nuevo administrador en el sistema.
                Recibe los datos del administrador mediante el cuerpo
                de la solicitud y valida la información enviada.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Administrador registrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = AdministradorDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos del administrador inválidos"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<AdministradorDto> Guardar(
            @Parameter(description = "Datos del administrador que se desea registrar")
            @Valid @RequestBody AdministradorDto administradorDto) {

        AdministradorDto administradorGuardado = administradorService.guardar(administradorDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(administradorGuardado);
    }

    // ==================================================
    // 2. LISTAR ADMINISTRADORES
    // ==================================================

    @Operation(
        summary = "Listar todos los administradores",
        description = """
                Retorna una lista con todos los administradores
                registrados en el sistema.
                Si no existen administradores, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de administradores consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = AdministradorDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<AdministradorDto>> ListarTodos() {
        return ResponseEntity.ok(administradorService.listarTodos());
    }

    // ==================================================
    // 3. CONSULTAR ADMINISTRADOR POR ID
    // ==================================================

    @Operation(
        summary = "Consultar administrador por ID",
        description = """
                Permite buscar un administrador mediante su
                identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo id.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Administrador encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = AdministradorDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del administrador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Administrador no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<AdministradorDto> consultarIdPost(
            @Parameter(description = "DTO que contiene el identificador del administrador que se desea consultar")
            @RequestBody AdministradorDto dto) {

        AdministradorDto encontrado = administradorService.buscarPorId(dto.getId());

        return ResponseEntity.ok(encontrado);
    }

    // ==================================================
    // 4. ACTUALIZAR ADMINISTRADOR
    // ==================================================

    @Operation(
        summary = "Actualizar administrador",
        description = """
                Permite modificar la información de un administrador
                existente mediante su identificador.
                Recibe los nuevos datos del administrador
                en el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Administrador actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = AdministradorDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos del administrador inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Administrador no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<AdministradorDto> update(
            @Parameter(description = "Datos del administrador que se desea actualizar")
            @RequestBody AdministradorDto administradorDto) {

        AdministradorDto administradorActualizado = administradorService.actualizar(
                administradorDto.getId(), administradorDto);

        return ResponseEntity.ok(administradorActualizado);
    }

    // ==================================================
    // 5. ELIMINAR ADMINISTRADOR
    // ==================================================

    @Operation(
        summary = "Eliminar administrador",
        description = """
                Permite eliminar un administrador registrado
                mediante su identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo id.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Administrador eliminado correctamente",
            content = @Content(
                mediaType = "text/plain",
                schema = @Schema(
                    type = "string",
                    example = "Administrador eliminado correctamente"
                )
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del administrador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Administrador no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @Parameter(description = "DTO que contiene el identificador del administrador que se desea eliminar")
            @RequestBody AdministradorDto administradorDto) {

        administradorService.eliminar(administradorDto.getId());

        return ResponseEntity.ok("Administrador eliminado correctamente");
    }
}
