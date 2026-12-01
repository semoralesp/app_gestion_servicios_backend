package com.electromechanic.service_perfil.service;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import com.electromechanic.service_perfil.dto.Perfildto;

public class PerfilTest {
    @Test
    void asignarDatosPerfilCorrectamente() {
        Perfildto perfil = new Perfildto();
        perfil.setId(5L);
        perfil.setNombre("Juan");
        perfil.setApellidos("Perez");
        perfil.setEmail("juan@electromechanic.cl");
        assertEquals(5L, perfil.getId());
        assertEquals("Juan", perfil.getNombre());
        assertEquals("Perez", perfil.getApellidos());
        assertEquals("juan@electromechanic.cl", perfil.getEmail());
    }

    @Test
    void asignarRutTelefonoCorrectamente() {
        Perfildto perfil = new Perfildto();
        perfil.setRut("12345678-9");
        perfil.setTelefono("912345678");
        assertNotNull(perfil.getRut());
        assertEquals("12345678-9", perfil.getRut());
        assertEquals("912345678", perfil.getTelefono());
    }

}
