package com.electromechanic.service_trabajo.service;

import com.electromechanic.service_trabajo.dto.FotoTrabajoDto;
import com.electromechanic.service_trabajo.model.FotoTrabajo;
import com.electromechanic.service_trabajo.model.Trabajo;
import com.electromechanic.service_trabajo.repository.FotoRepository;
import com.electromechanic.service_trabajo.repository.TrabajoRepository;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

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
        if (idEmpleado == null) {
            return trabajoRepository.findAll();
        }
        return trabajoRepository.findByIdEmpleado(idEmpleado);
    }

    public Trabajo obtenerTrabajoPorId(Long idTrabajo) {
        return trabajoRepository.findById(idTrabajo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Trabajo no encontrado"));
    }

    public Trabajo actualizarTrabajo(Long idTrabajo, Trabajo datosActualizados) {
        Trabajo trabajo = obtenerTrabajoPorId(idTrabajo);
        if (datosActualizados.getNombreTrabajo() != null) {
            String nombre = datosActualizados.getNombreTrabajo().trim();
            if (nombre.isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El nombre del trabajo no puede estar vacío");
            }
            trabajo.setNombreTrabajo(nombre);
        }
        if (datosActualizados.getDescripcion() != null) {
            String descripcion = datosActualizados.getDescripcion().trim();
            if (descripcion.isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "La descripción del trabajo no puede estar vacía");
            }
            trabajo.setDescripcion(descripcion);
        }
        if (datosActualizados.getIdEmpleado() != null) {
            trabajo.setIdEmpleado(datosActualizados.getIdEmpleado());
        }
        if (datosActualizados.getEstado() != null && !datosActualizados.getEstado().isBlank()) {
            validarEstado(datosActualizados.getEstado());
            trabajo.setEstado(datosActualizados.getEstado());
        }
        return trabajoRepository.save(trabajo);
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
        FotoTrabajo foto = new FotoTrabajo();
        foto.setIdTrabajo(idTrabajo);
        foto.setNombre("trabajo_" + idTrabajo + "_" + UUID.randomUUID() + ".png");
        foto.setTipo("image/png");
        foto.setImagen(imagen);
        fotoRepository.save(foto);
    }

    public FotoTrabajo obtenerFoto(Long idTrabajo) {
        return fotoRepository.findFirstByIdTrabajoOrderByIdAsc(idTrabajo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Fotografía no encontrada"));
    }

    public List<FotoTrabajoDto> obtenerFotos(Long idTrabajo) {
        obtenerTrabajoPorId(idTrabajo);
        return fotoRepository
                .findAllByIdTrabajoOrderByIdAsc(idTrabajo)
                .stream()
                .map(foto -> new FotoTrabajoDto(
                        foto.getId(),
                        foto.getIdTrabajo(),
                        foto.getNombre(),
                        foto.getTipo()))
                .toList();
    }

    public FotoTrabajo obtenerFotoPorId(Long idTrabajo, Long idFoto) {
        return fotoRepository.findByIdAndIdTrabajo(idFoto, idTrabajo)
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
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Trabajo no encontrado con id: " + id);
        }
        trabajoRepository.deleteById(id);
    }
}