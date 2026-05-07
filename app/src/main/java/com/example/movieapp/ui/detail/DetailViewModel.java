package com.example.movieapp.ui.detail;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.movieapp.data.model.Cast;
import com.example.movieapp.data.model.CreditsResponse;
import com.example.movieapp.data.model.MovieFull;
import com.example.movieapp.data.remote.RetrofitClient;
import com.example.movieapp.ui.common.UiState;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailViewModel extends ViewModel {

    private final MutableLiveData<UiState<DetailData>> uiState = new MutableLiveData<>();
    private final int movieId;

    public DetailViewModel(int movieId) {
        this.movieId = movieId;
        loadMovieDetail();
    }

    public LiveData<UiState<DetailData>> getUiState() {
        return uiState;
    }

    private void loadMovieDetail() {
        uiState.setValue(UiState.loading());

        DetailData data = new DetailData();
        AtomicInteger pending = new AtomicInteger(2);
        AtomicBoolean errored = new AtomicBoolean(false);

        // Get movie details
        RetrofitClient.getApi().getMovieDetail(movieId).enqueue(new Callback<MovieFull>() {
            @Override
            public void onResponse(@NonNull Call<MovieFull> call, @NonNull Response<MovieFull> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.movie = response.body();
                }
                checkComplete(pending, errored, data);
            }

            @Override
            public void onFailure(@NonNull Call<MovieFull> call, @NonNull Throwable t) {
                handleError(errored, t.getMessage());
            }
        });

        // Get movie credits
        RetrofitClient.getApi().getMovieCredits(movieId).enqueue(new Callback<CreditsResponse>() {
            @Override
            public void onResponse(@NonNull Call<CreditsResponse> call, @NonNull Response<CreditsResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    data.cast = response.body().getCast();
                }
                checkComplete(pending, errored, data);
            }

            @Override
            public void onFailure(@NonNull Call<CreditsResponse> call, @NonNull Throwable t) {
                handleError(errored, t.getMessage());
            }
        });
    }

    private void checkComplete(AtomicInteger pending, AtomicBoolean errored, DetailData data) {
        if (pending.decrementAndGet() == 0 && !errored.get()) {
            uiState.postValue(UiState.success(data));
        }
    }

    private void handleError(AtomicBoolean errored, String message) {
        if (errored.compareAndSet(false, true)) {
            uiState.postValue(UiState.error(message));
        }
    }

    public static class DetailData {
        public MovieFull movie;
        public List<Cast> cast;
    }
}
