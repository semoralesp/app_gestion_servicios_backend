package com.electromechanic.service_trabajo.controller;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.electromechanic.service_trabajo.model.FotoTrabajo;
import com.electromechanic.service_trabajo.model.Trabajo;
import com.electromechanic.service_trabajo.service.TrabajoService;


@RestController
@RequestMapping("/trabajos")
public class TrabajoController {
     @Autowired
    private TrabajoService trabajoService;
    
    @PostMapping
    public Trabajo registrarTrabajo(@RequestBody Trabajo trabajo) {
        return trabajoService.registrarTrabajo(trabajo);
    }

    @GetMapping
    public List<Trabajo> obtenerTrabajos(@RequestParam Long idEmpleado) {
        return trabajoService.obtenerTrabajos(idEmpleado);
    }
    @PostMapping(
        value = "/{idTrabajo}/foto",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<String> guardarFoto(
            @PathVariable Long idTrabajo,
            @RequestParam("archivo") MultipartFile archivo)
            throws IOException {trabajoService.guardarFoto(idTrabajo, archivo);
        return ResponseEntity.ok("Fotografía guardada correctamente");
    }

    @GetMapping("/{idTrabajo}/foto")
    public ResponseEntity<byte[]> obtenerFoto(
            @PathVariable Long idTrabajo) {FotoTrabajo foto = trabajoService.obtenerFoto(idTrabajo);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(foto.getTipo()))
                .body(foto.getImagen());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTrabajo(@PathVariable Long id) {
            trabajoService.eliminarTrabajo(id);
        return ResponseEntity.noContent().build();
    }

}
