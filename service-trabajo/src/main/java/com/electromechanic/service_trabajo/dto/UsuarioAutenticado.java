package com.electromechanic.service_trabajo.dto;

import lombok.Data;

@Data
public class UsuarioAutenticado {

    private Long id;
    private String nombre;
    private Boolean admin;

}