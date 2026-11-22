package com.electromechanic.service_perfil.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.electromechanic.service_perfil.dto.Perfildto;
import com.electromechanic.service_perfil.service.PerfilService;

@RestController
@RequestMapping("/perfil")
public class PerfilController {
    @Autowired
    private PerfilService PerfilService;

    @GetMapping("/{idEmpleado}")
    public Perfildto obtenerPerfil(@PathVariable Long idEmpleado) {
        return PerfilService.obtenerPerfil(idEmpleado);
    }

}
