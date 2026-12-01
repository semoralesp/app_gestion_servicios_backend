package com.electromechanic.service_trabajo.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.electromechanic.service_trabajo.model.Trabajo;

public interface TrabajoRepository extends JpaRepository<Trabajo, Long> {

    List<Trabajo> findByIdEmpleado(Long idEmpleado);

}