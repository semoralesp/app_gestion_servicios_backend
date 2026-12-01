package com.electromechanic.service_almuerzo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import com.electromechanic.service_almuerzo.model.Almuerzo;
import com.electromechanic.service_almuerzo.service.AlmuerzoService;
import jakarta.validation.Valid;
import com.electromechanic.service_almuerzo.dto.AlmuerzoRegistro;

@RestController
@RequestMapping("/almuerzos")
public class AlmuerzoController {
    @Autowired
    private AlmuerzoService almuerzoService;

    @PostMapping
    public Almuerzo registrarAlmuerzo(
            @Valid @RequestBody AlmuerzoRegistro request,
            Authentication autenticacion) {
        validarAcceso(
                request.getIdEmpleado(),
                autenticacion,
                false
        );
        Almuerzo almuerzo = new Almuerzo();
        almuerzo.setIdEmpleado(request.getIdEmpleado());
        almuerzo.setNombreLocal(request.getNombreLocal().trim());
        almuerzo.setDescripcion(request.getDescripcion().trim());
        almuerzo.setCosto(request.getCosto());
        return almuerzoService.registrarAlmuerzo(almuerzo);
    }

    @GetMapping
    public List<Almuerzo> obtenerAlmuerzos(
            @RequestParam Long idEmpleado,
            Authentication autenticacion) {
        validarAcceso(idEmpleado, autenticacion, true);
        return almuerzoService.obtenerAlmuerzos(idEmpleado);
    }
    private void validarAcceso(
            Long idEmpleado,
            Authentication autenticacion,
            boolean permitirAdmin) {
        Long idUsuario = (Long) autenticacion.getPrincipal();
        boolean admin = autenticacion.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
        if (idEmpleado == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Debe indicar el empleado");
        }
        if (!idEmpleado.equals(idUsuario) && !(permitirAdmin && admin)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "No tiene permiso para acceder a estos registros");
        }
    }
}