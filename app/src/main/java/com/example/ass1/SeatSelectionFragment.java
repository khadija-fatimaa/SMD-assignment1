package com.example.ass1;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;

public class SeatSelectionFragment extends Fragment {

    private static final String PREFS = "CineFastPrefs";

    private GridLayout grid;
    private int selectedCount = 0;
    private boolean[] seatStates  = new boolean[54]; // currently selected this session
    private boolean[] bookedSeats = new boolean[54]; // permanently booked (persisted)

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_seat_selection, container, false);

        Bundle args = getArguments();
        String movieName     = args != null ? args.getString("MOVIE_NAME", "")        : "";
        String trailerUrl    = args != null ? args.getString("TRAILER_URL", "")       : "";
        boolean isComingSoon = args != null && args.getBoolean("IS_COMING_SOON", false);

        // Load previously booked seats from SharedPreferences
        loadBookedSeats(movieName);

        ((TextView) view.findViewById(R.id.tv_movie_name)).setText(movieName);
        ((TextView) view.findViewById(R.id.tv_movie_info)).setText("Hall 3  •  7:30 PM  •  16 Feb");

        grid = view.findViewById(R.id.seat_grid);
        TextView tvSelected = view.findViewById(R.id.tv_selected_count);

        MaterialButton btnConfirm    = view.findViewById(R.id.btn_confirm_booking);
        MaterialButton btnSnacks     = view.findViewById(R.id.btn_proceed_snacks);
        MaterialButton btnComingSoon = view.findViewById(R.id.btn_coming_soon);
        MaterialButton btnTrailer    = view.findViewById(R.id.btn_watch_trailer);

        if (isComingSoon) {
            btnConfirm.setVisibility(View.GONE);
            btnSnacks.setVisibility(View.GONE);
            btnComingSoon.setVisibility(View.VISIBLE);
            btnTrailer.setVisibility(View.VISIBLE);
            btnComingSoon.setEnabled(false);
        } else {
            btnComingSoon.setVisibility(View.GONE);
            btnTrailer.setVisibility(View.GONE);
        }

        buildGrid(isComingSoon, tvSelected);

        btnTrailer.setOnClickListener(v ->
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(trailerUrl))));

        btnSnacks.setOnClickListener(v -> {
            if (selectedCount == 0) {
                Toast.makeText(getContext(), "Select a seat first.", Toast.LENGTH_SHORT).show();
                return;
            }
            if (getActivity() instanceof MainActivity)
                ((MainActivity) getActivity()).openSnacks(movieName, selectedCount, selectedCount * 10.0);
        });

        btnConfirm.setOnClickListener(v -> {
            if (selectedCount == 0) {
                Toast.makeText(getContext(), "Select a seat first.", Toast.LENGTH_SHORT).show();
                return;
            }
            // Persist the newly selected seats so they show as booked on return
            saveBookedSeats(movieName);

            Toast.makeText(getContext(), "Booking Confirmed!", Toast.LENGTH_SHORT).show();
            if (getActivity() instanceof MainActivity)
                ((MainActivity) getActivity()).openTicketSummary(
                        movieName, selectedCount, selectedCount * 10.0,
                        0, 0, 0, 0, 0.0);
        });

        return view;
    }

    // ── Seat grid ────────────────────────────────────────────────────────────

    private void buildGrid(boolean disabled, TextView tvSelected) {
        grid.removeAllViews();
        for (int i = 0; i < 54; i++) {
            MaterialButton seat = new MaterialButton(requireContext());
            GridLayout.LayoutParams p = new GridLayout.LayoutParams();
            p.width = 80; p.height = 80; p.setMargins(10, 10, 10, 10);
            seat.setLayoutParams(p);
            seat.setText("");
            seat.setCornerRadius(12);

            if (disabled) {
                // Coming-soon screen: all seats locked
                seat.setBackgroundColor(Color.DKGRAY);
                seat.setEnabled(false);

            } else if (bookedSeats[i]) {
                // Already booked in a previous session: dark grey, not clickable
                seat.setBackgroundColor(Color.DKGRAY);
                seat.setEnabled(false);

            } else {
                // Available seat
                final int idx = i;
                seat.setBackgroundColor(Color.GREEN);
                seat.setOnClickListener(v -> {
                    if (seatStates[idx]) {
                        seat.setBackgroundColor(Color.GREEN);
                        seatStates[idx] = false;
                        selectedCount--;
                    } else {
                        seat.setBackgroundColor(Color.GRAY);
                        seatStates[idx] = true;
                        selectedCount++;
                    }
                    tvSelected.setText("Seats Selected: " + selectedCount);
                });
            }
            grid.addView(seat);
        }
        tvSelected.setText("Seats Selected: 0");
    }

    // ── SharedPreferences helpers ─────────────────────────────────────────────

    /**
     * Load booked seat indices for this movie from SharedPreferences
     * and mark them in the bookedSeats[] array.
     */
    private void loadBookedSeats(String movieName) {
        SharedPreferences prefs = requireActivity()
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        // Key is per-movie so different films don't share seat data
        String key = "booked_seats_" + movieName;
        String saved = prefs.getString(key, "");
        if (!saved.isEmpty()) {
            for (String part : saved.split(",")) {
                try {
                    int idx = Integer.parseInt(part.trim());
                    if (idx >= 0 && idx < 54) bookedSeats[idx] = true;
                } catch (NumberFormatException ignored) {}
            }
        }
    }

    /**
     * Merge currently selected seats into the persisted booked list for this movie.
     */
    private void saveBookedSeats(String movieName) {
        // Merge newly selected into bookedSeats
        for (int i = 0; i < 54; i++) {
            if (seatStates[i]) bookedSeats[i] = true;
        }

        // Serialize to comma-separated string
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 54; i++) {
            if (bookedSeats[i]) {
                if (sb.length() > 0) sb.append(",");
                sb.append(i);
            }
        }

        requireActivity()
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit()
                .putString("booked_seats_" + movieName, sb.toString())
                .apply();
    }
}