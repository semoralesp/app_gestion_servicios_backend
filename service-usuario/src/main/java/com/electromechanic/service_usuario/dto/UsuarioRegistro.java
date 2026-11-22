package com.electromechanic.service_usuario.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class UsuarioRegistro {
    @NotBlank
    private String rut;

    @NotBlank
    private String telefono;

    @NotBlank
    private String nombre;

    @NotBlank
    private String apellidos;

    @NotBlank
    @Email
    @Pattern(
        regexp = "^[A-Za-z0-9._%+-]+@electromechanic\\.cl$",
        message = "El correo debe pertenecer a @electromechanic.cl"
    )
    private String email;
}