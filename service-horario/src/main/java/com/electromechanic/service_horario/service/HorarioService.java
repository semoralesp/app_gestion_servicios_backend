package com.electromechanic.service_horario.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.electromechanic.service_horario.model.Horario;
import com.electromechanic.service_horario.repository.HorarioRepository;

@Service
public class HorarioService {

    @Autowired
    private HorarioRepository horarioRepository;
    public Horario registrarEntrada(
            Long idEmpleado,
            Double latitud,
            Double longitud,
            String direccion,
            Double precision) {

    public Horario registrarEntrada(
            Long idEmpleado,
            Double latitud,
            Double longitud,
            String direccion,
            Double precision) {

        if (horarioRepository
                .findFirstByIdEmpleadoAndFechaHoraSalidaIsNullOrderByFechaHoraEntradaDesc(idEmpleado).isPresent()) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "El empleado ya tiene una entrada registrada.");
        }
        Horario horario = new Horario();
        horario.setIdEmpleado(idEmpleado);
        horario.setFechaHoraEntrada(LocalDateTime.now());
        horario.setLatitudEntrada(latitud);
        horario.setLongitudEntrada(longitud);
        horario.setDireccionEntrada(direccion);
        horario.setPrecisionEntrada(precision);
        return horarioRepository.save(horario);
    }

    public Horario registrarSalida(
            Long idEmpleado,
            Double latitud,
            Double longitud,
            String direccion,
            Double precision) {
        Horario horario = horarioRepository
                .findFirstByIdEmpleadoAndFechaHoraSalidaIsNullOrderByFechaHoraEntradaDesc(idEmpleado)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.CONFLICT, "No existe una entrada pendiente de salida."));
        horario.setFechaHoraSalida(LocalDateTime.now());
        horario.setLatitudSalida(latitud);
        horario.setLongitudSalida(longitud);
        horario.setDireccionSalida(direccion);
        horario.setPrecisionSalida(precision);
        return horarioRepository.save(horario);
    }

    public List<Horario> obtenerHorarios(Long idEmpleado) {
        if (idEmpleado == null) {
            return horarioRepository.findAll();
        }
        return horarioRepository.findByIdEmpleado(idEmpleado);
    }
}