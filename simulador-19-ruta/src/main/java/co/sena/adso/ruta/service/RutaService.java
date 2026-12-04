
package co.sena.adso.ruta.service;

import co.sena.adso.ruta.client.GeometriaClient;
import co.sena.adso.ruta.dto.Punto;
import co.sena.adso.ruta.dto.RutaRequest;
import co.sena.adso.ruta.dto.RutaResponse;
import co.sena.adso.ruta.exception.SimuladorException;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class RutaService {

    private final GeometriaClient geometriaClient;

    public RutaService(GeometriaClient geometriaClient) {
        this.geometriaClient = geometriaClient;
    }

    public RutaResponse simular(RutaRequest request) {

        if (request == null || request.puntos() == null) {
            throw solicitudInvalida(
                "La lista de puntos es obligatoria"
            );
        }

        List<Punto> puntos = request.puntos();

        if (puntos.size() < 2 || puntos.size() > 30) {
            throw solicitudInvalida(
                "La ruta debe contener entre 2 y 30 puntos"
            );
        }

        for (Punto punto : puntos) {

            if (punto == null ||
                punto.x() == null ||
                punto.y() == null) {

                throw solicitudInvalida(
                    "Cada punto debe tener coordenadas x e y"
                );
            }
        }

        BigDecimal distanciaTotal = BigDecimal.ZERO;
        BigDecimal mayorDistancia = null;
        long tramoMasLargo = 1;

        for (int i = 0; i < puntos.size() - 1; i++) {

            BigDecimal distancia =
                geometriaClient.calcularDistancia(
                    puntos.get(i),
                    puntos.get(i + 1)
                );

            distanciaTotal = distanciaTotal.add(distancia);

    if (mayorDistancia == null ||
    distancia.compareTo(mayorDistancia) > 0) {
                mayorDistancia = distancia;
                tramoMasLargo = i + 1;
            }
        }

        return new RutaResponse(
            distanciaTotal,
            tramoMasLargo
        );
    }

    private SimuladorException solicitudInvalida(
            String mensaje) {

        return new SimuladorException(
            HttpStatus.BAD_REQUEST,
            "SOLICITUD_INVALIDA",
            mensaje
        );
    }
}
