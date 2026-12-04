package co.sena.adso.ruta.dto;

import java.math.BigDecimal;

public record RutaResponse(
        BigDecimal distanciaTotal,
        long tramoMasLargo) {
}