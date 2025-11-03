package com.ibm.sg.MovieDetails.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Movie {

    public int movieId;
    public int userId;
    public String movieName;
    public String movieDesc;
    public double movieRating;
    public String movieFeedback;

    public Movie(int movieId, int userId, String movieName, String movieDesc, double movieRating, String movieFeedback) {
        this.movieId = movieId;
        this.userId = userId;
        this.movieName = movieName;
        this.movieDesc = movieDesc;
        this.movieRating = movieRating;
        this.movieFeedback = movieFeedback;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getMovieDesc() {
        return movieDesc;
    }

    public void setMovieDesc(String movieDesc) {
        this.movieDesc = movieDesc;
    }

    public double getMovieRating() {
        return movieRating;
    }

    public void setMovieRating(double movieRating) {
        this.movieRating = movieRating;
    }

    public String getMovieFeedback() {
        return movieFeedback;
    }

    public void setMovieFeedback(String movieFeedback) {
        this.movieFeedback = movieFeedback;
    }
}