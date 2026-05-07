package com.example.movieapp.data.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MovieFull {
    private int id;
    private String title;

    @SerializedName("original_title")
    private String originalTitle;

    private String overview;

    @SerializedName("poster_path")
    private String posterPath;

    @SerializedName("backdrop_path")
    private String backdropPath;

    @SerializedName("vote_average")
    private double voteAverage;

    @SerializedName("release_date")
    private String releaseDate;

    private long budget;
    private int runtime;
    private String status;
    private String tagline;

    private List<Genre> genres;

    public MovieFull() {}

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getOriginalTitle() { return originalTitle; }
    public String getOverview() { return overview; }
    public String getPosterPath() { return posterPath; }
    public String getBackdropPath() { return backdropPath; }
    public double getVoteAverage() { return voteAverage; }
    public String getReleaseDate() { return releaseDate; }
    public long getBudget() { return budget; }
    public int getRuntime() { return runtime; }
    public String getStatus() { return status; }
    public String getTagline() { return tagline; }
    public List<Genre> getGenres() { return genres; }
}
