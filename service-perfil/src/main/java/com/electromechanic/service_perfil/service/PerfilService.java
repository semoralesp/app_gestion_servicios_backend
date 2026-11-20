package com.electromechanic.service_perfil.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import com.electromechanic.service_perfil.dto.Perfildto;
import com.electromechanic.service_perfil.repository.PerfilRepository;


@Service
public class PerfilService {
    private final PerfilRepository perfilRepository;

    public PerfilService(PerfilRepository perfilRepository) {
        this.perfilRepository = perfilRepository;
    }

    public Perfildto obtenerPerfil(Long idEmpleado) {
        Map<String, Object> datos =
                perfilRepository.buscarPorId(idEmpleado);

        Perfildto perfil = new Perfildto();
        perfil.setId(((Number) datos.get("id")).longValue());
        perfil.setRut((String) datos.get("rut"));
        perfil.setTelefono((String) datos.get("telefono"));
        perfil.setNombre((String) datos.get("nombre"));
        perfil.setApellidos((String) datos.get("apellidos"));
        perfil.setEmail((String) datos.get("email"));

        return perfil;
    }
}
