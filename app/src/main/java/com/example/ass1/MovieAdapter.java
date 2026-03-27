package com.example.ass1;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    // Callback interface so the fragment can react to "Book Seats" clicks
    public interface OnBookSeatsClickListener {
        void onBookSeats(Movie movie);
    }

    private final ArrayList<Movie> movieList;
    private final OnBookSeatsClickListener listener;

    public MovieAdapter(ArrayList<Movie> movieList, OnBookSeatsClickListener listener) {
        this.movieList = movieList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate item_movie.xml for each row
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);

        // Fill in the views with data from the Movie object
        holder.moviePoster.setImageResource(movie.getPosterResId());
        holder.movieName.setText(movie.getName());
        holder.movieGenre.setText(movie.getGenre());

        // Trailer button opens the URL in browser
        holder.btnTrailer.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(movie.getTrailerUrl()));
            v.getContext().startActivity(intent);
        });

        // Book Seats button delegates back to the fragment via the interface
        holder.btnBookSeats.setOnClickListener(v -> listener.onBookSeats(movie));
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    // ViewHolder caches the views for each row so findViewById isn't called repeatedly
    static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView moviePoster;
        TextView movieName, movieGenre;
        MaterialButton btnBookSeats, btnTrailer;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            moviePoster = itemView.findViewById(R.id.moviePoster);
            movieName = itemView.findViewById(R.id.movieName);
            movieGenre = itemView.findViewById(R.id.movieGenre);
            btnBookSeats = itemView.findViewById(R.id.btnBookSeats);
            btnTrailer = itemView.findViewById(R.id.btnTrailer);
        }
    }
}