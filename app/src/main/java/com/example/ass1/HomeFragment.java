package com.example.ass1;

import android.app.AlertDialog;
import android.content.*;
import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.*;

public class HomeFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TabLayout tabLayout = view.findViewById(R.id.tabLayout);
        ViewPager2 viewPager = view.findViewById(R.id.viewPager);
        viewPager.setAdapter(new HomeTabAdapter(requireActivity()));

        new TabLayoutMediator(tabLayout, viewPager, (tab, pos) ->
                tab.setText(pos == 0 ? "Now Showing" : "Coming Soon")).attach();

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Adds ⋮ menu to the toolbar — scoped to this fragment's lifecycle
        requireActivity().addMenuProvider(new MenuProvider() {
            @Override
            public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
                inflater.inflate(R.menu.menu_home, menu);
            }
            @Override
            public boolean onMenuItemSelected(@NonNull MenuItem item) {
                if (item.getItemId() == R.id.action_last_booking) {
                    showLastBookingDialog();
                    return true;
                }
                return false;
            }
        }, getViewLifecycleOwner(), Lifecycle.State.RESUMED);
    }

    private void showLastBookingDialog() {
        SharedPreferences prefs = requireActivity()
                .getSharedPreferences("CineFastPrefs", Context.MODE_PRIVATE);
        String movie = prefs.getString("last_movie", null);
        AlertDialog.Builder b = new AlertDialog.Builder(requireContext());
        b.setTitle("Last Booking");
        if (movie == null) {
            b.setMessage("No previous booking found.");
        } else {
            int seats = prefs.getInt("last_seats", 0);
            double price = Double.longBitsToDouble(prefs.getLong("last_price", 0));
            b.setMessage("Movie: " + movie + "\nSeats: " + seats
                    + "\nTotal Price: $" + String.format("%.2f", price));
        }
        b.setPositiveButton("OK", null).show();
    }
}