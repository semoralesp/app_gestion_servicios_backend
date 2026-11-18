
package com.electromechanic.service_login.service;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.electromechanic.service_login.dto.AuthRequest;
import com.electromechanic.service_login.model.Usuario;
import com.electromechanic.service_login.repository.UsuarioRepository;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Map<String, Object> login(AuthRequest request) {

        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Credenciales incorrectas"));

        if (request.getPassword() == null ||
                !passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }

        Map<String, Object> datos = new HashMap<>();

        datos.put("id", usuario.getId());
        datos.put("nombre", usuario.getNombre());
        datos.put("admin", usuario.isAdmin());

        return datos;
    }
}