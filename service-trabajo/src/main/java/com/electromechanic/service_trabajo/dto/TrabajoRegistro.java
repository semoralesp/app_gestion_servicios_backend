package com.electromechanic.service_trabajo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TrabajoRegistro {

    @NotNull
    @Positive
    private Long idEmpleado;

    @NotBlank
    @Size(max = 255)
    private String nombreTrabajo;

    @NotBlank
    @Size(max = 255)
    private String descripcion;

    @NotBlank
    private String estado;
}