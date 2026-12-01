package com.electromechanic.service_horario.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.electromechanic.service_horario.model.Horario;
import com.electromechanic.service_horario.service.HorarioService;

@RestController
@RequestMapping("/horarios")
public class HorarioController {
     @Autowired
    private HorarioService horarioService;

    @PostMapping("/entrada")
    public Horario registrarEntrada(
    @RequestParam Long idEmpleado,
    @RequestParam(required = false) Double latitud,
    @RequestParam(required = false) Double longitud,
    @RequestParam(required = false) String direccion,
     @RequestParam(required = false) Double precision) {
        return horarioService.registrarEntrada(idEmpleado, latitud, longitud, direccion, precision);
    }

    @PostMapping("/salida")
    public Horario registrarSalida(
    @RequestParam Long idEmpleado,
    @RequestParam(required = false) Double latitud,
    @RequestParam(required = false) Double longitud,
    @RequestParam(required = false) String direccion,
    @RequestParam(required = false) Double precision) {
        return horarioService.registrarSalida(idEmpleado, latitud, longitud, direccion, precision);
    }

    @GetMapping
    public List<Horario> obtenerHorarios(
            @RequestParam Long idEmpleado) {

        return horarioService.obtenerHorarios(idEmpleado);
    }

}
