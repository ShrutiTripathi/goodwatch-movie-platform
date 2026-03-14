package com.shruti.goodWatch.service;

import com.shruti.goodWatch.dao.MovieDAO;
import com.shruti.goodWatch.model.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieDAO movieDAO;

    public List<Movie> getAllMovieInfo(){
        return movieDAO.findAll();

    }
    public Optional<Movie> getMovieById(int movieId){
        return movieDAO.findById(movieId);

    }
    public String saveMovie(Movie movie){
        movieDAO.save(movie);
        return "Added movie with id: "+movie.getMovieId();
    }
    public String deleteMovieById(int movieId){
        movieDAO.deleteById(movieId);
        return "Deleted movie with id: "+movieId;
    }

}
