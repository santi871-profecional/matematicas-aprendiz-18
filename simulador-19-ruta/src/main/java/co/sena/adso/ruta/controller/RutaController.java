
package co.sena.adso.ruta.controller;

import co.sena.adso.ruta.dto.RutaRequest;
import co.sena.adso.ruta.dto.RutaResponse;
import co.sena.adso.ruta.service.RutaService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulador")
public class RutaController {

    private final RutaService servicio;

    public RutaController(RutaService servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/ruta")
    public RutaResponse calcularRuta(
            @RequestBody RutaRequest request) {

        return servicio.simular(request);
    }
}
