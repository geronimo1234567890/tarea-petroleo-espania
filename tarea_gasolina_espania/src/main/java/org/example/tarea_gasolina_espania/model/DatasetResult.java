package org.example.tarea_gasolina_espania.model;

import java.util.List;
import java.util.Map;

// Representa los campos principales de un dataset
public class DatasetResult {

    // Identificador del dataset
    private String id;

    // Título
    private Map<String, String> title;

    // Descripción
    private Map<String, String> description;

    // Palabras clave asociadas
    private List<String> keywordSet;

    // Getters y setters
    // ...


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Map<String, String> getTitle() {
        return title;
    }

    public void setTitle(Map<String, String> title) {
        this.title = title;
    }

    public Map<String, String> getDescription() {
        return description;
    }

    public void setDescription(Map<String, String> description) {
        this.description = description;
    }

    public List<String> getKeywordSet() {
        return keywordSet;
    }

    public void setKeywordSet(List<String> keywordSet) {
        this.keywordSet = keywordSet;
    }
}