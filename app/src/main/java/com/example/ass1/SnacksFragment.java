package com.example.ass1;

import android.os.Bundle;
import android.view.*;
import android.widget.ListView;
import java.util.ArrayList;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class SnacksFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_snacks, container, false);

        Bundle args = getArguments();
        String movieName   = args != null ? args.getString("MOVIE_NAME","")    : "";
        int seats          = args != null ? args.getInt("SELECTED_SEATS",0)    : 0;
        double ticketPrice = args != null ? args.getDouble("TICKET_PRICE",0.0) : 0;

        // Load snacks from SQLite database (NOT hardcoded)
        SnackDatabaseHelper dbHelper = new SnackDatabaseHelper(requireContext());
        ArrayList<Snack> snacks = new ArrayList<>(dbHelper.getAllSnacks(requireContext()));
        SnackAdapter adapter = new SnackAdapter(requireContext(), snacks);
        ((ListView) view.findViewById(R.id.snacksListView)).setAdapter(adapter);

        ((MaterialButton) view.findViewById(R.id.btn_confirm_snacks)).setOnClickListener(v -> {
            // Calculate snack totals dynamically from DB data
            double snackTotal = 0;
            int[] qtys = new int[snacks.size()];
            for (int i = 0; i < snacks.size(); i++) {
                qtys[i] = adapter.getQuantity(i);
                snackTotal += qtys[i] * snacks.get(i).getPrice();
            }

            // Support up to 4 snack quantities (same as before for backward compat)
            int q0 = qtys.length > 0 ? qtys[0] : 0;
            int q1 = qtys.length > 1 ? qtys[1] : 0;
            int q2 = qtys.length > 2 ? qtys[2] : 0;
            int q3 = qtys.length > 3 ? qtys[3] : 0;

            if (getActivity() instanceof MainActivity)
                ((MainActivity) getActivity()).openTicketSummary(
                        movieName, seats, ticketPrice, q0, q1, q2, q3, snackTotal);
        });

        return view;
    }
}