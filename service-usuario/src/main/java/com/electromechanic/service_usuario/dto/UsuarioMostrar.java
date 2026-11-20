package com.electromechanic.service_usuario.dto;

import com.electromechanic.service_usuario.model.Usuario;
import lombok.Data;

@Data
public class UsuarioMostrar {
    private Long id;
    private String rut;
    private String telefono;
    private String nombre;
    private String apellidos;
    private String email;
    private boolean admin;

    public UsuarioMostrar(Usuario usuario) {
        this.id = usuario.getId();
        this.rut = usuario.getRut();
        this.telefono = usuario.getTelefono();
        this.nombre = usuario.getNombre();
        this.apellidos = usuario.getApellidos();
        this.email = usuario.getEmail();
        this.admin = usuario.isAdmin();
    }
}
