
package co.sena.adso.ruta.client;

import co.sena.adso.ruta.dto.DistanciaRequest;
import co.sena.adso.ruta.dto.DistanciaResponse;
import co.sena.adso.ruta.dto.ErrorResponse;
import co.sena.adso.ruta.dto.Punto;
import co.sena.adso.ruta.exception.SimuladorException;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;

import java.math.BigDecimal;

@Component
public class GeometriaClient {

    private final RestClient restClient;

    public GeometriaClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public BigDecimal calcularDistancia(Punto p1, Punto p2) {

        try {

            DistanciaResponse respuesta = restClient.post()
                    .uri("/api/rectas/distancia")
                    .body(new DistanciaRequest(p1, p2))
                    .retrieve()
                    .body(DistanciaResponse.class);

            if (respuesta == null || respuesta.distancia() == null) {
                throw proveedorNoDisponible();
            }

            return respuesta.distancia();

        } catch (HttpClientErrorException.BadRequest e) {

            ErrorResponse error;

            try {
                error = e.getResponseBodyAs(ErrorResponse.class);
            } catch (RestClientException ex) {
                error = null;
            }

            String mensaje = error != null && error.mensaje() != null
                    ? error.mensaje()
                    : "El proveedor rechazo los datos";

            throw new SimuladorException(
                    HttpStatus.UNPROCESSABLE_ENTITY,
                    "DATOS_RECHAZADOS",
                    mensaje
            );

        } catch (RestClientException e) {

            throw proveedorNoDisponible();
        }
    }

    private SimuladorException proveedorNoDisponible() {

        return new SimuladorException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "PROVEEDOR_NO_DISPONIBLE",
                "El servicio de matematicas no respondio"
        );
    }
}
