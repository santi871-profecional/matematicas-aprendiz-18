
package co.sena.adso.romanos.controller;

import co.sena.adso.romanos.dto.DecimalRequest;
import co.sena.adso.romanos.dto.DecimalResponse;
import co.sena.adso.romanos.dto.RomanoRequest;
import co.sena.adso.romanos.dto.RomanoResponse;
import co.sena.adso.romanos.service.RomanoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/romanos")
public class RomanoController {

    private final RomanoService servicio;

    public RomanoController(RomanoService servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/a-romano")
    public RomanoResponse aRomano(
            @RequestBody DecimalRequest request) {

        String resultado = servicio.aRomano(request.numero());

        return new RomanoResponse(resultado);
    }

    @PostMapping("/a-decimal")
    public DecimalResponse aDecimal(
            @RequestBody RomanoRequest request) {

        long resultado = servicio.aDecimal(request.romano());

        return new DecimalResponse(resultado);
    }
}
