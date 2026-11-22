package com.electromechanic.service_horario.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.electromechanic.service_horario.model.Horario;
import com.electromechanic.service_horario.repository.HorarioRepository;

@Service 
public class HorarioService {
    @Autowired
    private HorarioRepository horarioRepository;

    public Horario registrarEntrada(Long idEmpleado) {
        Horario horario = new Horario();
        horario.setIdEmpleado(idEmpleado);
        horario.setFechaHoraEntrada(LocalDateTime.now());
        return horarioRepository.save(horario);
    }
    public Horario registrarSalida(Long idEmpleado) {
        Horario horario = new Horario();
        horario.setIdEmpleado(idEmpleado);
        horario.setFechaHoraSalida(LocalDateTime.now());
        return horarioRepository.save(horario);
    }
    public List<Horario> obtenerHorarios(Long idEmpleado) {
        return horarioRepository.findByIdEmpleado(idEmpleado);
    }

}
