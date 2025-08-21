package com.example.api_client.service;

import com.example.api_client.model.MovieResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MovieServiceImpl implements MovieServiceInterface {

    private final RestTemplate restTemplate;

    @Autowired
    public MovieServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public MovieResponse fetchMovies() {
        String apiUrl = "https://jsonmock.hackerrank.com/api/movies/search/?Title=waterworld";
        return restTemplate.getForObject(apiUrl, MovieResponse.class);
    }

}
