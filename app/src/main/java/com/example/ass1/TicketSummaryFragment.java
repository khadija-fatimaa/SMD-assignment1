package com.example.ass1;

import android.content.*;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;

public class TicketSummaryFragment extends Fragment {

    private static final String PREFS = "CineFastPrefs";

    private final String[] snackNames  = {"Burger","Pizza","Pina Colada","Nachos"};
    private final double[] snackPrices = {14.99, 9.99, 6.99, 15.00};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_ticket_summary, container, false);

        Bundle args = getArguments();

        String movieName   = args != null ? args.getString("MOVIE_NAME","") : "";
        int seats          = args != null ? args.getInt("SELECTED_SEATS",0) : 0;
        double ticketPrice = args != null ? args.getDouble("TICKET_PRICE",0) : 0;

        int q0 = args != null ? args.getInt("QTY0",0) : 0;
        int q1 = args != null ? args.getInt("QTY1",0) : 0;
        int q2 = args != null ? args.getInt("QTY2",0) : 0;
        int q3 = args != null ? args.getInt("QTY3",0) : 0;

        double snackTotal  = args != null ? args.getDouble("SNACK_TOTAL",0) : 0;
        double grandTotal  = ticketPrice + snackTotal;

        SharedPreferences.Editor ed = requireActivity()
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit();

        ed.putString("last_movie", movieName);
        ed.putInt("last_seats", seats);
        ed.putLong("last_price", Double.doubleToRawLongBits(grandTotal));
        ed.apply();

        ((TextView) view.findViewById(R.id.tv_summary_movie)).setText(movieName);
        ((TextView) view.findViewById(R.id.tv_summary_info))
                .setText("Hall 3  •  7:30 PM  •  16 Feb");

        ((TextView) view.findViewById(R.id.tv_total_amount))
                .setText("$" + String.format("%.2f", grandTotal));

        LinearLayout ticketsCont = view.findViewById(R.id.tickets_container);
        LinearLayout snacksCont  = view.findViewById(R.id.snacks_container);

        if (seats > 0) {
            ticketsCont.addView(
                    row(seats + " x Standard Tickets - $" + String.format("%.2f", ticketPrice))
            );
        }

        int[] qtys = {q0, q1, q2, q3};

        for (int i = 0; i < snackNames.length; i++) {
            if (qtys[i] > 0) {
                snacksCont.addView(
                        row(snackNames[i] + " x" + qtys[i] +
                                " - $" + String.format("%.2f", qtys[i] * snackPrices[i]))
                );
            }
        }

        if (snackTotal > 0) {
            snacksCont.addView(
                    row("Snacks Total - $" + String.format("%.2f", snackTotal))
            );
        }

        ((MaterialButton) view.findViewById(R.id.btn_send_ticket))
                .setOnClickListener(v -> {

                    StringBuilder snackDetails = new StringBuilder();
                    for (int i = 0; i < snackNames.length; i++) {
                        if (qtys[i] > 0) {
                            snackDetails.append(snackNames[i])
                                    .append(" x")
                                    .append(qtys[i])
                                    .append("\n");
                        }
                    }

                    String message =
                            "🎬 CineFAST Ticket\n\n" +
                                    "Movie: " + movieName +
                                    "\nSeats: " + seats +
                                    "\n\nSnacks:\n" + snackDetails.toString() +
                                    "\nSnacks Total: $" + String.format("%.2f", snackTotal) +
                                    "\n----------------------" +
                                    "\nGrand Total: $" + String.format("%.2f", grandTotal);

                    Intent email = new Intent(Intent.ACTION_SEND);
                    email.setType("text/plain");
                    email.putExtra(Intent.EXTRA_SUBJECT, "Your CineFAST Ticket");
                    email.putExtra(Intent.EXTRA_TEXT, message);

                    startActivity(Intent.createChooser(email, "Send Ticket"));
                });

        return view;
    }

    private TextView row(String text) {
        TextView tv = new TextView(getContext());
        tv.setText(text);
        tv.setTextSize(16);
        tv.setPadding(0, 8, 0, 8);
        return tv;
    }
}