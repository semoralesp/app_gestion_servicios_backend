package com.electromechanic.service_usuario.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UsuarioRegistro {
    @NotBlank
    private String rut;

    @NotBlank
    @Pattern(
        regexp = "^9\\d{8}$",
        message = "El telefono debe tener 9 digitos y comenzar con 9"
    )
    private String telefono;

    @NotBlank
    @Size(max = 25, message = "El nombre no puede superar los 25 caracteres")
    @Pattern(
        regexp = "^[a-záéíóúüñA-ZÁÉÍÓÚÜÑ ]+$",
        message = "El nombre solo puede contener letras y espacios"
    )
    private String nombre;

    @NotBlank
    @Size(max = 50, message = "Los apellidos no pueden superar los 50 caracteres")
    @Pattern(
        regexp = "^[a-záéíóúüñA-ZÁÉÍÓÚÜÑ ]+$",
        message = "Los apellidos solo pueden contener letras y espacios"
    )
    private String apellidos;

    @NotBlank
    @Email
    @Size(max = 100, message = "El correo no puede superar los 100 caracteres")
    @Pattern(
        regexp = "^[A-Za-z0-9._%+-]+@electromechanic\\.cl$",
        message = "El correo debe pertenecer a @electromechanic.cl"
    )
    private String email;
}