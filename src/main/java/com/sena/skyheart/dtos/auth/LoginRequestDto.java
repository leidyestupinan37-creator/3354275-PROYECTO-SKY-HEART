package com.sena.skyheart.dtos.auth;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDto {

    @NotBlank(message = "El usuario es obligatorio")
    private String user;

    @NotBlank(message = "La contraseña es obligatoria")
    private String pass;
}