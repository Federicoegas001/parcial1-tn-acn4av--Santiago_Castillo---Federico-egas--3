package com.example.movieapp.data.repository;

import androidx.annotation.NonNull;

import com.example.movieapp.data.model.Movie;
import com.example.movieapp.data.model.MovieDBResponse;
import com.example.movieapp.data.remote.RetrofitClient;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MovieRepository {

    public interface RepoCallback<T> {
        void onSuccess(T data);
        void onError(String message);
    }

    public static class HomeData {
        public List<Movie> nowPlaying;
        public List<Movie> popular;
        public List<Movie> topRated;
        public List<Movie> upcoming;
    }

    public void getHomeMovies(RepoCallback<HomeData> callback) {
        HomeData data = new HomeData();
        AtomicInteger pending = new AtomicInteger(4);
        AtomicBoolean errored = new AtomicBoolean(false);

        // Now Playing
        RetrofitClient.getApi().getNowPlaying().enqueue(new Callback<MovieDBResponse>() {
            @Override
            public void onResponse(@NonNull Call<MovieDBResponse> call, @NonNull Response<MovieDBResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.nowPlaying = response.body().getResults();
                }
                checkComplete(pending, errored, data, callback);
            }

            @Override
            public void onFailure(@NonNull Call<MovieDBResponse> call, @NonNull Throwable t) {
                handleError(errored, callback, t.getMessage());
            }
        });

        // Popular
        RetrofitClient.getApi().getPopular().enqueue(new Callback<MovieDBResponse>() {
            @Override
            public void onResponse(@NonNull Call<MovieDBResponse> call, @NonNull Response<MovieDBResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.popular = response.body().getResults();
                }
                checkComplete(pending, errored, data, callback);
            }

            @Override
            public void onFailure(@NonNull Call<MovieDBResponse> call, @NonNull Throwable t) {
                handleError(errored, callback, t.getMessage());
            }
        });

        // Top Rated
        RetrofitClient.getApi().getTopRated().enqueue(new Callback<MovieDBResponse>() {
            @Override
            public void onResponse(@NonNull Call<MovieDBResponse> call, @NonNull Response<MovieDBResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.topRated = response.body().getResults();
                }
                checkComplete(pending, errored, data, callback);
            }

            @Override
            public void onFailure(@NonNull Call<MovieDBResponse> call, @NonNull Throwable t) {
                handleError(errored, callback, t.getMessage());
            }
        });

        // Upcoming
        RetrofitClient.getApi().getUpcoming().enqueue(new Callback<MovieDBResponse>() {
            @Override
            public void onResponse(@NonNull Call<MovieDBResponse> call, @NonNull Response<MovieDBResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.upcoming = response.body().getResults();
                }
                checkComplete(pending, errored, data, callback);
            }

            @Override
            public void onFailure(@NonNull Call<MovieDBResponse> call, @NonNull Throwable t) {
                handleError(errored, callback, t.getMessage());
            }
        });
    }

    private void checkComplete(AtomicInteger pending, AtomicBoolean errored, HomeData data, RepoCallback<HomeData> callback) {
        if (pending.decrementAndGet() == 0 && !errored.get()) {
            callback.onSuccess(data);
        }
    }

    private void handleError(AtomicBoolean errored, RepoCallback<HomeData> callback, String message) {
        if (errored.compareAndSet(false, true)) {
            callback.onError(message);
        }
    }
}
