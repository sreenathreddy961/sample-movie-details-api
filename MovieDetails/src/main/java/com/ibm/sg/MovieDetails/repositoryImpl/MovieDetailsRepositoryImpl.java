package com.ibm.sg.MovieDetails.repositoryImpl;

import com.ibm.sg.MovieDetails.model.Movie;
import com.ibm.sg.MovieDetails.repository.MovieDetailsRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MovieDetailsRepositoryImpl implements MovieDetailsRepository {

    @Override
    public List<Movie> findMovies() {

        List<Movie> movieList = new ArrayList<>();
        movieList.add(new Movie(1,1, "RRR", "This story is about friendship and achievement", 4.5, "Good movie"));
        movieList.add(new Movie(2,2, "War", "Good Movie", 4, "Good movie"));
        movieList.add(new Movie(3,1, "VIP", "Movie is all about power of engineering students", 4.5, "Very good movie"));
        movieList.add(new Movie(4,2, "Idiot", "Very funny movie", 5, "Extraordinary Movie"));

        return movieList;
    }

    @Override
    public List<Movie> findMovieByUserId(int userId) {

        List<Movie> movieList = new ArrayList<>();
        movieList.add(new Movie(1,1, "RRR", "This story is about friendship and achievement", 4.5, "Good movie"));
        movieList.add(new Movie(2,2, "War", "Good Movie", 4, "Good movie"));
        movieList.add(new Movie(3,1, "VIP", "Movie is all about power of engineering students", 4.5, "Very good movie"));
        movieList.add(new Movie(4,2, "Idiot", "Very funny movie", 5, "Extraordinary Movie"));

        return movieList.stream().filter(movie -> movie.getUserId() == userId).toList();
    }
}
