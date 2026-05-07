package com.example.movieapp.data.model;

import java.util.List;

public class CreditsResponse {
    private int id;
    private List<Cast> cast;

    public CreditsResponse() {}

    public int getId() { return id; }
    public List<Cast> getCast() { return cast; }
}
