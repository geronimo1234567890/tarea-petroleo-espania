package org.example.tarea_gasolina_espania.controllers;

import org.example.tarea_gasolina_espania.model.DatasetResponse;
import org.example.tarea_gasolina_espania.service.DatosGobApiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DatasetController {

    private final DatosGobApiService apiService;

    public DatasetController(DatosGobApiService apiService) {
        this.apiService = apiService;
    }

    /**
     * Muestra el formulario inicial para introducir el ID del dataset.
     */
    @GetMapping("/")
    public String index() {
        return "index";  // Renderiza src/main/resources/templates/index.html
    }

    /**
     * Procesa el formulario, llama al servicio y muestra el resultado.
     *
     * @param id  ID del dataset enviado por el formulario
     * @param model  Modelo de datos para Thymeleaf
     */
    @PostMapping("/buscar")
    public String buscarDataset(
            @RequestParam("datasetId") String id,
            Model model) {

        // Llamada síncrona (bloqueante) para simplificar la demo
        DatasetResponse resp = apiService.findDatasetById(id)
                .block();

        // Añadimos al modelo el resultado (o null si no existe)
        model.addAttribute("resultado", resp!=null ? resp.getDataset() : null);
        model.addAttribute("datasetId", id);

        // Renderiza de nuevo index.html mostrando datos o mensaje de error
        return "index";
    }
}