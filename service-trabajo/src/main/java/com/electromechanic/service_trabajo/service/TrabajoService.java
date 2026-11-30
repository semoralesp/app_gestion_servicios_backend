package com.electromechanic.service_trabajo.service;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.electromechanic.service_trabajo.model.Trabajo;
import com.electromechanic.service_trabajo.repository.TrabajoRepository;

@Service 
public class TrabajoService {

    @Autowired
    private TrabajoRepository trabajoRepository;
    public Trabajo registrarTrabajo(Trabajo trabajo) {trabajo.setFecha(LocalDate.now());
    if (trabajo.getEstado() == null || trabajo.getEstado().isBlank()) {
        trabajo.setEstado("Pendiente");}
    return trabajoRepository.save(trabajo);}
    public List<Trabajo> obtenerTrabajos(Long idEmpleado) {
        return trabajoRepository.findByIdEmpleado(idEmpleado);}
    public void eliminarTrabajo(Long id) {
    if (!trabajoRepository.existsById(id)) {
        throw new RuntimeException("Trabajo no encontrado con id: " + id);
    }
    trabajoRepository.deleteById(id);
}
}
