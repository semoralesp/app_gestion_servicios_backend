package com.electromechanic.service_trabajo.repository;
import com.electromechanic.service_trabajo.model.FotoTrabajo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FotoRepository extends JpaRepository<FotoTrabajo, Long> {
    List<FotoTrabajo> findAllByIdTrabajoOrderByIdAsc(Long idTrabajo);

    Optional<FotoTrabajo> findFirstByIdTrabajoOrderByIdAsc(Long idTrabajo);

    Optional<FotoTrabajo> findByIdAndIdTrabajo(Long id, Long idTrabajo);
}