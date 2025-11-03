package com.ibm.sg.MovieDetails.repository;

import com.ibm.sg.MovieDetails.model.Movie;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieDetailsRepository {

    public List<Movie> findMovies();

    public List<Movie> findMovieByUserId(int userId);
}
