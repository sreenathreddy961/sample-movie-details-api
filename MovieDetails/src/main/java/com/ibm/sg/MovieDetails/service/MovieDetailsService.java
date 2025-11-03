package com.ibm.sg.MovieDetails.service;

import com.ibm.sg.MovieDetails.model.Movie;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MovieDetailsService {

    public List<Movie> getMovieList();

    public List<Movie> getMovieByUserId(int userId);
}
