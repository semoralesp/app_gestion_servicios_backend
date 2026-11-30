package com.electromechanic.service_almuerzo.service;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import com.electromechanic.service_almuerzo.model.Almuerzo;

public class AlmuerzoTest {
    @Test
    void registrarDatosAlmuerzoCorrectamente() {

        Almuerzo almuerzo = new Almuerzo();

        almuerzo.setIdEmpleado(5L);
        almuerzo.setNombreLocal("Casino");
        almuerzo.setDescripcion("Pollo con arroz");
        almuerzo.setCosto(new BigDecimal("4500"));

        assertEquals(5L, almuerzo.getIdEmpleado());
        assertEquals("Casino", almuerzo.getNombreLocal());
        assertEquals("Pollo con arroz", almuerzo.getDescripcion());
        assertEquals(new BigDecimal("4500"), almuerzo.getCosto());
    }

    @Test
    void verificarCostoAlmuerzo() {

        Almuerzo almuerzo = new Almuerzo();
        almuerzo.setCosto(new BigDecimal("3500"));
        assertNotNull(almuerzo.getCosto());
        assertEquals(0,new BigDecimal("3500").compareTo(almuerzo.getCosto())
        );
    }

}
