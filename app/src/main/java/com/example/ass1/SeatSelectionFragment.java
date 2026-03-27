package com.example.ass1;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;

public class SeatSelectionFragment extends Fragment {

    private GridLayout grid;
    private int selectedCount = 0;
    private boolean[] seatStates  = new boolean[54];
    private boolean[] bookedSeats = new boolean[54];

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_seat_selection, container, false);

        Bundle args = getArguments();
        String movieName    = args != null ? args.getString("MOVIE_NAME", "")       : "";
        String trailerUrl   = args != null ? args.getString("TRAILER_URL", "")      : "";
        boolean isComingSoon = args != null && args.getBoolean("IS_COMING_SOON", false);

        ((TextView) view.findViewById(R.id.tv_movie_name)).setText(movieName);
        ((TextView) view.findViewById(R.id.tv_movie_info)).setText("Hall 3  •  7:30 PM  •  16 Feb");

        grid = view.findViewById(R.id.seat_grid);
        TextView tvSelected = view.findViewById(R.id.tv_selected_count);

        MaterialButton btnConfirm   = view.findViewById(R.id.btn_confirm_booking);
        MaterialButton btnSnacks    = view.findViewById(R.id.btn_proceed_snacks);
        MaterialButton btnComingSoon= view.findViewById(R.id.btn_coming_soon);
        MaterialButton btnTrailer   = view.findViewById(R.id.btn_watch_trailer);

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
            if (selectedCount == 0) { Toast.makeText(getContext(), "Select a seat first.", Toast.LENGTH_SHORT).show(); return; }
            if (getActivity() instanceof MainActivity)
                ((MainActivity) getActivity()).openSnacks(movieName, selectedCount, selectedCount * 10.0);
        });

        btnConfirm.setOnClickListener(v -> {
            if (selectedCount == 0) { Toast.makeText(getContext(), "Select a seat first.", Toast.LENGTH_SHORT).show(); return; }
            Toast.makeText(getContext(), "Booking Confirmed!", Toast.LENGTH_SHORT).show();
            if (getActivity() instanceof MainActivity)
                ((MainActivity) getActivity()).openTicketSummary(
                        movieName, selectedCount, selectedCount * 10.0, 0, 0, 0, 0, 0.0);
        });

        return view;
    }

    private void buildGrid(boolean disabled, TextView tvSelected) {
        grid.removeAllViews();
        for (int i = 0; i < 54; i++) {
            MaterialButton seat = new MaterialButton(requireContext());
            GridLayout.LayoutParams p = new GridLayout.LayoutParams();
            p.width = 80; p.height = 80; p.setMargins(10,10,10,10);
            seat.setLayoutParams(p);
            seat.setText(""); seat.setCornerRadius(12);
            if (disabled) { seat.setBackgroundColor(Color.DKGRAY); seat.setEnabled(false); }
            else {
                final int idx = i;
                seat.setBackgroundColor(Color.GREEN);
                seat.setOnClickListener(v -> {
                    if (seatStates[idx]) { seat.setBackgroundColor(Color.GREEN); seatStates[idx]=false; selectedCount--; }
                    else { seat.setBackgroundColor(Color.GRAY); seatStates[idx]=true; selectedCount++; }
                    tvSelected.setText("Seats Selected: " + selectedCount);
                });
            }
            grid.addView(seat);
        }
        tvSelected.setText("Seats Selected: 0");
    }
}