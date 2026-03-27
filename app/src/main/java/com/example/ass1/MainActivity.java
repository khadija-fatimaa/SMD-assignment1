package com.example.ass1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.fragment_container), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Load HomeFragment when MainActivity starts (only on first creation, not rotation)
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment(), false);
        }
    }

    // Central method for loading any fragment into the container
    private void loadFragment(Fragment fragment, boolean addToBackStack) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction transaction = fm.beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        if (addToBackStack) {
            transaction.addToBackStack(null); // allows Back button to go back
        }
        transaction.commit();
    }

    /**
     * Called by NowShowingFragment or ComingSoonFragment when user taps Book Seats.
     * This is the mediator method pattern — fragments don't navigate themselves,
     * they ask MainActivity to do it.
     */
    public void openSeatSelection(Movie movie) {
        // Pass movie data to SeatSelectionFragment via Bundle
        SeatSelectionFragment seatFragment = new SeatSelectionFragment();
        Bundle args = new Bundle();
        args.putString("MOVIE_NAME", movie.getName());
        args.putString("MOVIE_GENRE", movie.getGenre());
        seatFragment.setArguments(args);

        loadFragment(seatFragment, true); // true = add to back stack so back button works
    }
}