package com.electromechanic.service_horario.service;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import com.electromechanic.service_horario.model.Horario;

public class HorarioServiceTest {
     @Test
    void asignarIdEmpleadoCorrectamente() {

        Horario horario = new Horario();

        horario.setIdEmpleado(5L);

        assertEquals(5L, horario.getIdEmpleado());
    }

    @Test
    void asignarFechaHoraCorrectamente() {

        Horario horario = new Horario();

        LocalDateTime fecha = LocalDateTime.now();

        horario.setFechaHoraEntrada(fecha);

        assertNotNull(horario.getFechaHoraEntrada());
        assertEquals(fecha, horario.getFechaHoraEntrada());
    }

}
