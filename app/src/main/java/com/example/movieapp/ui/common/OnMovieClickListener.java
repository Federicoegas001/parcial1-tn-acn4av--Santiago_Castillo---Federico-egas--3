package com.example.movieapp.ui.common;

import com.example.movieapp.data.model.Movie;

public interface OnMovieClickListener {
    void onMovieClick(Movie movie);

    interface OnMovieLongClickListener {
        void onMovieLongClick(Movie movie);
    }
}
