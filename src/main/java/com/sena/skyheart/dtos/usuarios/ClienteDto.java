
package com.sena.skyheart.dtos.usuarios;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@SuperBuilder

public class ClienteDto extends UsuarioDto {

    private Integer tipoClienteId;
    private String tipoClienteNombre;

}
