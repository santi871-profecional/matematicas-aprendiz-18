
package co.sena.adso.ruta.exception;

import co.sena.adso.ruta.dto.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(SimuladorException.class)
    public ResponseEntity<ErrorResponse> manejarError(
            SimuladorException e) {

        return ResponseEntity.status(e.getEstado())
                .body(new ErrorResponse(
                        e.getCodigo(),
                        e.getMessage()
                ));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> solicitudInvalida(
            HttpMessageNotReadableException e) {

        return ResponseEntity.badRequest()
                .body(new ErrorResponse(
                        "SOLICITUD_INVALIDA",
                        "La solicitud contiene datos invalidos"
                ));
    }
}

