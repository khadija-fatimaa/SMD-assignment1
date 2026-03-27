package com.example.ass1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.*;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if (savedInstanceState == null)
            loadFragment(new HomeFragment(), false);
    }

    private void loadFragment(Fragment f, boolean backStack) {
        FragmentTransaction tx = getSupportFragmentManager().beginTransaction();
        tx.replace(R.id.fragment_container, f);
        if (backStack) tx.addToBackStack(null);
        tx.commit();
    }

    /** Called by Now/ComingSoon fragments when user taps Book Seats */
    public void openSeatSelection(Movie movie) {
        Bundle args = new Bundle();
        args.putString("MOVIE_NAME",      movie.getName());
        args.putString("MOVIE_GENRE",     movie.getGenre());
        args.putString("TRAILER_URL",     movie.getTrailerUrl());
        args.putBoolean("IS_COMING_SOON", movie.isComingSoon());
        SeatSelectionFragment f = new SeatSelectionFragment();
        f.setArguments(args);
        loadFragment(f, true);
    }

    /** Called by SeatSelectionFragment when user taps Get Snacks */
    public void openSnacks(String movieName, int seats, double ticketPrice) {
        Bundle args = new Bundle();
        args.putString("MOVIE_NAME",    movieName);
        args.putInt("SELECTED_SEATS",   seats);
        args.putDouble("TICKET_PRICE",  ticketPrice);
        SnacksFragment f = new SnacksFragment();
        f.setArguments(args);
        loadFragment(f, true);
    }

    /** Called by Seat or Snacks fragment to navigate to Ticket Summary */
    public void openTicketSummary(String movieName, int seats, double ticketPrice,
                                  int q0, int q1, int q2, int q3, double snackTotal) {
        Bundle args = new Bundle();
        args.putString("MOVIE_NAME",   movieName);
        args.putInt("SELECTED_SEATS",  seats);
        args.putDouble("TICKET_PRICE", ticketPrice);
        args.putInt("QTY0", q0); args.putInt("QTY1", q1);
        args.putInt("QTY2", q2); args.putInt("QTY3", q3);
        args.putDouble("SNACK_TOTAL",  snackTotal);
        TicketSummaryFragment f = new TicketSummaryFragment();
        f.setArguments(args);
        loadFragment(f, true);
    }
}