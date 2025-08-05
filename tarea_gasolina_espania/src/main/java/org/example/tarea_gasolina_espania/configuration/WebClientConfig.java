package org.example.tarea_gasolina_espania.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    // Cargamos la URL base de datos.gob.es desde application.properties
    @Value("${datos.gob.api.base-url}")
    private String baseUrl;

    // Definimos un bean WebClient que usaremos para llamar a la API externa
    @Bean
    public WebClient datosWebClient(WebClient.Builder builder) {
        return builder
                .baseUrl(baseUrl)                                   // Establece la URL base
                .defaultHeader(HttpHeaders.ACCEPT,
                        MediaType.APPLICATION_JSON_VALUE)   // Esperamos JSON
                .build();
    }
}