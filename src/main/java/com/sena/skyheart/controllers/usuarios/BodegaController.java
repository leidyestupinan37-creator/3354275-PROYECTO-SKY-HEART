
package com.sena.skyheart.controllers.usuarios;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sena.skyheart.dtos.usuarios.BodegaDto;
import com.sena.skyheart.services.usuarios.BodegaService;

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
@RequestMapping("/api/bodegas")
@RequiredArgsConstructor

@Tag(
    name = "Bodegas",
    description = "Operaciones para registrar, consultar, actualizar y eliminar bodegas del sistema"
)
public class BodegaController {

    private final BodegaService bodegaService;

    // ==================================================
    // 1. REGISTRAR UNA NUEVA BODEGA
    // ==================================================

    @Operation(
        summary = "Registrar una nueva bodega",
        description = """
                Permite registrar una nueva bodega en el sistema.
                Recibe los datos de la bodega mediante el cuerpo
                de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Bodega registrada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = BodegaDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de la bodega inválidos"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<BodegaDto> guardar(
            @Parameter(description = "Datos de la bodega que se desea registrar")
            @RequestBody BodegaDto bodegaDto) {

        BodegaDto respuesta = bodegaService.guardar(bodegaDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    // ==================================================
    // 2. LISTAR TODAS LAS BODEGAS
    // ==================================================

    @Operation(
        summary = "Listar todas las bodegas",
        description = """
                Retorna una lista con todas las bodegas
                registradas en el sistema.
                Si no existen bodegas, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de bodegas consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = BodegaDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<BodegaDto>> listarTodos() {
        return ResponseEntity.ok(bodegaService.listarTodos());
    }

    // ==================================================
    // 3. CONSULTAR BODEGA POR ID
    // ==================================================

    @Operation(
        summary = "Consultar bodega por ID",
        description = """
                Permite buscar una bodega mediante su
                identificador único.
                El ID se recibe directamente en la URL.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Bodega encontrada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = BodegaDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador de bodega inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Bodega no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<BodegaDto> buscarPorId(
            @Parameter(description = "Identificador único de la bodega", example = "1")
            @PathVariable Long id) {

        return ResponseEntity.ok(bodegaService.buscarPorId(id));
    }

    // ==================================================
    // 4. ACTUALIZAR BODEGA
    // ==================================================

    @Operation(
        summary = "Actualizar una bodega",
        description = """
                Permite modificar la información de una bodega
                existente mediante su identificador.
                El ID se recibe en la URL y los nuevos datos
                se envían en el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Bodega actualizada correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = BodegaDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de la bodega o identificador inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Bodega no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<BodegaDto> actualizar(
            @Parameter(description = "Identificador de la bodega que se desea actualizar", example = "1")
            @PathVariable Long id,
            @Parameter(description = "Datos actualizados de la bodega")
            @RequestBody BodegaDto bodegaDto) {

        return ResponseEntity.ok(bodegaService.actualizar(id, bodegaDto));
    }

    // ==================================================
    // 5. ELIMINAR BODEGA
    // ==================================================

    @Operation(
        summary = "Eliminar una bodega",
        description = """
                Permite eliminar una bodega registrada
                mediante su identificador único.
                El ID se recibe directamente en la URL.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "204",
            description = "Bodega eliminada correctamente. No retorna contenido."
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador de bodega inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Bodega no encontrada"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Identificador de la bodega que se desea eliminar", example = "1")
            @PathVariable Long id) {

        bodegaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
