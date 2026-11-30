package com.electromechanic.service_horario.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.electromechanic.service_horario.model.Horario;

public interface HorarioRepository extends JpaRepository<Horario,Long>{

    List<Horario> findByIdEmpleado(Long idEmpleado);
    Optional<Horario> findFirstByIdEmpleadoAndFechaHoraSalidaIsNullOrderByFechaHoraEntradaDesc(Long idEmpleado);

}
