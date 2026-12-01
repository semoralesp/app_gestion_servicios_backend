package com.electromechanic.service_trabajo.model;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "trabajos")
public class Trabajo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long idEmpleado;
    private String nombreTrabajo;
    private String descripcion;
    private String foto;
    private String estado;
    private LocalDate fecha;

    public Trabajo() {
    }

}
