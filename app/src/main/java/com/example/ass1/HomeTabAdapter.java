package com.example.ass1;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class HomeTabAdapter extends FragmentStateAdapter {

    public HomeTabAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        // Position 0 = Now Showing, Position 1 = Coming Soon
        if (position == 0) return new NowShowingFragment();
        else return new ComingSoonFragment();
    }

    @Override
    public int getItemCount() {
        return 2; // Two tabs
    }
}