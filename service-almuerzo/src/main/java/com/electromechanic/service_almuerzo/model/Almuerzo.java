package com.electromechanic.service_almuerzo.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "almuerzos")
public class Almuerzo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long idEmpleado;
    private String nombreLocal;
    private String descripcion;
    private BigDecimal costo;
    private LocalDate fecha;

    public Almuerzo() {
    }

}
