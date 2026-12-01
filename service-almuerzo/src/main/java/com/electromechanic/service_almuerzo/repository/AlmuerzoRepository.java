package com.electromechanic.service_almuerzo.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.electromechanic.service_almuerzo.model.Almuerzo;

public interface AlmuerzoRepository extends JpaRepository<Almuerzo, Long> {

    List<Almuerzo> findByIdEmpleado(Long idEmpleado);

}
