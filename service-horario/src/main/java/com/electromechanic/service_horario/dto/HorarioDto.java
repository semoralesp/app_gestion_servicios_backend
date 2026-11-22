package com.electromechanic.service_horario.dto;
import java.time.LocalDateTime;
import lombok.Data;

@Data 
public class HorarioDto {
    private Long id;
    private Long idEmpleado;
    private LocalDateTime fechaHoraEntrada;
    private LocalDateTime fechaHoraSalida;

    public HorarioDto() {
    }

}
