package com.electromechanic.service_perfil.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import com.electromechanic.service_perfil.dto.Perfildto;
import com.electromechanic.service_perfil.service.PerfilService;

@RestController
@RequestMapping("/perfil")
public class PerfilController {

    @Autowired
    private PerfilService perfilService;

    @GetMapping("/{idEmpleado}")
    public Perfildto obtenerPerfil(
            @PathVariable Long idEmpleado,
            Authentication autenticacion) {
        Long idUsuario = (Long) autenticacion.getPrincipal();
        if (!idEmpleado.equals(idUsuario)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "No tiene permiso para acceder a este perfil");
        }
        return perfilService.obtenerPerfil(idEmpleado);
    }
}