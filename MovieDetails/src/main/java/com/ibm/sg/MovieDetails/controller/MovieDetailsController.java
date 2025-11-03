package com.ibm.sg.MovieDetails.controller;

import com.ibm.sg.MovieDetails.model.Movie;
import com.ibm.sg.MovieDetails.service.MovieDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/movie")
public class MovieDetailsController {

    @Autowired
    private MovieDetailsService movieDetailsService;

    @GetMapping("")
    public List<Movie> movieDetails(){
        return movieDetailsService.getMovieList();
    }

    @GetMapping("/{userId}")
    public List<Movie> movieDetailsByUserId(@PathVariable int userId){
        return movieDetailsService.getMovieByUserId(userId);
    }
}
