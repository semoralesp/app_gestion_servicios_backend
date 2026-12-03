package com.electromechanic.service_almuerzo.controller;

import com.electromechanic.service_almuerzo.dto.AlmuerzoRegistro;
import com.electromechanic.service_almuerzo.model.Almuerzo;
import com.electromechanic.service_almuerzo.service.AlmuerzoService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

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
            @RequestParam(required = false) Long idEmpleado,
            Authentication autenticacion) {
        Long idUsuario = (Long) autenticacion.getPrincipal();
        boolean admin = autenticacion.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
        if (idEmpleado == null) {
            if (!admin) {
                return almuerzoService.obtenerAlmuerzos(idUsuario);
            }
            return almuerzoService.obtenerAlmuerzos(null);
        }
        validarAcceso(idEmpleado, autenticacion, true);
        return almuerzoService.obtenerAlmuerzos(idEmpleado);
    }

    @PutMapping("/{idAlmuerzo}")
    public Almuerzo actualizarAlmuerzo(
            @PathVariable Long idAlmuerzo,
            @RequestBody Almuerzo datosActualizados,
            Authentication autenticacion) {
        Almuerzo actual = almuerzoService.obtenerAlmuerzoPorId(idAlmuerzo);
        validarAcceso(
                actual.getIdEmpleado(),
                autenticacion,
                true
        );
        if (datosActualizados.getIdEmpleado() != null
                && !datosActualizados.getIdEmpleado().equals(actual.getIdEmpleado())) {
            validarAcceso(
                    datosActualizados.getIdEmpleado(),
                    autenticacion,
                    true
            );
        }
        return almuerzoService.actualizarAlmuerzo(idAlmuerzo, datosActualizados);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAlmuerzo(
            @PathVariable Long id,
            Authentication autenticacion) {
        boolean admin = autenticacion.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
        if (!admin) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo un administrador puede eliminar registros de almuerzo");
        }
        almuerzoService.obtenerAlmuerzoPorId(id);
        almuerzoService.eliminarAlmuerzo(id);
        return ResponseEntity.noContent().build();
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