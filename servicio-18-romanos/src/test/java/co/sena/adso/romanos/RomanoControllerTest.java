package co.sena.adso.romanos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RomanoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @ParameterizedTest
    @CsvSource({
        "2024, MMXXIV",
        "1, I",
        "3999, MMMCMXCIX",
        "4, IV",
        "9, IX",
        "40, XL",
        "90, XC",
        "400, CD",
        "900, CM"
    })
    void convertirDecimalARomano(long numero, String romano)
            throws Exception {

        mockMvc.perform(post("/api/romanos/a-romano")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"numero\":" + numero + "}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.romano").value(romano))
                .andExpect(jsonPath("$.compatibilidad").doesNotExist());
    }

    @ParameterizedTest
    @CsvSource({
        "MCMXCIV, 1994",
        "I, 1",
        "IV, 4",
        "IX, 9",
        "MMMCMXCIX, 3999"
    })
    void convertirRomanoADecimal(String romano, long numero)
            throws Exception {

        mockMvc.perform(post("/api/romanos/a-decimal")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"romano\":\"" + romano + "\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.numero").value(numero))
                .andExpect(jsonPath("$.compatibilidad").doesNotExist());
    }

    @ParameterizedTest
    @ValueSource(longs = {0, -1, 4000})
    void rechazarNumeroFueraDeRango(long numero)
            throws Exception {

        mockMvc.perform(post("/api/romanos/a-romano")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"numero\":" + numero + "}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo")
                        .value("FUERA_DE_RANGO"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"IIII", "VV", "IC", "XM", "xiv", ""})
    void rechazarRomanoInvalido(String romano)
            throws Exception {

        mockMvc.perform(post("/api/romanos/a-decimal")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"romano\":\"" + romano + "\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo")
                        .value("ROMANO_INVALIDO"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "{}",
        "{\"numero\":null}",
        "{\"numero\":\"hola\"}",
        "{\"numero\":\"25\"}",
        "{\"numero\":2.5}"
    })
    void rechazarSolicitudDecimalInvalida(String json)
            throws Exception {

        mockMvc.perform(post("/api/romanos/a-romano")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo")
                        .value("SOLICITUD_INVALIDA"));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "{}",
        "{\"romano\":null}",
        "{\"romano\":123}"
    })
    void rechazarSolicitudRomanaInvalida(String json)
            throws Exception {

        mockMvc.perform(post("/api/romanos/a-decimal")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo")
                        .value("SOLICITUD_INVALIDA"));
    }

    @Test
    void rechazarJsonMalFormado() throws Exception {

        mockMvc.perform(post("/api/romanos/a-romano")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo")
                        .value("SOLICITUD_INVALIDA"));
    }
}
