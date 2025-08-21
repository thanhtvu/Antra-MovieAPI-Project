package com.example.api_client.controller;

import com.example.api_client.model.MovieResponse;
import com.example.api_client.service.MovieServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MovieController {

    private final MovieServiceInterface movieService;

    @Autowired
    public MovieController(MovieServiceInterface movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/movies")
    public MovieResponse getMovies() {
        return movieService.fetchMovies();
    }

}
