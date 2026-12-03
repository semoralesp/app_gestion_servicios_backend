package com.electromechanic.service_horario.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import com.electromechanic.service_horario.model.Horario;
import com.electromechanic.service_horario.service.HorarioService;

@RestController
@RequestMapping("/horarios")
public class HorarioController {

    @Autowired
    private HorarioService horarioService;

    @PostMapping("/entrada")
    public Horario registrarEntrada(
            @RequestParam Long idEmpleado,
            @RequestParam(required = false) Double latitud,
            @RequestParam(required = false) Double longitud,
            @RequestParam(required = false) String direccion,
            @RequestParam(required = false) Double precision,
            Authentication autenticacion) {
        validarAcceso(idEmpleado, autenticacion, false);
        return horarioService.registrarEntrada(
                idEmpleado, latitud, longitud, direccion, precision);
    }

    @PostMapping("/salida")
    public Horario registrarSalida(
            @RequestParam Long idEmpleado,
            @RequestParam(required = false) Double latitud,
            @RequestParam(required = false) Double longitud,
            @RequestParam(required = false) String direccion,
            @RequestParam(required = false) Double precision,
            Authentication autenticacion) {
        validarAcceso(idEmpleado, autenticacion, false);
        return horarioService.registrarSalida(
                idEmpleado, latitud, longitud, direccion, precision);
    }

    @GetMapping
    public List<Horario> obtenerHorarios(
            @RequestParam(required = false) Long idEmpleado,
            Authentication autenticacion) {
        Long idUsuario = (Long) autenticacion.getPrincipal();
        boolean admin = autenticacion.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
        if (idEmpleado == null) {
            if (!admin) {
                return horarioService.obtenerHorarios(idUsuario);
            }
            return horarioService.obtenerHorarios(null);
        }
        validarAcceso(idEmpleado, autenticacion, true);
        return horarioService.obtenerHorarios(idEmpleado);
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