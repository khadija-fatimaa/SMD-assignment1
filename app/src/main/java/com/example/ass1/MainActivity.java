package com.example.ass1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private static final String PREF_NAME = "cinefast_session_pref_v3";
    private static final String TAG       = "CineFAST"; // Required by assignment

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Required toast — tag "CineFAST"
        Log.d(TAG, "MainActivity launched");
        Toast.makeText(this, "Welcome to CineFAST!", Toast.LENGTH_SHORT).show();

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Setup DrawerLayout
        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.navigation_view);
        navigationView.setNavigationItemSelectedListener(this);

        // Hamburger icon toggle
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Load Home fragment on start
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment(), false);
            navigationView.setCheckedItem(R.id.nav_home);
        }
    }
    public void openDrawer() {
        drawerLayout.openDrawer(GravityCompat.START);
    }
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_home) {
            loadFragment(new HomeFragment(), false);
        } else if (id == R.id.nav_my_bookings) {
            loadFragment(new MyBookingsFragment(), true);
        } else if (id == R.id.nav_logout) {
            logout();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void logout() {
        // Clear session
        getSharedPreferences(PREF_NAME, MODE_PRIVATE).edit().clear().apply();
        // Sign out from Firebase
        FirebaseAuth.getInstance().signOut();
        // Go to Login
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    // ─── Fragment helpers (called by child fragments) ───────────────────────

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
        args.putString("MOVIE_NAME",   movieName);
        args.putInt("SELECTED_SEATS",  seats);
        args.putDouble("TICKET_PRICE", ticketPrice);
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