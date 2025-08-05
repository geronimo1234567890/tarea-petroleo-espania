package org.example.tarea_gasolina_espania.model;


// Contenedor general de la respuesta JSON
public class DatasetResponse {

    // Campo "dataset" que contiene los detalles reales
    private DatasetResult dataset;

    // Getters y setters
    public DatasetResult getDataset() {
        return dataset;
    }

    public void setDataset(DatasetResult dataset) {
        this.dataset = dataset;
    }
}

