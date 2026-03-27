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

public class HomeFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Tab + ViewPager setup
        TabLayout tabLayout = view.findViewById(R.id.tabLayout);
        ViewPager2 viewPager = view.findViewById(R.id.viewPager);
        viewPager.setAdapter(new HomeTabAdapter(requireActivity()));

        new TabLayoutMediator(tabLayout, viewPager, (tab, pos) ->
                tab.setText(pos == 0 ? "Now Showing" : "Coming Soon")).attach();

        // Last Booking image button
        ImageButton btnLastBooking = view.findViewById(R.id.btn_last_booking);
        btnLastBooking.setOnClickListener(v -> showLastBookingDialog());

        return view;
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