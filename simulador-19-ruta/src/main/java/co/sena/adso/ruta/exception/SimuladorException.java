package co.sena.adso.ruta.exception;

import org.springframework.http.HttpStatus;

public class SimuladorException extends RuntimeException {

    private final String codigo;
    private final HttpStatus estado;

    public SimuladorException(HttpStatus estado,
                              String codigo,
                              String mensaje) {
        super(mensaje);
        this.estado = estado;
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public HttpStatus getEstado() {
        return estado;
    }
}