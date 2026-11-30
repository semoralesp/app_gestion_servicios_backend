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

    public Horario registrarEntrada(Long idEmpleado) {

        if (horarioRepository
                .findFirstByIdEmpleadoAndFechaHoraSalidaIsNullOrderByFechaHoraEntradaDesc(idEmpleado).isPresent()) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,"El empleado ya tiene una entrada registrada.");
        }
        Horario horario = new Horario();
        horario.setIdEmpleado(idEmpleado);
        horario.setFechaHoraEntrada(LocalDateTime.now());
        return horarioRepository.save(horario);
    }

    public Horario registrarSalida(Long idEmpleado) {
        Horario horario = horarioRepository
                .findFirstByIdEmpleadoAndFechaHoraSalidaIsNullOrderByFechaHoraEntradaDesc(idEmpleado)
                .orElseThrow(() -> new ResponseStatusException( HttpStatus.CONFLICT,"No existe una entrada pendiente de salida." ));horario.setFechaHoraSalida(LocalDateTime.now());
        return horarioRepository.save(horario);
    }
    public List<Horario> obtenerHorarios(Long idEmpleado) {
        return horarioRepository.findByIdEmpleado(idEmpleado);
    }
}
