package com.sena.skyheart.dtos.pedidos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class TrazabilidadPedidoDto {
    private Integer idTrazabilidad;
    private LocalDateTime fechaCambio;

    @Column(name = "observacion", length = 255)
    private String observacion;

    @Column(name = "ubicacion_actual", length = 120)
    private String ubicacionActual;

    @NotNull(message = "El pedido es obligatorio")
    private Integer idPedido;

    @NotNull(message = "El estado del pedido es obligatorio")
    private Integer idEstadoPedido;
}
