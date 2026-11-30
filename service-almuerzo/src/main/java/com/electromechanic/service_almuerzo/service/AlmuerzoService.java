package com.electromechanic.service_almuerzo.service;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.electromechanic.service_almuerzo.model.Almuerzo;
import com.electromechanic.service_almuerzo.repository.AlmuerzoRepository;

@Service 
public class AlmuerzoService {
    @Autowired
    private AlmuerzoRepository almuerzoRepository;
    public Almuerzo registrarAlmuerzo(Almuerzo almuerzo) {
    almuerzo.setFecha(LocalDate.now());
    return almuerzoRepository.save(almuerzo);
    }
    public List<Almuerzo> obtenerAlmuerzos(Long idEmpleado) {
        return almuerzoRepository.findByIdEmpleado(idEmpleado);
    }

}
