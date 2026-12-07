package com.sena.skyheart.dtos.ubicaciones;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class DireccionDto {

    private Long idDireccion;

    @NotBlank(message = "La dirección exacta es obligatoria")
    @Size(min = 5, max = 150)
    private String direccionExacta;

    @Size(max = 80)
    private String barrio;

    @Size(max = 20)
    private String codigoPostal;

    @NotNull(message = "La ciudad es obligatoria")
    private String idCiudad;

    @NotNull(message = "El usuario es obligatorio")
    private Long idUsuario;

    // Solo para respuestas (lectura)
    private String nombreCiudad;
}