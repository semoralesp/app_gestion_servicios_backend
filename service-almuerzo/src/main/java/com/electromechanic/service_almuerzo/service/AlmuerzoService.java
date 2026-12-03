package com.electromechanic.service_almuerzo.service;

import com.electromechanic.service_almuerzo.model.Almuerzo;
import com.electromechanic.service_almuerzo.repository.AlmuerzoRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AlmuerzoService {

    @Autowired
    private AlmuerzoRepository almuerzoRepository;

    public Almuerzo registrarAlmuerzo(Almuerzo almuerzo) {
        almuerzo.setFecha(LocalDate.now());
        return almuerzoRepository.save(almuerzo);
    }

    public List<Almuerzo> obtenerAlmuerzos(Long idEmpleado) {
        if (idEmpleado == null) {
            return almuerzoRepository.findAll();
        }
        return almuerzoRepository.findByIdEmpleado(idEmpleado);
    }

    public Almuerzo obtenerAlmuerzoPorId(Long idAlmuerzo) {
        return almuerzoRepository.findById(idAlmuerzo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Almuerzo no encontrado"));
    }

    public Almuerzo actualizarAlmuerzo(Long idAlmuerzo, Almuerzo datosActualizados) {
        Almuerzo almuerzo = obtenerAlmuerzoPorId(idAlmuerzo);
        if (datosActualizados.getNombreLocal() != null) {
            String local = datosActualizados.getNombreLocal().trim();
            if (local.isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El nombre del local no puede estar vacío");
            }
            almuerzo.setNombreLocal(local);
        }
        if (datosActualizados.getDescripcion() != null) {
            String descripcion = datosActualizados.getDescripcion().trim();
            if (descripcion.isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "La descripción no puede estar vacía");
            }
            almuerzo.setDescripcion(descripcion);
        }
        if (datosActualizados.getCosto() != null) {
            if (datosActualizados.getCosto().compareTo(BigDecimal.ZERO) <= 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "El costo debe ser mayor a 0");
            }
            almuerzo.setCosto(datosActualizados.getCosto());
        }
        if (datosActualizados.getIdEmpleado() != null) {
            almuerzo.setIdEmpleado(datosActualizados.getIdEmpleado());
        }
        return almuerzoRepository.save(almuerzo);
    }

    public void eliminarAlmuerzo(Long id) {
        if (!almuerzoRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Almuerzo no encontrado con id: " + id);
        }
        almuerzoRepository.deleteById(id);
    }
}