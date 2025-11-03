package com.ibm.sg.MovieDetails.serviceImpl;

import com.ibm.sg.MovieDetails.model.Movie;
import com.ibm.sg.MovieDetails.repository.MovieDetailsRepository;
import com.ibm.sg.MovieDetails.service.MovieDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieDetailsServiceImpl implements MovieDetailsService {

    @Autowired
    private MovieDetailsRepository movieDetailsRepository;

    @Override
    public List<Movie> getMovieList() {
        return movieDetailsRepository.findMovies();
    }

    @Override
    public List<Movie> getMovieByUserId(int userId) {
        return movieDetailsRepository.findMovieByUserId(userId);
    }
}
