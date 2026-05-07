package com.example.movieapp.ui.home.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.movieapp.R;
import com.example.movieapp.data.model.Movie;
import com.example.movieapp.databinding.ItemMoviePosterSmallBinding;
import com.example.movieapp.ui.common.OnMovieClickListener;
import com.example.movieapp.util.Constants;

import java.util.List;

public class HorizontalMoviesAdapter extends RecyclerView.Adapter<HorizontalMoviesAdapter.ViewHolder> {
    private final List<Movie> movies;
    private final OnMovieClickListener listener;
    private final OnMovieClickListener.OnMovieLongClickListener longClickListener;

    public HorizontalMoviesAdapter(List<Movie> movies, OnMovieClickListener listener,
                                   OnMovieClickListener.OnMovieLongClickListener longClickListener) {
        this.movies = movies;
        this.listener = listener;
        this.longClickListener = longClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemMoviePosterSmallBinding binding = ItemMoviePosterSmallBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Movie movie = movies.get(position);
        holder.bind(movie);
    }

    @Override
    public int getItemCount() {
        return movies != null ? movies.size() : 0;
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemMoviePosterSmallBinding binding;

        ViewHolder(ItemMoviePosterSmallBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Movie movie) {
            if (movie.getPosterPath() != null) {
                Glide.with(binding.getRoot().getContext())
                        .load(Constants.IMAGE_BASE_URL + movie.getPosterPath())
                        .placeholder(R.drawable.placeholder_poster)
                        .into(binding.ivPoster);
            } else {
                binding.ivPoster.setImageResource(R.drawable.placeholder_poster);
            }

            binding.getRoot().setOnClickListener(v -> {
                if (listener != null) {
                    listener.onMovieClick(movie);
                }
            });

            binding.getRoot().setOnLongClickListener(v -> {
                if (longClickListener != null) {
                    longClickListener.onMovieLongClick(movie);
                    return true;
                }
                return false;
            });
        }
    }
}
