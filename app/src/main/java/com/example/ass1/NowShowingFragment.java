package com.example.ass1;

import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.*;
import java.util.ArrayList;

public class NowShowingFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_now_showing, container, false);
        RecyclerView rv = view.findViewById(R.id.recyclerViewNowShowing);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        ArrayList<Movie> movies = new ArrayList<>();
        // isComingSoon = false → seats are bookable
        movies.add(new Movie("Jumanji 3", "Comedy/Action · 2h 3m",
                "https://www.youtube.com/watch?v=NqIakHm9t_I", R.drawable.movie1, false));
        movies.add(new Movie("Inside Out 2", "Comedy/Family · 1h 35m",
                "https://www.youtube.com/watch?v=LEjhY15eCx0", R.drawable.movie2, false));
        movies.add(new Movie("Ice Age", "Comedy/Adventure · 1h 34m",
                "https://www.youtube.com/watch?v=IbMWqcn7rUQ", R.drawable.movie3, false));

        rv.setAdapter(new MovieAdapter(movies, movie -> {
            if (getActivity() instanceof MainActivity)
                ((MainActivity) getActivity()).openSeatSelection(movie);
        }));
        return view;
    }
}