package com.electromechanic.service_usuario.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.electromechanic.service_usuario.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByRut(String rut);
}