package com.chucknorris.chucknorrisapi.model;

public class JokeResponse {
    private String id;
    private String url;
    private String category;
    private String value;

    // == Crear constructor vacío ==

    public JokeResponse() {

    }

    // == Crear constructor con parámetros ==

    public JokeResponse(String id, String url, String category, String value) {
        this.id = id;
        this.url = url;
        this.category = category;
        this.value = value;
    }

    // == Asignar getters ==

    public String getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public String getCategory() {
        return category;
    }

    public String getValue() {
        return value;
    }

    // == Asignar setters ==

    public void setId(String id) {
        this.id = id;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "JokeResponse{" + "id:'" + id + '\'' + ", url:'" + url + '\'' + ", category:'" + category + '\''
                + ", value:'" + value + '\'' + '}';
    }

}
