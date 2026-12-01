package com.electromechanic.service_trabajo.repository;
import com.electromechanic.service_trabajo.model.FotoTrabajo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FotoRepository extends JpaRepository<FotoTrabajo, Long> {
    Optional<FotoTrabajo> findByIdTrabajo(Long idTrabajo);
}