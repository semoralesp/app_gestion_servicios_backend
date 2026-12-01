package com.electromechanic.service_trabajo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "fotos_trabajo")
public class FotoTrabajo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private Long idTrabajo;
    private String nombre;
    private String tipo;
    @Column(columnDefinition = "bytea", nullable = false)
    private byte[] imagen;
}