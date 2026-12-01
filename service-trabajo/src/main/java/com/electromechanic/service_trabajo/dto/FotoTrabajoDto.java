package com.electromechanic.service_trabajo.dto;

public record FotoTrabajoDto (
        Long id,
        Long idTrabajo,
        String nombre,
        String tipo
) {
}