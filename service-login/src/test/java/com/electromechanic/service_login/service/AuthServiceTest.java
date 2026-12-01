package com.electromechanic.service_login.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import com.electromechanic.service_login.dto.AuthRequest;
import com.electromechanic.service_login.model.Usuario;
import com.electromechanic.service_login.repository.UsuarioRepository;

@SpringBootTest
@Transactional
public class AuthServiceTest {

    @Autowired
    private AuthService authService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    private Usuario usuario;

    @BeforeEach
    void prepararUsuario() {
        usuario = new Usuario();
        usuario.setRut("22222222-2");
        usuario.setNombre("Prueba");
        usuario.setApellidos("JUnit");
        usuario.setEmail("prueba.junit@electromechanic.cl");
        usuario.setPassword(passwordEncoder.encode("ClavePrueba123!"));
        usuario.setAdmin(true);
        usuarioRepository.save(usuario);
    }

    @Test
    void loginCorrecto() {
        AuthRequest request = new AuthRequest(
                "prueba.junit@electromechanic.cl",
                "ClavePrueba123!"
        );
        var resultado = authService.login(request);
        assertNotNull(resultado.get("id"));
        assertEquals(usuario.getId(), resultado.get("id"));
        assertEquals("Prueba", resultado.get("nombre"));
        assertEquals(true, resultado.get("admin"));
        assertFalse(resultado.containsKey("password"));
    }

    @Test
    void loginCorrectoTrabajador() {
        usuario.setAdmin(false);
        usuarioRepository.save(usuario);
        AuthRequest request = new AuthRequest(
                "prueba.junit@electromechanic.cl",
                "ClavePrueba123!"
        );
        var resultado = authService.login(request);
        assertEquals(usuario.getId(), resultado.get("id"));
        assertEquals("Prueba", resultado.get("nombre"));
        assertEquals(false, resultado.get("admin"));
    }

    @Test
    void loginIncorrecto() {
        AuthRequest request = new AuthRequest(
                "prueba.junit@electromechanic.cl",
                "incorrecta"
        );
        ResponseStatusException error = assertThrows(
                ResponseStatusException.class,
                () -> authService.login(request)
        );
        assertEquals(HttpStatus.UNAUTHORIZED, error.getStatusCode());
    }

    @Test
    void loginUsuarioInexistente() {
        AuthRequest request = new AuthRequest(
                "usuario.inexistente.junit@electromechanic.cl",
                "ClavePrueba123!"
        );
        ResponseStatusException error = assertThrows(
                ResponseStatusException.class,
                () -> authService.login(request)
        );
        assertEquals(HttpStatus.UNAUTHORIZED, error.getStatusCode());
    }

    @Test
    void loginSinPassword() {
        AuthRequest request = new AuthRequest(
                "prueba.junit@electromechanic.cl",
                null
        );
        ResponseStatusException error = assertThrows(
                ResponseStatusException.class,
                () -> authService.login(request)
        );
        assertEquals(HttpStatus.UNAUTHORIZED, error.getStatusCode());
    }
}