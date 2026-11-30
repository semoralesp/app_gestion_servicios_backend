package com.electromechanic.service_trabajo.service;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import com.electromechanic.service_trabajo.model.Trabajo;

public class TrabajoTest {
    @Test
    void registrarDatosTrabajoCorrectamente() {
        Trabajo trabajo = new Trabajo();
        trabajo.setIdEmpleado(5L);
        trabajo.setNombreTrabajo("Reparacion de motor");
        trabajo.setDescripcion("Cambio de piezas");
        assertEquals(5L, trabajo.getIdEmpleado());
        assertEquals("Reparacion de motor", trabajo.getNombreTrabajo());
        assertEquals("Cambio de piezas", trabajo.getDescripcion());
    }

    @Test
    void asignarFotoCorrectamente() {
        Trabajo trabajo = new Trabajo();
        trabajo.setFoto("motor.jpg");
        assertNotNull(trabajo.getFoto());
        assertEquals("motor.jpg", trabajo.getFoto());
    }

}
