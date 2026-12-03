package com.electromechanic.service_trabajo.controller;

import com.electromechanic.service_trabajo.dto.FotoTrabajoDto;
import com.electromechanic.service_trabajo.dto.TrabajoRegistro;
import com.electromechanic.service_trabajo.model.FotoTrabajo;
import com.electromechanic.service_trabajo.model.Trabajo;
import com.electromechanic.service_trabajo.service.TrabajoService;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/trabajos")
public class TrabajoController {

    @Autowired
    private TrabajoService trabajoService;

    @PostMapping
    public Trabajo registrarTrabajo(
            @Valid @RequestBody TrabajoRegistro request,
            Authentication autenticacion) {
        validarAcceso(
                request.getIdEmpleado(),
                autenticacion,
                false
        );
        Trabajo trabajo = new Trabajo();
        trabajo.setIdEmpleado(request.getIdEmpleado());
        trabajo.setNombreTrabajo(request.getNombreTrabajo().trim());
        trabajo.setDescripcion(request.getDescripcion().trim());
        trabajo.setEstado(request.getEstado());
        return trabajoService.registrarTrabajo(trabajo);
    }

    @GetMapping
    public List<Trabajo> obtenerTrabajos(
            @RequestParam(required = false) Long idEmpleado,
            Authentication autenticacion) {
        Long idUsuario = (Long) autenticacion.getPrincipal();
        boolean admin = autenticacion.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
        if (idEmpleado == null) {
            if (!admin) {
                return trabajoService.obtenerTrabajos(idUsuario);
            }
            return trabajoService.obtenerTrabajos(null);
        }
        validarAcceso(idEmpleado, autenticacion, true);
        return trabajoService.obtenerTrabajos(idEmpleado);
    }

    @PutMapping("/{idTrabajo}")
    public Trabajo actualizarTrabajo(
            @PathVariable Long idTrabajo,
            @RequestBody Trabajo datosActualizados,
            Authentication autenticacion) {
        Trabajo trabajoActual = trabajoService.obtenerTrabajoPorId(idTrabajo);
        validarAcceso(
                trabajoActual.getIdEmpleado(),
                autenticacion,
                true
        );
        if (datosActualizados.getIdEmpleado() != null
                && !datosActualizados.getIdEmpleado().equals(trabajoActual.getIdEmpleado())) {
            validarAcceso(
                    datosActualizados.getIdEmpleado(),
                    autenticacion,
                    true
            );
        }
        return trabajoService.actualizarTrabajo(idTrabajo, datosActualizados);
    }

    @PostMapping(
            value = "/{idTrabajo}/foto",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String> guardarFoto(
            @PathVariable Long idTrabajo,
            @RequestParam("archivo") MultipartFile archivo,
            Authentication autenticacion) throws IOException {
        Trabajo trabajo = trabajoService.obtenerTrabajoPorId(idTrabajo);
        validarAcceso(
                trabajo.getIdEmpleado(),
                autenticacion,
                false
        );
        trabajoService.guardarFoto(idTrabajo, archivo);
        return ResponseEntity.ok(
                "Fotografía guardada correctamente");
    }

    @GetMapping("/{idTrabajo}/foto")
    public ResponseEntity<byte[]> obtenerFoto(
            @PathVariable Long idTrabajo,
            Authentication autenticacion) {
        Trabajo trabajo = trabajoService.obtenerTrabajoPorId(idTrabajo);
        validarAcceso(
                trabajo.getIdEmpleado(),
                autenticacion,
                true
        );
        FotoTrabajo foto = trabajoService.obtenerFoto(idTrabajo);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(foto.getTipo()))
                .body(foto.getImagen());
    }

    @GetMapping("/{idTrabajo}/fotos")
    public List<FotoTrabajoDto> obtenerFotos(
            @PathVariable Long idTrabajo,
            Authentication autenticacion) {
        Trabajo trabajo = trabajoService.obtenerTrabajoPorId(idTrabajo);
        validarAcceso(trabajo.getIdEmpleado(), autenticacion, true);
        return trabajoService.obtenerFotos(idTrabajo);
    }

    @GetMapping("/{idTrabajo}/fotos/{idFoto}")
    public ResponseEntity<byte[]> obtenerFotoPorId(
            @PathVariable Long idTrabajo,
            @PathVariable Long idFoto,
            Authentication autenticacion) {
        Trabajo trabajo = trabajoService.obtenerTrabajoPorId(idTrabajo);
        validarAcceso(trabajo.getIdEmpleado(), autenticacion, true);
        FotoTrabajo foto = trabajoService.obtenerFotoPorId(idTrabajo, idFoto);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(foto.getTipo()))
                .body(foto.getImagen());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTrabajo(
            @PathVariable Long id,
            Authentication autenticacion) {
        boolean admin = autenticacion.getAuthorities()
                .contains(new SimpleGrantedAuthority("ROLE_ADMIN"));
        if (!admin) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo un administrador puede eliminar trabajos");
        }
        trabajoService.obtenerTrabajoPorId(id);
        trabajoService.eliminarTrabajo(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{idTrabajo}/estado")
    public Trabajo actualizarEstado(
            @PathVariable Long idTrabajo,
            @RequestParam String estado,
            Authentication autenticacion) {
        Trabajo trabajo = trabajoService.obtenerTrabajoPorId(idTrabajo);
        validarAcceso(
                trabajo.getIdEmpleado(),
                autenticacion,
                false
        );
        return trabajoService.actualizarEstado(idTrabajo, estado);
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