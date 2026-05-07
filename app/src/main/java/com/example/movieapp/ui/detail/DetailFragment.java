package com.example.movieapp.ui.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.example.movieapp.R;
import com.example.movieapp.data.model.Genre;
import com.example.movieapp.data.model.MovieFull;
import com.example.movieapp.databinding.FragmentDetailBinding;
import com.example.movieapp.ui.detail.adapters.CastAdapter;
import com.example.movieapp.util.Constants;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class DetailFragment extends Fragment {

    private static final String ARG_MOVIE_ID = "movieId";

    private FragmentDetailBinding binding;
    private DetailViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        int movieId = getArguments() != null ? getArguments().getInt(ARG_MOVIE_ID, -1) : -1;

        if (movieId == -1) {
            Toast.makeText(getContext(), getString(R.string.error_loading), Toast.LENGTH_SHORT).show();
            navigateBack();
            return;
        }

        setupViewModel(movieId);
        setupBackButton();
    }

    private void setupViewModel(int movieId) {
        DetailViewModelFactory factory = new DetailViewModelFactory(movieId);
        viewModel = new ViewModelProvider(this, factory).get(DetailViewModel.class);

        viewModel.getUiState().observe(getViewLifecycleOwner(), state -> {
            switch (state.status) {
                case LOADING:
                    binding.progressBar.setVisibility(View.VISIBLE);
                    binding.scrollView.setVisibility(View.GONE);
                    break;
                case SUCCESS:
                    binding.progressBar.setVisibility(View.GONE);
                    binding.scrollView.setVisibility(View.VISIBLE);
                    if (state.data != null) {
                        displayMovieDetail(state.data);
                    }
                    break;
                case ERROR:
                    binding.progressBar.setVisibility(View.GONE);
                    Toast.makeText(getContext(), getString(R.string.error_loading), Toast.LENGTH_LONG).show();
                    break;
            }
        });
    }

    private void displayMovieDetail(DetailViewModel.DetailData data) {
        MovieFull movie = data.movie;

        if (movie == null) return;

        // Titulo
        binding.tvTitle.setText(movie.getTitle());

        // Titulo original
        binding.tvOriginalTitle.setText(movie.getOriginalTitle());

        // Rating con estrella
        binding.tvRating.setText(String.format(Locale.getDefault(), "★ %.1f", movie.getVoteAverage()));

        // Generos
        if (movie.getGenres() != null && !movie.getGenres().isEmpty()) {
            String genres = movie.getGenres().stream()
                    .map(Genre::getName)
                    .collect(Collectors.joining(", "));
            binding.tvGenres.setText(genres);
        } else {
            binding.tvGenres.setVisibility(View.GONE);
        }

        // Overview
        if (movie.getOverview() != null && !movie.getOverview().isEmpty()) {
            binding.tvOverview.setText(movie.getOverview());
        } else {
            binding.tvOverview.setText(R.string.no_overview);
        }

        // Budget formateado ($XXX,XXX,XXX.00)
        if (movie.getBudget() > 0) {
            NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.US);
            binding.tvBudget.setText(formatter.format(movie.getBudget()));
        } else {
            binding.tvBudget.setText(R.string.no_budget);
        }

        // Poster
        if (movie.getPosterPath() != null) {
            Glide.with(this)
                    .load(Constants.IMAGE_BASE_URL + movie.getPosterPath())
                    .placeholder(R.drawable.placeholder_poster)
                    .into(binding.ivPoster);
        } else {
            binding.ivPoster.setImageResource(R.drawable.placeholder_poster);
        }

        // Cast
        if (data.cast != null && !data.cast.isEmpty()) {
            List<com.example.movieapp.data.model.Cast> limitedCast = data.cast.size() > 10
                    ? data.cast.subList(0, 10)
                    : data.cast;
            CastAdapter castAdapter = new CastAdapter(limitedCast);
            binding.rvCast.setLayoutManager(
                    new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
            binding.rvCast.setAdapter(castAdapter);
        }
    }

    private void setupBackButton() {
        binding.btnBack.setOnClickListener(v -> navigateBack());
    }

    private void navigateBack() {
        if (getView() != null) {
            Navigation.findNavController(getView()).popBackStack();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
