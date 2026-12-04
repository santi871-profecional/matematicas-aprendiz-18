
package co.sena.adso.ruta.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient proveedorRestClient(
            RestClient.Builder builder,
            @Value("${proveedor.url}") String proveedorUrl) {

        SimpleClientHttpRequestFactory factory =
                new SimpleClientHttpRequestFactory();

        factory.setConnectTimeout(2000);
        factory.setReadTimeout(2000);

        return builder
                .baseUrl(proveedorUrl)
                .requestFactory(factory)
                .build();
    }
}
