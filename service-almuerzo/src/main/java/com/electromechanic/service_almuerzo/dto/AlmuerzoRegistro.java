package com.electromechanic.service_almuerzo.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Digits;
import lombok.Data;

@Data
public class AlmuerzoRegistro {
    @NotNull
    @Positive
    private Long idEmpleado;

    @NotBlank
    @Size(max = 255)
    private String nombreLocal;

    @NotBlank
    @Size(max = 255)
    private String descripcion;

    @NotNull
    @Positive(message = "El costo debe ser mayor a cero")
    @Digits(integer = 10, fraction = 0)
    @Max(2147483647)
    private BigDecimal costo;
}