package com.example.ass1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class Screen5 extends AppCompatActivity {
    private int qty1 = 0, qty2 = 0, qty3 = 0, qty4 = 0;
    private final double price1 = 14.99;
    private final double price2 = 9.99;
    private final double price3 = 6.99;
    private final double price4 = 15.00;
    private TextView snackCount1, snackCount2, snackCount3, snackCount4;
    private MaterialButton plus1, minus1, plus2, minus2, plus3, minus3, plus4, minus4;
    private MaterialButton confirmButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        androidx.activity.EdgeToEdge.enable(this);
        setContentView(R.layout.activity_screen5);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_scroll), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
    }

    private void init() {

        snackCount1 = findViewById(R.id.snack_count);
        snackCount2 = findViewById(R.id.snack_count2);
        snackCount3 = findViewById(R.id.snack_count3);
        snackCount4 = findViewById(R.id.snack_count4);

        plus1 = findViewById(R.id.plus_button);
        minus1 = findViewById(R.id.minus_button);
        plus2 = findViewById(R.id.plus_button2);
        minus2 = findViewById(R.id.minus_button2);
        plus3 = findViewById(R.id.plus_button3);
        minus3 = findViewById(R.id.minus_button3);
        plus4 = findViewById(R.id.plus_button4);
        minus4 = findViewById(R.id.minus_button4);

        confirmButton = findViewById(R.id.confirm_booking_button);

        setupButtonListeners();
    }

    private void setupButtonListeners() {
        // Food 1
        plus1.setOnClickListener(v -> {
            qty1++;
            snackCount1.setText(String.valueOf(qty1));
        });
        minus1.setOnClickListener(v -> {
            if (qty1 > 0) {
                qty1--;
                snackCount1.setText(String.valueOf(qty1));
            }
        });

        // Food 2
        plus2.setOnClickListener(v -> {
            qty2++;
            snackCount2.setText(String.valueOf(qty2));
        });
        minus2.setOnClickListener(v -> {
            if (qty2 > 0) {
                qty2--;
                snackCount2.setText(String.valueOf(qty2));
            }
        });

        // Food 3
        plus3.setOnClickListener(v -> {
            qty3++;
            snackCount3.setText(String.valueOf(qty3));
        });
        minus3.setOnClickListener(v -> {
            if (qty3 > 0) {
                qty3--;
                snackCount3.setText(String.valueOf(qty3));
            }
        });

        // Food 4
        plus4.setOnClickListener(v -> {
            qty4++;
            snackCount4.setText(String.valueOf(qty4));
        });
        minus4.setOnClickListener(v -> {
            if (qty4 > 0) {
                qty4--;
                snackCount4.setText(String.valueOf(qty4));
            }
        });

        // Confirm Booking
        confirmButton.setOnClickListener(v -> {
            double totalSnackPrice = calculateTotalSnackPrice();
            Intent intent = getIntent();
            String movieName = intent.getStringExtra("movie_name");
            int selectedSeats = intent.getIntExtra("selected_seats", 0);
            double totalTicketPrice = intent.getDoubleExtra("ticket_price", 0);

            Intent summaryIntent = new Intent(Screen5.this, Screen6.class);
            summaryIntent.putExtra("movie_name", movieName);
            summaryIntent.putExtra("selected_seats", selectedSeats);
            summaryIntent.putExtra("ticket_price", totalTicketPrice);
            summaryIntent.putExtra("snack_total", totalSnackPrice);
            summaryIntent.putExtra("snack_qty1", qty1);
            summaryIntent.putExtra("snack_qty2", qty2);
            summaryIntent.putExtra("snack_qty3", qty3);
            summaryIntent.putExtra("snack_qty4", qty4);
            startActivity(summaryIntent);
        });
    }

    private double calculateTotalSnackPrice() {
        return qty1 * price1 + qty2 * price2 + qty3 * price3 + qty4 * price4;
    }
}
