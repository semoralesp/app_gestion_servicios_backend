package com.electromechanic.service_trabajo.service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.electromechanic.service_trabajo.model.FotoTrabajo;
import com.electromechanic.service_trabajo.model.Trabajo;
import com.electromechanic.service_trabajo.repository.FotoRepository;
import com.electromechanic.service_trabajo.repository.TrabajoRepository;

@Service
public class TrabajoService {

    @Autowired
    private FotoRepository fotoRepository;
    @Autowired
    private TrabajoRepository trabajoRepository;

    public Trabajo registrarTrabajo(Trabajo trabajo) {
        trabajo.setFecha(LocalDate.now());
        if (trabajo.getEstado() == null || trabajo.getEstado().isBlank()) {
            trabajo.setEstado("Pendiente");
        }
        validarEstado(trabajo.getEstado());
        return trabajoRepository.save(trabajo);
    }

    public List<Trabajo> obtenerTrabajos(Long idEmpleado) {
        return trabajoRepository.findByIdEmpleado(idEmpleado);
    }

    public Trabajo obtenerTrabajoPorId(Long idTrabajo) {
        return trabajoRepository.findById(idTrabajo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Trabajo no encontrado"));
    }

    public Trabajo actualizarEstado(Long idTrabajo, String estado) {
        validarEstado(estado);
        Trabajo trabajo = obtenerTrabajoPorId(idTrabajo);
        trabajo.setEstado(estado);
        return trabajoRepository.save(trabajo);
    }

    private void validarEstado(String estado) {
        if (!"Pendiente".equals(estado)
                && !"En Proceso".equals(estado)
                && !"Completado".equals(estado)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Estado de trabajo invalido");
        }
    }

    public void guardarFoto(Long idTrabajo, MultipartFile archivo)
            throws IOException {
        if (!trabajoRepository.existsById(idTrabajo)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Trabajo no encontrado");
        }
        if (archivo.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "La imagen está vacía");
        }
        byte[] imagen = archivo.getBytes();
        if (!esPng(imagen)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "La imagen debe ser PNG");
        }
        FotoTrabajo foto = fotoRepository
                .findByIdTrabajo(idTrabajo)
                .orElse(new FotoTrabajo());
        foto.setIdTrabajo(idTrabajo);
        foto.setNombre("trabajo_" + idTrabajo + ".png");
        foto.setTipo("image/png");
        foto.setImagen(imagen);
        fotoRepository.save(foto);
    }

    public FotoTrabajo obtenerFoto(Long idTrabajo) {
        return fotoRepository.findByIdTrabajo(idTrabajo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Fotografía no encontrada"));
    }

    private boolean esPng(byte[] imagen) {
        byte[] firma = { (byte) 137, 80, 78, 71, 13, 10, 26, 10 };
        if (imagen.length < firma.length) {
            return false;
        }
        for (int i = 0; i < firma.length; i++) {
            if (imagen[i] != firma[i]) {
                return false;
            }
        }
        return true;
    }

    public void eliminarTrabajo(Long id) {
        if (!trabajoRepository.existsById(id)) {
            throw new RuntimeException(
                    "Trabajo no encontrado con id: " + id);
        }
        trabajoRepository.deleteById(id);
    }
}
