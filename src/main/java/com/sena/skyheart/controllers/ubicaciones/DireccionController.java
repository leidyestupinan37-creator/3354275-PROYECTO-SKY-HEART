
package com.sena.skyheart.controllers.ubicaciones;

import com.sena.skyheart.dtos.ubicaciones.DireccionDto;
import com.sena.skyheart.services.ubicaciones.DireccionService;

import jakarta.validation.Valid;
import java.util.List;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
@RequestMapping("/api/direcciones")
@RequiredArgsConstructor

@Tag(
    name = "Direcciones",
    description = "Operaciones para registrar, consultar, actualizar y eliminar direcciones"
)
public class DireccionController {

    private final DireccionService direccionService;

    // ==================================================
    // 1. REGISTRAR NUEVA DIRECCIÓN
    // ==================================================

    @Operation(
        summary = "Registrar una nueva dirección",
        description = """
                Permite registrar una nueva dirección en el sistema.
                Recibe los datos de la dirección mediante el cuerpo
                de la solicitud y valida la información enviada.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Dirección registrada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DireccionDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de la dirección inválidos"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<DireccionDto> guardar(
            @Parameter(description = "Datos de la dirección que se desea registrar")
            @Valid @RequestBody DireccionDto direccionDto) {

        DireccionDto direccionGuardada = direccionService.guardar(direccionDto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(direccionGuardada);
    }

    // ==================================================
    // 2. LISTAR TODAS LAS DIRECCIONES
    // ==================================================

    @Operation(
        summary = "Listar todas las direcciones",
        description = """
                Retorna una lista con todas las direcciones
                registradas en el sistema.
                Si no existen direcciones, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de direcciones consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = DireccionDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<DireccionDto>> listarTodos() {
        return ResponseEntity.ok(direccionService.listarTodos());
    }

    // ==================================================
    // 3. CONSULTAR DIRECCIÓN POR ID
    // ==================================================

    @Operation(
        summary = "Consultar dirección por ID",
        description = """
                Permite buscar una dirección mediante su
                identificador único.
                El identificador se envía dentro del cuerpo
                de la solicitud en el atributo idDireccion.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Dirección encontrada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DireccionDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador de dirección inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Dirección no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping("/buscar")
    public ResponseEntity<DireccionDto> consultaIdPost(
            @Parameter(description = "DTO que contiene el identificador de la dirección que se desea consultar")
            @RequestBody DireccionDto dto) {

        DireccionDto encontrada = direccionService.buscarPorId(dto.getIdDireccion());

        return ResponseEntity.ok(encontrada);
    }

    // ==================================================
    // 4. ACTUALIZAR DIRECCIÓN
    // ==================================================

    @Operation(
        summary = "Actualizar una dirección",
        description = """
                Permite modificar la información de una dirección
                existente mediante su identificador.
                Recibe los nuevos datos de la dirección en el cuerpo
                de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Dirección actualizada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = DireccionDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de la dirección inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Dirección no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/actualizar")
    public ResponseEntity<DireccionDto> actualizar(
            @Parameter(description = "Datos de la dirección que se desea actualizar")
            @Valid @RequestBody DireccionDto dto) {

        DireccionDto direccionActualizada =
                direccionService.actualizar(dto.getIdDireccion(), dto);

        return ResponseEntity.ok(direccionActualizada);
    }

    // ==================================================
    // 5. ELIMINAR DIRECCIÓN
    // ==================================================

    @Operation(
        summary = "Eliminar una dirección",
        description = """
                Permite eliminar una dirección registrada
                mediante su identificador único.
                El identificador se envía en el cuerpo
                de la solicitud dentro del atributo idDireccion.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Dirección eliminada correctamente",
            content = @Content(
                mediaType = "text/plain",
                schema = @Schema(
                    type = "string",
                    example = "Dirección eliminada correctamente"
                )
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador de dirección inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Dirección no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/eliminar")
    public ResponseEntity<String> delete(
            @Parameter(description = "DTO que contiene el identificador de la dirección que se desea eliminar")
            @RequestBody DireccionDto dto) {

        direccionService.eliminar(dto.getIdDireccion());

        return ResponseEntity.ok("Dirección eliminada correctamente");
    }
}
