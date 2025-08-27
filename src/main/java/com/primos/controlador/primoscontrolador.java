package com.primos.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.primos.services.primosservices;

@RestController
@RequestMapping("/api/primos")

public class primoscontrolador {
	@Autowired
    private primosservices primosService;

    // Ejemplo: /api/primos?numeros=2,3,4,5,6,7,8
    @GetMapping
    public List<Integer> obtenerPrimos(@RequestParam String numeros) {
        return primosService.filtrarPrimos(numeros);
    }
}
