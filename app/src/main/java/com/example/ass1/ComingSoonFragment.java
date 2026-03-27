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

public class ComingSoonFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_coming_soon, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewComingSoon);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Different set of movies for the Coming Soon tab
        ArrayList<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Avatar 3", "Sci-Fi/Action · 2h 45m",
                "https://www.youtube.com/watch?v=placeholder1", R.drawable.movie1));
        movies.add(new Movie("The Lion King 2", "Animation/Drama · 2h 0m",
                "https://www.youtube.com/watch?v=placeholder2", R.drawable.movie2));
        movies.add(new Movie("Fast & Furious 11", "Action/Thriller · 2h 10m",
                "https://www.youtube.com/watch?v=placeholder3", R.drawable.movie3));

        MovieAdapter adapter = new MovieAdapter(movies, movie -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).openSeatSelection(movie);
            }
        });

        recyclerView.setAdapter(adapter);
        return view;
    }
}