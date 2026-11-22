package com.electromechanic.service_usuario.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.electromechanic.service_usuario.dto.UsuarioRegistro;
import com.electromechanic.service_usuario.service.UsuarioService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import com.electromechanic.service_usuario.dto.UsuarioMostrar;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import com.electromechanic.service_usuario.dto.UsuarioEditar;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Long registrarUsuario(@Valid @RequestBody UsuarioRegistro request) {
        return usuarioService.registrarUsuario(request);
    }

    @GetMapping
    public List<UsuarioMostrar> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    @GetMapping("/{id}")
    public UsuarioMostrar buscarUsuario(@PathVariable Long id) {
        return usuarioService.buscarUsuario(id);
    }

    @PutMapping("/{id}")
    public UsuarioMostrar editarUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioEditar request) {
        return usuarioService.editarUsuario(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
    }
}
