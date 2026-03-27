package com.example.ass1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class Screen6 extends AppCompatActivity {

    private TextView movieNameText, movieInfoText, totalAmountText;
    private LinearLayout ticketsContainer, snacksContainer;
    private MaterialButton sendTicketButton;
    private final String[] snackNames = {"Burger", "Pizza", "Pina Colada", "Nachos"};
    private final double[] snackPrices = {14.99, 9.99, 6.99, 15.00};

    // Ticket info
    private String movieName;
    private int selectedSeats;
    private double ticketPrice;
    private int qty1, qty2, qty3, qty4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_screen6);

        initViews();
        getIntentData();
        displayMovieInfo();
        displayTickets();
        displaySnacks();
        displayTotalAmount();
        setupSendTicketButton();
    }

    private void initViews() {
        movieNameText = findViewById(R.id.movie_name);
        movieInfoText = findViewById(R.id.movie_info);
        ticketsContainer = findViewById(R.id.tickets_container);
        snacksContainer = findViewById(R.id.snacks_container);
        totalAmountText = findViewById(R.id.total_amount);
        sendTicketButton = findViewById(R.id.send_ticket_button);
    }

    private void getIntentData() {
        Intent intent = getIntent();
        movieName = intent.getStringExtra("movie_name");
        selectedSeats = intent.getIntExtra("selected_seats", 0);
        ticketPrice = intent.getDoubleExtra("ticket_price", 0.0);

        qty1 = intent.getIntExtra("snack_qty1", 0);
        qty2 = intent.getIntExtra("snack_qty2", 0);
        qty3 = intent.getIntExtra("snack_qty3", 0);
        qty4 = intent.getIntExtra("snack_qty4", 0);
    }

    private void displayMovieInfo() {
        movieNameText.setText(movieName);
    }

    private void displayTickets() {
        ticketsContainer.removeAllViews();
        if (selectedSeats > 0) {
            TextView ticketDetail = new TextView(this);
            ticketDetail.setText(selectedSeats + " x Standard Tickets - $" + String.format("%.2f", ticketPrice));
            ticketDetail.setTextColor(getResources().getColor(android.R.color.white));
            ticketDetail.setTextSize(14);
            ticketsContainer.addView(ticketDetail);
        }
    }

    private void displaySnacks() {
        snacksContainer.removeAllViews();
        int[] quantities = {qty1, qty2, qty3, qty4};

        for (int i = 0; i < snackNames.length; i++) {
            if (quantities[i] > 0) {
                double total = quantities[i] * snackPrices[i];
                String line = snackNames[i] + " x" + quantities[i] + " - $" + String.format("%.2f", total);

                TextView snackDetail = new TextView(this);
                snackDetail.setText(line);
                snackDetail.setTextColor(getResources().getColor(android.R.color.white));
                snackDetail.setTextSize(14);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 0, 0, 8);
                snackDetail.setLayoutParams(params);

                snacksContainer.addView(snackDetail);
            }
        }
    }

    private void displayTotalAmount() {
        double snackTotal = qty1 * snackPrices[0] + qty2 * snackPrices[1] + qty3 * snackPrices[2] + qty4 * snackPrices[3];
        double grandTotal = ticketPrice + snackTotal;
        totalAmountText.setText("$" + String.format("%.2f", grandTotal));
    }

    private void setupSendTicketButton() {
        sendTicketButton.setOnClickListener(v -> {

            StringBuilder ticketInfo = new StringBuilder();
            ticketInfo.append("Movie: ").append(movieName).append("\n");
            ticketInfo.append("Hall 3  •  7:30 PM  •  16 Feb\n\n");

            ticketInfo.append("Tickets:\n")
                    .append(selectedSeats).append(" x Standard Tickets - $").append(String.format("%.2f", ticketPrice))
                    .append("\n\n");

            ticketInfo.append("Snacks:\n");
            int[] quantities = {qty1, qty2, qty3, qty4};
            for (int i = 0; i < snackNames.length; i++) {
                if (quantities[i] > 0) {
                    double total = quantities[i] * snackPrices[i];
                    ticketInfo.append(snackNames[i]).append(" x").append(quantities[i])
                            .append(" - $").append(String.format("%.2f", total)).append("\n");
                }
            }

            double snackTotal = qty1 * snackPrices[0] + qty2 * snackPrices[1] + qty3 * snackPrices[2] + qty4 * snackPrices[3];
            double grandTotal = ticketPrice + snackTotal;
            ticketInfo.append("\nTotal Amount: $").append(String.format("%.2f", grandTotal));

            Intent emailIntent = new Intent(Intent.ACTION_SEND);
            emailIntent.setType("text/plain");
            emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"l230976@lhr.nu.edu.pk"});
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Your Movie Ticket");
            emailIntent.putExtra(Intent.EXTRA_TEXT, ticketInfo.toString());
            startActivity(Intent.createChooser(emailIntent, "Send Email"));

            Intent smsIntent = new Intent(Intent.ACTION_VIEW);
            smsIntent.setData(android.net.Uri.parse("smsto:03090599995"));
            smsIntent.putExtra("sms_body", ticketInfo.toString());
            startActivity(smsIntent);
        });
    }

}
