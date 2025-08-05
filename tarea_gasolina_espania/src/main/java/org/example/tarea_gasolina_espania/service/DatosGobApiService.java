package org.example.tarea_gasolina_espania.service;

import org.example.tarea_gasolina_espania.model.DatasetResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class DatosGobApiService {

    private final WebClient webClient;

    // Inyectamos el WebClient configurado
    public DatosGobApiService(WebClient datosWebClient) {
        this.webClient = datosWebClient;
    }

    /**
     * Llama al endpoint /catalogo/datasets/{id}?lang=es
     * para obtener la información de un dataset concreto.
     *
     * @param datasetId identificador del dataset
     * @return un Mono que emite DatasetResponse al completarse
     */
    public Mono<DatasetResponse> findDatasetById(String datasetId) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/catalogo/datasets/{id}")   // Ruta del recurso
                        .queryParam("lang", "es")          // Parámetro de idioma
                        .build(datasetId))
                .retrieve()                           // Ejecuta la llamada HTTP
                .bodyToMono(DatasetResponse.class);   // Mapea el JSON a DatasetResponse
    }
}