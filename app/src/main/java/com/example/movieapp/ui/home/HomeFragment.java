package com.example.movieapp.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.example.movieapp.R;
import com.example.movieapp.data.model.Movie;
import com.example.movieapp.data.repository.FavoritesRepository;
import com.example.movieapp.data.repository.MovieRepository;
import com.example.movieapp.databinding.FragmentHomeBinding;
import com.example.movieapp.ui.common.OnMovieClickListener;
import com.example.movieapp.ui.home.adapters.HorizontalMoviesAdapter;
import com.example.movieapp.ui.home.adapters.MoviePageTransformer;
import com.example.movieapp.ui.home.adapters.MoviePosterAdapter;
import com.example.movieapp.util.Constants;

import java.util.Locale;

public class HomeFragment extends Fragment implements OnMovieClickListener, OnMovieClickListener.OnMovieLongClickListener {

    private FragmentHomeBinding binding;
    private HomeViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupWindowInsets();
        setupViewModel();
        setupClearButton();
    }

    private void setupWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, 0);
            return insets;
        });
    }

    private void setupViewModel() {
        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);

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
                        setupUI(state.data);
                    }
                    break;
                case ERROR:
                    binding.progressBar.setVisibility(View.GONE);
                    Toast.makeText(getContext(), getString(R.string.error_loading), Toast.LENGTH_LONG).show();
                    break;
            }
        });
    }

    private void setupUI(MovieRepository.HomeData data) {
        // ViewPager2 carrusel (Now Playing)
        if (data.nowPlaying != null && !data.nowPlaying.isEmpty()) {
            MoviePosterAdapter carouselAdapter = new MoviePosterAdapter(data.nowPlaying, this, this);
            binding.vpNowPlaying.setAdapter(carouselAdapter);
            binding.vpNowPlaying.setOffscreenPageLimit(3);
            binding.vpNowPlaying.setPageTransformer(new MoviePageTransformer());
        }

        // RecyclerView Popular
        if (data.popular != null) {
            HorizontalMoviesAdapter popularAdapter = new HorizontalMoviesAdapter(data.popular, this, this);
            binding.rvPopular.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
            binding.rvPopular.setAdapter(popularAdapter);
        }

        // RecyclerView Top Rated
        if (data.topRated != null) {
            HorizontalMoviesAdapter topRatedAdapter = new HorizontalMoviesAdapter(data.topRated, this, this);
            binding.rvTopRated.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
            binding.rvTopRated.setAdapter(topRatedAdapter);
        }

        // RecyclerView Upcoming
        if (data.upcoming != null) {
            HorizontalMoviesAdapter upcomingAdapter = new HorizontalMoviesAdapter(data.upcoming, this, this);
            binding.rvUpcoming.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
            binding.rvUpcoming.setAdapter(upcomingAdapter);
        }
    }

    private void setupClearButton() {
        binding.btnClearFavoritos.setOnClickListener(v -> {
            binding.llFavoritos.removeAllViews();
            FavoritesRepository.clear();
        });
    }

    @Override
    public void onMovieClick(Movie movie) {
        // Navegar a DetailFragment
        Bundle args = new Bundle();
        args.putInt("movieId", movie.getId());
        Navigation.findNavController(requireView())
                .navigate(R.id.action_home_to_detail, args);
    }

    @Override
    public void onMovieLongClick(Movie movie) {
        // Agregar a favoritos con long press
        addFavoriteDynamically(movie);
    }

    /**
     * CUMPLE REQUISITO: Elemento dinamico creado en Java (fuera del XML)
     * Este metodo infla item_favorito.xml y lo agrega al LinearLayout llFavoritos
     */
    private void addFavoriteDynamically(Movie movie) {
        // Evita duplicados
        if (!FavoritesRepository.add(movie.getId())) {
            return;
        }

        // Inflar el layout del item favorito dinamicamente
        View item = LayoutInflater.from(getContext())
                .inflate(R.layout.item_favorito, binding.llFavoritos, false);

        // Obtener referencias a los views
        TextView title = item.findViewById(R.id.tvFavTitle);
        TextView rating = item.findViewById(R.id.tvFavRating);
        ImageView poster = item.findViewById(R.id.ivFavPoster);

        // Configurar datos
        title.setText(movie.getTitle());
        rating.setText(String.format(Locale.getDefault(), "★ %.1f", movie.getVoteAverage()));

        // Cargar imagen con Glide
        if (movie.getPosterPath() != null) {
            Glide.with(this)
                    .load(Constants.IMAGE_BASE_URL + movie.getPosterPath())
                    .placeholder(R.drawable.placeholder_poster)
                    .into(poster);
        }

        // Click en favorito lo remueve
        item.setOnClickListener(v -> {
            binding.llFavoritos.removeView(item);
            FavoritesRepository.remove(movie.getId());
        });

        // ELEMENTO DINAMICO CREADO EN JAVA - Agregar al LinearLayout
        binding.llFavoritos.addView(item);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
