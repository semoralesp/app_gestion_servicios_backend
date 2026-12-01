package com.electromechanic.service_perfil.dto;
import lombok.Data;

@Data 
public class Perfildto {
    private Long id;
    private String rut;
    private String telefono;
    private String nombre;
    private String apellidos;
    private String email;

    public Perfildto() {
    }

}
