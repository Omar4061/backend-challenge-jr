package com.chucknorris.chucknorrisapi.service;

import com.chucknorris.chucknorrisapi.model.ChuckNorrisJoke;
import com.chucknorris.chucknorrisapi.model.JokeResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

// == Servicio que se encarga de consumir la API de Chuck Norris ==

@Service
public class JokeService {

    private final WebClient webClient;
    // private final String baseUrl;

    public JokeService(@Value("${chuck.norris.api.base-url:https://api.chucknorris.io}") String baseUrl) {
        // this.baseUrl = baseUrl;
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    // == Obtener las diferentes categorías ==

    public List<String> getCategories() {
        try {
            return webClient.get()
                    .uri("/jokes/categories")
                    .retrieve()
                    .onStatus(HttpStatusCode::isError,
                            response -> Mono
                                    .error(new RuntimeException("Error fetching categories from Chuck Norris API")))
                    .bodyToMono(new ParameterizedTypeReference<List<String>>() {
                    })
                    .block();
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch categories: " + e.getMessage(), e);
        }
    }

    // == Verificar si la categoría existe ==

    public boolean categoryExists(String category) {
        try {
            List<String> categories = getCategories();
            return categories.contains(category.toLowerCase());
        } catch (Exception e) {
            return false;
        }
    }

    // == Obtener chiste aleatorio ==
    public JokeResponse getJokeByCategory(String category) {
        if (!categoryExists(category)) {
            throw new IllegalArgumentException("Category '" + category + "' does not exist");
        }

        try {
            ChuckNorrisJoke chuckJoke = webClient.get()
                    .uri("/jokes/random?category=" + category.toLowerCase())
                    .retrieve()
                    .onStatus(HttpStatusCode::isError,
                            response -> Mono.error(new RuntimeException("Error fetching joke from Chuck Norris API")))
                    .bodyToMono(ChuckNorrisJoke.class)
                    .block();

            if (chuckJoke == null) {
                throw new RuntimeException("No joke found for category: " + category);
            }

            return new JokeResponse(
                    chuckJoke.getId(),
                    chuckJoke.getUrl(),
                    category,
                    chuckJoke.getValue());
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch joke for category '" + category + "': " + e.getMessage(), e);
        }
    }

    // == Buscar un chiste manualmente ==

    public List<ChuckNorrisJoke> searchJokes(String query) {
        if (query == null || query.trim().isEmpty()) {
            throw new IllegalArgumentException("Search query cannot be empty");
        }

        try {
            SearchResult searchResult = webClient.get()
                    .uri("/jokes/search?query=" + query.trim())
                    .retrieve()
                    .onStatus(HttpStatusCode::isError,
                            response -> Mono.error(new RuntimeException("Error searching jokes from Chuck Norris API")))
                    .bodyToMono(SearchResult.class)
                    .block();

            return searchResult != null ? searchResult.getResult() : List.of();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Failed to search jokes with query '" + query + "': " + e.getMessage(), e);
        }
    }

    // == Mapear la respuesta de la búsqueda ==
    public static class SearchResult {
        private int total;
        private List<ChuckNorrisJoke> result;

        public SearchResult() {
        }

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public List<ChuckNorrisJoke> getResult() {
            return result;
        }

        public void setResult(List<ChuckNorrisJoke> result) {
            this.result = result;
        }
    }
}