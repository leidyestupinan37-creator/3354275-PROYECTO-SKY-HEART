
package com.sena.skyheart.controllers.pedidos;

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

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import com.sena.skyheart.dtos.pedidos.TrazabilidadPedidoDto;
import com.sena.skyheart.services.pedidos.TrazabilidadPedidoService;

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
@RequestMapping("/api/trazabilidad-pedido")
@RequiredArgsConstructor

@Tag(
    name = "Trazabilidad de pedidos",
    description = "Operaciones para consultar y gestionar el historial de trazabilidad de los pedidos en Sky Heart"
)
public class TrazabilidadPedidoController {

    private final TrazabilidadPedidoService trazabilidadPedidoService;

    // ==================================================
    // 1. LISTAR TODAS LAS TRAZABILIDADES
    // ==================================================

    @Operation(
        summary = "Listar todas las trazabilidades de pedidos",
        description = """
                Retorna una lista con todos los registros
                de trazabilidad de pedidos almacenados
                en el sistema.
                Si no existen registros, retorna una lista vacía.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Lista de trazabilidades consultada correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = TrazabilidadPedidoDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping
    public ResponseEntity<List<TrazabilidadPedidoDto>> listarTodos() {
        return ResponseEntity.ok(trazabilidadPedidoService.listarTodos());
    }

    // ==================================================
    // 2. BUSCAR TRAZABILIDAD POR ID
    // ==================================================

    @Operation(
        summary = "Buscar trazabilidad por ID",
        description = """
                Permite consultar un registro de trazabilidad
                mediante su identificador único.
                El ID se recibe directamente en la URL.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Registro de trazabilidad encontrado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TrazabilidadPedidoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Registro de trazabilidad no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<TrazabilidadPedidoDto> buscarPorId(
            @Parameter(description = "Identificador único del registro de trazabilidad", example = "1")
            @PathVariable Integer id) {
        return ResponseEntity.ok(trazabilidadPedidoService.buscarPorId(id));
    }

    // ==================================================
    // 3. BUSCAR TRAZABILIDAD POR PEDIDO
    // ==================================================

    @Operation(
        summary = "Consultar trazabilidad por pedido",
        description = """
                Permite consultar todos los registros de
                trazabilidad asociados a un pedido específico
                mediante el identificador del pedido.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Trazabilidades del pedido consultadas correctamente",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = TrazabilidadPedidoDto.class)
                )
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador del pedido inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "No se encontraron registros de trazabilidad para el pedido"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<List<TrazabilidadPedidoDto>> buscarPorPedido(
            @Parameter(description = "Identificador del pedido del que se desea consultar la trazabilidad", example = "1")
            @PathVariable Integer idPedido) {
        return ResponseEntity.ok(trazabilidadPedidoService.buscarPorPedido(idPedido));
    }

    // ==================================================
    // 4. REGISTRAR TRAZABILIDAD
    // ==================================================

    @Operation(
        summary = "Registrar trazabilidad de pedido",
        description = """
                Permite registrar un nuevo movimiento o evento
                en la trazabilidad de un pedido.
                Recibe la información mediante el cuerpo
                de la solicitud HTTP.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "201",
            description = "Registro de trazabilidad creado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TrazabilidadPedidoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada inválidos"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PostMapping
    public ResponseEntity<TrazabilidadPedidoDto> guardar(
            @Parameter(description = "Datos del registro de trazabilidad que se desea crear")
            @Valid @RequestBody TrazabilidadPedidoDto dto) {
        TrazabilidadPedidoDto creado = trazabilidadPedidoService.guardar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    // ==================================================
    // 5. ACTUALIZAR TRAZABILIDAD
    // ==================================================

    @Operation(
        summary = "Actualizar registro de trazabilidad",
        description = """
                Permite modificar un registro de trazabilidad
                existente mediante su identificador.
                El ID se recibe en la URL y los nuevos datos
                se envían en el cuerpo de la solicitud.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "200",
            description = "Registro de trazabilidad actualizado correctamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = TrazabilidadPedidoDto.class)
            )
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Datos de entrada o identificador inválidos"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Registro de trazabilidad no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<TrazabilidadPedidoDto> actualizar(
            @Parameter(description = "Identificador del registro de trazabilidad que se desea actualizar", example = "1")
            @PathVariable Integer id,
            @Parameter(description = "Datos actualizados del registro de trazabilidad")
            @Valid @RequestBody TrazabilidadPedidoDto dto) {
        return ResponseEntity.ok(trazabilidadPedidoService.actualizar(id, dto));
    }

    // ==================================================
    // 6. ELIMINAR TRAZABILIDAD
    // ==================================================

    @Operation(
        summary = "Eliminar registro de trazabilidad",
        description = """
                Permite eliminar un registro de trazabilidad
                mediante su identificador único.
                El ID se recibe directamente en la URL.
                """
    )
    @ApiResponses(value = {

        @ApiResponse(
            responseCode = "204",
            description = "Registro de trazabilidad eliminado correctamente. No retorna contenido."
        ),

        @ApiResponse(
            responseCode = "400",
            description = "Identificador inválido"
        ),

        @ApiResponse(
            responseCode = "404",
            description = "Registro de trazabilidad no encontrado"
        ),

        @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor"
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "Identificador del registro de trazabilidad que se desea eliminar", example = "1")
            @PathVariable Integer id) {
        trazabilidadPedidoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
