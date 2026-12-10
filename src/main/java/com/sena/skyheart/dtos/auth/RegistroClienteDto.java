
package com.sena.skyheart.dtos.auth;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegistroClienteDto {
    private String nombreCompleto;
    private String fechaNacimiento;
    private String genero;
    private String tipoDocumento;
    private String numeroDocumento;
    private String correo;
    private String celular;
    private String direccion;
    private String barrio;
    private String localidad;
    private String ciudad;
    private String password;
}
