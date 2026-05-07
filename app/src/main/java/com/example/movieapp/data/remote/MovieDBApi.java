package com.example.movieapp.data.remote;

import com.example.movieapp.data.model.CreditsResponse;
import com.example.movieapp.data.model.MovieDBResponse;
import com.example.movieapp.data.model.MovieFull;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface MovieDBApi {
    @GET("now_playing")
    Call<MovieDBResponse> getNowPlaying();

    @GET("popular")
    Call<MovieDBResponse> getPopular();

    @GET("top_rated")
    Call<MovieDBResponse> getTopRated();

    @GET("upcoming")
    Call<MovieDBResponse> getUpcoming();

    @GET("{movieId}")
    Call<MovieFull> getMovieDetail(@Path("movieId") int movieId);

    @GET("{movieId}/credits")
    Call<CreditsResponse> getMovieCredits(@Path("movieId") int movieId);
}
