package com.electromechanic.service_login.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.electromechanic.service_login.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
}