package com.shruti.goodWatch.controller;

import com.shruti.goodWatch.model.Movie;
import com.shruti.goodWatch.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping("/movies")
    public List<Movie> getAllMoviesInfo() {
        return movieService.getAllMovieInfo();
    }

    @GetMapping("/movie/{movieId}")
    public Optional<Movie> getMovieInfoById(@PathVariable("movieId") int movieId) {
        return movieService.getMovieById(movieId);
    }

    @PostMapping("/movie")
    public String saveMovie(@RequestBody Movie movie) {
        return movieService.saveMovie(movie);
    }

    @DeleteMapping("/movie/{movieId}")
    public String deleteMovieById(@PathVariable int movieId) {
        return movieService.deleteMovieById(movieId);
    }
}
