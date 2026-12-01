package com.electromechanic.service_horario.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data 
@Entity 
@Table (name = "horario")
public class Horario {
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    private Long idEmpleado;
    private LocalDateTime fechaHoraEntrada;
    private LocalDateTime fechaHoraSalida;
    private Double latitudEntrada;
    private Double longitudEntrada;
    private String direccionEntrada;
    private Double precisionEntrada;
    private Double latitudSalida;
    private Double longitudSalida;
    private String direccionSalida;
    private Double precisionSalida;
    public Horario() {
    }

}
