package com.example.ass1;

import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;
import java.util.ArrayList;

public class ComingSoonFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_coming_soon, container, false);
        RecyclerView rv = view.findViewById(R.id.recyclerViewComingSoon);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        ArrayList<Movie> movies = new ArrayList<>();
        // isComingSoon = true -> seats are disabled in SeatSelectionFragment
        movies.add(new Movie("Avatar 3", "Sci-Fi/Action · 2h 45m",
                "https://www.youtube.com/watch?v=d9MyW72ELq0", R.drawable.movie11, true));
        movies.add(new Movie("The Lion King 2", "Animation/Drama · 2h 0m",
                "https://www.youtube.com/watch?v=6ciYOf2EQU0", R.drawable.movie22, true));
        movies.add(new Movie("Fast & Furious 11", "Action/Thriller · 2h 10m",
                "https://www.youtube.com/watch?v=eoOaKN4qCKw", R.drawable.movie33, true));

        rv.setAdapter(new MovieAdapter(movies, movie -> {
            if (getActivity() instanceof MainActivity)
                ((MainActivity) getActivity()).openSeatSelection(movie);
        }));
        return view;
    }
}