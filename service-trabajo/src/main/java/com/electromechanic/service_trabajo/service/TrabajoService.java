package com.electromechanic.service_trabajo.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.electromechanic.service_trabajo.model.Trabajo;
import com.electromechanic.service_trabajo.repository.TrabajoRepository;

@Service 
public class TrabajoService {

    @Autowired
    private TrabajoRepository trabajoRepository;
    public Trabajo registrarTrabajo(Trabajo trabajo) {
        return trabajoRepository.save(trabajo);}
    public List<Trabajo> obtenerTrabajos(Long idEmpleado) {
        return trabajoRepository.findByIdEmpleado(idEmpleado);}
}
