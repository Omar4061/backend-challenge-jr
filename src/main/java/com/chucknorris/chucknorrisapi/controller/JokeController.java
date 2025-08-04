package com.chucknorris.chucknorrisapi.controller;

import com.chucknorris.chucknorrisapi.model.ChuckNorrisJoke;
import com.chucknorris.chucknorrisapi.model.JokeResponse;
import com.chucknorris.chucknorrisapi.service.JokeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class JokeController {

    @Autowired
    private JokeService jokeService;

    // == Endpoint para obtener las categorías ==
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getCategories() {
        try {
            List<String> categories = jokeService.getCategories();
            return ResponseEntity.ok(categories);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // == Endpoint para obtener un chiste por categoría ==
    @GetMapping("/joke/{category}")
    public ResponseEntity<JokeResponse> getJokeByCategory(@PathVariable String category) {
        try {
            JokeResponse joke = jokeService.getJokeByCategory(category);
            return ResponseEntity.ok(joke);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // == Endpoint para buscar chistes manualmente ==
    @GetMapping("/search")
    public ResponseEntity<List<ChuckNorrisJoke>> searchJokes(@RequestParam String query) {
        try {
            List<ChuckNorrisJoke> jokes = jokeService.searchJokes(query);
            return ResponseEntity.ok(jokes);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}