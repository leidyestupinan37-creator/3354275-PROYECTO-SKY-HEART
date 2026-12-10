
package com.sena.skyheart.dtos.auth;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VerificarCodigoDto {

    private String correo;

    private String codigo;
}
