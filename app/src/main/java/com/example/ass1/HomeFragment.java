package com.example.ass1;

import android.app.AlertDialog;
import android.content.*;
import android.os.Bundle;
import android.view.*;
import android.widget.ImageButton;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.*;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    // Parsed movie lists — shared with NowShowingFragment and ComingSoonFragment via adapter
    public static List<Movie> nowShowingMovies = new ArrayList<>();
    public static List<Movie> comingSoonMovies = new ArrayList<>();

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Load movies from JSON asset file
        loadMoviesFromJson();

        // Tab + ViewPager
        TabLayout tabLayout = view.findViewById(R.id.tabLayout);
        ViewPager2 viewPager = view.findViewById(R.id.viewPager);
        viewPager.setAdapter(new HomeTabAdapter(requireActivity()));

        new TabLayoutMediator(tabLayout, viewPager, (tab, pos) ->
                tab.setText(pos == 0 ? "Now Showing" : "Coming Soon")).attach();

        // Last Booking image button
        ImageButton btnLastBooking = view.findViewById(R.id.btn_last_booking);
        btnLastBooking.setOnClickListener(v -> showLastBookingDialog());
        ImageButton btnDrawer = view.findViewById(R.id.btn_open_drawer);
        btnDrawer.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).openDrawer();
            }
        });
        return view;
    }

    /**
     * Reads movies.json from assets/ folder and parses it into Movie objects.
     * Poster field in JSON is a drawable resource name (e.g. "poster1").
     */
    private void loadMoviesFromJson() {
        nowShowingMovies.clear();
        comingSoonMovies.clear();

        try {
            // Read JSON file from assets
            InputStream is = requireContext().getAssets().open("movies.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String jsonString = new String(buffer, StandardCharsets.UTF_8);

            // Parse JSON array
            JSONArray jsonArray = new JSONArray(jsonString);

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);

                String name        = obj.getString("name");
                String genre       = obj.getString("genre");
                String trailerUrl  = obj.getString("trailerUrl");
                String posterName  = obj.getString("poster");
                boolean isComingSoon = obj.getBoolean("isComingSoon");

                // Convert poster name string to actual drawable resource ID
                int posterId = requireContext().getResources().getIdentifier(
                        posterName, "drawable", requireContext().getPackageName());

                // Fallback if poster not found
                if (posterId == 0) posterId = R.drawable.movie1;

                Movie movie = new Movie(name, genre, trailerUrl, posterId, isComingSoon);

                if (isComingSoon) {
                    comingSoonMovies.add(movie);
                } else {
                    nowShowingMovies.add(movie);
                }
            }

        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    private void showLastBookingDialog() {
        SharedPreferences prefs = requireActivity()
                .getSharedPreferences("CineFastPrefs", Context.MODE_PRIVATE);
        String movie = prefs.getString("last_movie", null);

        AlertDialog.Builder b = new AlertDialog.Builder(requireContext());
        b.setTitle("Last Booking");

        if (movie == null || movie.trim().isEmpty()) {
            b.setMessage("No previous booking found.");
        } else {
            int seats = prefs.getInt("last_seats", 0);
            double price = Double.longBitsToDouble(prefs.getLong("last_price", 0));
            b.setMessage("Movie: " + movie +
                    "\nSeats: " + seats +
                    "\nTotal Price: $" + String.format("%.2f", price));
        }

        b.setPositiveButton("OK", null).show();
    }
}