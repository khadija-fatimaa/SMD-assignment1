package com.example.ass1;

public class Movie {
    private String name;
    private String genre;
    private String trailerUrl;
    private int posterResId; // drawable resource ID

    public Movie(String name, String genre, String trailerUrl, int posterResId) {
        this.name = name;
        this.genre = genre;
        this.trailerUrl = trailerUrl;
        this.posterResId = posterResId;
    }

    public String getName() { return name; }
    public String getGenre() { return genre; }
    public String getTrailerUrl() { return trailerUrl; }
    public int getPosterResId() { return posterResId; }
}