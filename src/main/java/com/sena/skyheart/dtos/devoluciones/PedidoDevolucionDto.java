
package com.sena.skyheart.dtos.devoluciones;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PedidoDevolucionDto {

    private Integer idPedidoDevolucion;
    private String motivoDevolucion;

}
