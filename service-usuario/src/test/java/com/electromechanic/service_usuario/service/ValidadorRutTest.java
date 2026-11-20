package com.electromechanic.service_usuario.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ValidadorRutTest {

    @Test
    void rutValido() {
        assertTrue(ValidadorRut.esValido("12.345.678-5"));
    }

    @Test
    void rutValidoSinPuntos() {
        assertTrue(ValidadorRut.esValido("12345678-5"));
    }

    @Test
    void rutInvalido() {
        assertFalse(ValidadorRut.esValido("12.345.678-9"));
    }

    @Test
    void rutNulo() {
        assertFalse(ValidadorRut.esValido(null));
    }
}