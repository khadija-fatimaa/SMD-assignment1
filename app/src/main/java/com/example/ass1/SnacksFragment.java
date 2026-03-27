package com.example.ass1;

import android.os.Bundle;
import android.view.*;
import android.widget.ListView;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

public class SnacksFragment extends Fragment {

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_snacks, container, false);

        Bundle args = getArguments();
        String movieName   = args != null ? args.getString("MOVIE_NAME","")    : "";
        int seats          = args != null ? args.getInt("SELECTED_SEATS",0)    : 0;
        double ticketPrice = args != null ? args.getDouble("TICKET_PRICE",0.0) : 0;

        ArrayList<Snack> snacks = new ArrayList<>();
        snacks.add(new Snack("Burger",      14.99, R.drawable.food1));
        snacks.add(new Snack("Pizza",        9.99, R.drawable.food2));
        snacks.add(new Snack("Pina Colada",  6.99, R.drawable.food3));
        snacks.add(new Snack("Nachos",      15.00, R.drawable.food4));
        snacks.add(new Snack("Popcorn",      5.99, R.drawable.food5));

        SnackAdapter adapter = new SnackAdapter(requireContext(), snacks);
        ((ListView) view.findViewById(R.id.snacksListView)).setAdapter(adapter);

        ((MaterialButton) view.findViewById(R.id.btn_confirm_snacks)).setOnClickListener(v -> {
            int q0=adapter.getQuantity(0), q1=adapter.getQuantity(1),
                    q2=adapter.getQuantity(2), q3=adapter.getQuantity(3);
            double snackTotal = q0*14.99 + q1*9.99 + q2*6.99 + q3*15.00;
            if (getActivity() instanceof MainActivity)
                ((MainActivity)getActivity()).openTicketSummary(
                        movieName, seats, ticketPrice, q0, q1, q2, q3, snackTotal);
        });
        return view;
    }
}