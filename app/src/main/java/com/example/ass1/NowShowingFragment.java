package com.example.ass1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class NowShowingFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_now_showing, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewNowShowing);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Build the movie list
        ArrayList<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Jumanji 3", "Comedy/Action · 2h 3m",
                "https://share.google/lpYKV1RX70cGHFxaR", R.drawable.movie1));
        movies.add(new Movie("Inside Out", "Comedy/Family · 1h 35m",
                "https://share.google/M2cUnAtWbEMR2HiYP", R.drawable.movie2));
        movies.add(new Movie("Ice Age", "Comedy/Adventure · 1h 34m",
                "https://share.google/GCtM9Q7aCxecRXcSs", R.drawable.movie3));

        // When Book Seats is clicked, tell MainActivity to navigate
        MovieAdapter adapter = new MovieAdapter(movies, movie -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).openSeatSelection(movie);
            }
        });

        recyclerView.setAdapter(adapter);
        return view;
    }
}