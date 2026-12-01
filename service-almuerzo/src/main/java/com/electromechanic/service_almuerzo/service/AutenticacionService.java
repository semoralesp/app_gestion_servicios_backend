package com.electromechanic.service_almuerzo.service;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import com.electromechanic.service_almuerzo.dto.UsuarioAutenticado;

@Service
public class AutenticacionService implements AuthenticationProvider {

    @Value("${service.login.url}")
    private String loginUrl;
    private final RestClient restClient = RestClient.create();

    @Override
    public Authentication authenticate(Authentication authentication) {
        String email = authentication.getName();
        if (authentication.getCredentials() == null) {
            throw new BadCredentialsException("Credenciales incorrectas");
        }
        String password = authentication.getCredentials().toString();
        UsuarioAutenticado usuario;
        try {
            usuario = restClient.post()
                    .uri(loginUrl + "/auth/login")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of(
                            "email", email,
                            "password", password
                    ))
                    .retrieve()
                    .body(UsuarioAutenticado.class);
        } catch (RestClientResponseException e) {
            if (e.getStatusCode().value() == 401 ||
                    e.getStatusCode().value() == 400) {
                throw new BadCredentialsException("Credenciales incorrectas");
            }
            throw new AuthenticationServiceException(
                    "Error en el servicio de login", e);
        } catch (RestClientException e) {
            throw new AuthenticationServiceException(
                    "No se pudo conectar con el servicio de login", e);
        }
        if (usuario == null || usuario.getId() == null ||
                usuario.getAdmin() == null) {
            throw new AuthenticationServiceException(
                    "Respuesta de login invalida");
        }
        String rol = usuario.getAdmin()
                ? "ROLE_ADMIN"
                : "ROLE_TRABAJADOR";
        return new UsernamePasswordAuthenticationToken(
                usuario.getId(),
                null,
                List.of(new SimpleGrantedAuthority(rol))
        );
    }
    
    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class
                .isAssignableFrom(authentication);
    }
}