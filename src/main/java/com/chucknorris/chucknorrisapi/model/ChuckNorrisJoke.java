package com.chucknorris.chucknorrisapi.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;;

public class ChuckNorrisJoke {
    private String id;
    private String url;
    private List<String> categories;
    private String value;

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("icon_url")
    private String iconUrl;

    // == Crear constrctor vacio ==

    public ChuckNorrisJoke() {

    }

    // == Asignar getters ==

    public String getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public String getValue() {
        return value;
    }

    public List<String> getCategories() {
        return categories;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public String getIconUrl() {
        return iconUrl;
    }

    // == Asignar setters ==

    public void setId(String id) {
        this.id = id;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public void setCategories(List<String> categories) {
        this.categories = categories;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    @Override
    public String toString() {
        return "ChuckNorrisJoke{" + "id:'" + id + '\'' + ", url:'" + url + '\'' + ", value:'" + value + '\''
                + ", categories:" + categories + '}';
    }

}
