package com.electromechanic.service_almuerzo.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.electromechanic.service_almuerzo.model.Almuerzo;
import com.electromechanic.service_almuerzo.service.AlmuerzoService;

@RestController
@RequestMapping("/almuerzos")
public class AlmuerzoController {

     @Autowired
    private AlmuerzoService almuerzoService;

    @PostMapping
    public Almuerzo registrarAlmuerzo(@RequestBody Almuerzo almuerzo) {
        return almuerzoService.registrarAlmuerzo(almuerzo);
    }

    @GetMapping
    public List<Almuerzo> obtenerAlmuerzos(@RequestParam Long  idEmpleado) {
        return almuerzoService.obtenerAlmuerzos(idEmpleado);
    }

}
