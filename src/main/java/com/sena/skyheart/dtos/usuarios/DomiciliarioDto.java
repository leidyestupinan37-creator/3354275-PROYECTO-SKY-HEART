
package com.sena.skyheart.dtos.usuarios;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
public class DomiciliarioDto {

    private Long domiciliario;

    @NotBlank(message = "La zona de entrega es obligatoria")
    @Size(max = 100, message = "La zona de entrega no puede superar los 100 caracteres")
    private String zonaEntrega;

}
