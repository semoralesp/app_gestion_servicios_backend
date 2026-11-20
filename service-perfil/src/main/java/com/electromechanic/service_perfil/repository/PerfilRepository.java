package com.electromechanic.service_perfil.repository;

import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository 
public class PerfilRepository {
    private final JdbcTemplate jdbcTemplate;
    public PerfilRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public Map<String, Object> buscarPorId(Long idEmpleado) {
        String sql = "SELECT id, rut, telefono, nombre, apellidos, email " +
             "FROM usuarios " +
             "WHERE id = ?";
        return jdbcTemplate.queryForMap(sql, idEmpleado);
    }

}
