package com.electromechanic.service_usuario.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class UsuarioServiceTest {
    private UsuarioService usuarioService = new UsuarioService();

    @Test
    void generarPasswordCorrecta() {

        String password = usuarioService.generarPassword("12.345.678-5", "Juan");

        assertEquals("123456785J", password);
    }
    @Test
    void normalizarRut() {

        String rut = usuarioService.validarRut("12.345.678-5");

        assertEquals("123456785", rut);
    }
    @Test
    void rechazarRutInvalido() {

        ResponseStatusException error = assertThrows(
            ResponseStatusException.class,
            () -> usuarioService.validarRut("12.345.678-9")
        );
        assertEquals(HttpStatus.BAD_REQUEST, error.getStatusCode());
    }
}