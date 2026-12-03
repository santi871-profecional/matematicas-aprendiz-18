
package co.sena.adso.romanos.service;

import co.sena.adso.romanos.exception.ReglaNegocioException;
import org.springframework.stereotype.Service;

@Service
public class RomanoService {

    private static final int[] VALORES = {
        1000, 900, 500, 400, 100, 90, 50,
        40, 10, 9, 5, 4, 1
    };

    private static final String[] SIMBOLOS = {
        "M", "CM", "D", "CD", "C", "XC", "L",
        "XL", "X", "IX", "V", "IV", "I"
    };

    public String aRomano(Long numero) {

        if (numero == null) {
            throw new ReglaNegocioException(
                "SOLICITUD_INVALIDA",
                "El numero es obligatorio"
            );
        }

        if (numero < 1 || numero > 3999) {
            throw new ReglaNegocioException(
                "FUERA_DE_RANGO",
                "El numero debe estar entre 1 y 3999"
            );
        }

        long restante = numero;
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < VALORES.length; i++) {

            while (restante >= VALORES[i]) {
                resultado.append(SIMBOLOS[i]);
                restante -= VALORES[i];
            }
        }

        return resultado.toString();
    }

    public long aDecimal(String romano) {

        if (romano == null) {
            throw new ReglaNegocioException(
                "SOLICITUD_INVALIDA",
                "El numero romano es obligatorio"
            );
        }

        if (romano.isEmpty() ||
            !romano.matches(
                "M{0,3}(CM|CD|D?C{0,3})(XC|XL|L?X{0,3})(IX|IV|V?I{0,3})"
            )) {

            throw new ReglaNegocioException(
                "ROMANO_INVALIDO",
                "El numero romano no es valido"
            );
        }

        long resultado = 0;
        int posicion = 0;

        for (int i = 0; i < SIMBOLOS.length; i++) {

            while (romano.startsWith(SIMBOLOS[i], posicion)) {
                resultado += VALORES[i];
                posicion += SIMBOLOS[i].length();
            }
        }

        return resultado;
    }
}
