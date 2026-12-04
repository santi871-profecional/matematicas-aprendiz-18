
package co.sena.adso.ruta;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestClient;

import java.net.SocketTimeoutException;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Import(RutaControllerTest.ConfiguracionPruebas.class)
class RutaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ProveedorPrueba proveedor;

    private static final String URL =
            "/api/simulador/ruta";

    private static final String URL_PROVEEDOR =
            "http://localhost:8090/api/rectas/distancia";

    private static final String RUTA_VALIDA = """
            {
                "puntos": [
                    {"x": 0, "y": 0},
                    {"x": 3, "y": 4}
                ]
            }
            """;

    record ProveedorPrueba(
            MockRestServiceServer servidor,
            RestClient cliente
    ) {}

    @TestConfiguration
    static class ConfiguracionPruebas {

        @Bean
        ProveedorPrueba proveedorPrueba() {

            RestClient.Builder builder = RestClient.builder()
                    .baseUrl("http://localhost:8090");

            MockRestServiceServer servidor =
                    MockRestServiceServer.bindTo(builder).build();

            return new ProveedorPrueba(
                    servidor, builder.build()
            );
        }

        @Bean
        @Primary
        RestClient clientePruebas(ProveedorPrueba proveedor) {
            return proveedor.cliente();
        }
    }

    @BeforeEach
    void preparar() {
        proveedor.servidor().reset();
    }

    @AfterEach
    void verificar() {
        proveedor.servidor().verify();
    }

    // PRUEBA 1: Ruta válida

    @Test
    void calcularRutaValida() throws Exception {

        proveedor.servidor()
                .expect(requestTo(URL_PROVEEDOR))
                .andExpect(method(HttpMethod.POST))
                .andRespond(withSuccess(
                        "{\"distancia\":5.0}",
                        MediaType.APPLICATION_JSON
                ));

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(RUTA_VALIDA))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.distanciaTotal").value(5.0))
                .andExpect(jsonPath("$.tramoMasLargo").value(1));
    }

    // PRUEBA 2: Distancia total y tramo más largo

    @Test
    void calcularVariosTramos() throws Exception {

        proveedor.servidor()
                .expect(requestTo(URL_PROVEEDOR))
                .andRespond(withSuccess(
                        "{\"distancia\":5.0}",
                        MediaType.APPLICATION_JSON
                ));

        proveedor.servidor()
                .expect(requestTo(URL_PROVEEDOR))
                .andRespond(withSuccess(
                        "{\"distancia\":6.0}",
                        MediaType.APPLICATION_JSON
                ));

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "puntos": [
                                        {"x": 0, "y": 0},
                                        {"x": 3, "y": 4},
                                        {"x": 3, "y": 10}
                                    ]
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.distanciaTotal").value(11.0))
                .andExpect(jsonPath("$.tramoMasLargo").value(2));
    }

    // PRUEBA 3: Empate entre tramos

    @Test
    void seleccionarPrimerTramoEnEmpate() throws Exception {

        proveedor.servidor()
                .expect(requestTo(URL_PROVEEDOR))
                .andRespond(withSuccess(
                        "{\"distancia\":5.0}",
                        MediaType.APPLICATION_JSON
                ));

        proveedor.servidor()
                .expect(requestTo(URL_PROVEEDOR))
                .andRespond(withSuccess(
                        "{\"distancia\":5.0}",
                        MediaType.APPLICATION_JSON
                ));

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "puntos": [
                                        {"x": 0, "y": 0},
                                        {"x": 3, "y": 4},
                                        {"x": 6, "y": 8}
                                    ]
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.distanciaTotal").value(10.0))
                .andExpect(jsonPath("$.tramoMasLargo").value(1));
    }

    // PRUEBA 4: Ruta con un solo punto

    @Test
    void rechazarRutaInvalida() throws Exception {

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "puntos": [
                                        {"x": 0, "y": 0}
                                    ]
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo")
                        .value("SOLICITUD_INVALIDA"));
    }

    // PRUEBA 5: Coordenada faltante

    @Test
    void rechazarCoordenadaFaltante() throws Exception {

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "puntos": [
                                        {"x": 0, "y": 0},
                                        {"x": 3}
                                    ]
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo")
                        .value("SOLICITUD_INVALIDA"));
    }

    // PRUEBA 6: Error 400 del proveedor convertido en 422

    @Test
    void manejarDatosRechazados() throws Exception {

        proveedor.servidor()
                .expect(requestTo(URL_PROVEEDOR))
                .andRespond(withStatus(HttpStatus.BAD_REQUEST)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body("""
                                {
                                    "codigo": "SOLICITUD_INVALIDA",
                                    "mensaje": "Datos rechazados por el proveedor"
                                }
                                """));

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(RUTA_VALIDA))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.codigo")
                        .value("DATOS_RECHAZADOS"))
                .andExpect(jsonPath("$.mensaje")
                        .value("Datos rechazados por el proveedor"));
    }

    // PRUEBA 7: Error 500 del proveedor convertido en 503

    @Test
    void manejarProveedorNoDisponible() throws Exception {

        proveedor.servidor()
                .expect(requestTo(URL_PROVEEDOR))
                .andRespond(withStatus(
                        HttpStatus.INTERNAL_SERVER_ERROR
                ));

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(RUTA_VALIDA))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.codigo")
                        .value("PROVEEDOR_NO_DISPONIBLE"));
    }

    // PRUEBA 8: Tiempo de espera agotado

    @Test
    void manejarTimeout() throws Exception {

        proveedor.servidor()
                .expect(requestTo(URL_PROVEEDOR))
                .andRespond(request -> {
                    throw new SocketTimeoutException(
                            "Tiempo de espera agotado"
                    );
                });

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(RUTA_VALIDA))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.codigo")
                        .value("PROVEEDOR_NO_DISPONIBLE"));
    }
}
