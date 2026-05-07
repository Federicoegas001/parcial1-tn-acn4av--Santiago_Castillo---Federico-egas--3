package com.example.movieapp.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.movieapp.data.repository.MovieRepository;
import com.example.movieapp.ui.common.UiState;

public class HomeViewModel extends ViewModel {
    private final MutableLiveData<UiState<MovieRepository.HomeData>> uiState = new MutableLiveData<>();
    private final MovieRepository repository = new MovieRepository();

    public HomeViewModel() {
        loadMovies();
    }

    public LiveData<UiState<MovieRepository.HomeData>> getUiState() {
        return uiState;
    }

    private void loadMovies() {
        uiState.setValue(UiState.loading());
        repository.getHomeMovies(new MovieRepository.RepoCallback<MovieRepository.HomeData>() {
            @Override
            public void onSuccess(MovieRepository.HomeData data) {
                uiState.postValue(UiState.success(data));
            }

            @Override
            public void onError(String message) {
                uiState.postValue(UiState.error(message));
            }
        });
    }

    public void refresh() {
        loadMovies();
    }
}
