package com.example.ass1;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class Screen4 extends AppCompatActivity {

    private GridLayout grid;
    private int selectedCount = 0;
    private MaterialButton snacks;
    private MaterialButton booking;
    private TextView selectedText;

    //Arrays for seat handling
    private boolean[] seatStates = new boolean[54];   // temporary selection
    private boolean[] bookedSeats = new boolean[54];  // permanent booking

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_screen4);

        init();

        //Restore state
        if (savedInstanceState != null) {
            seatStates = savedInstanceState.getBooleanArray("seat_states");
            bookedSeats = savedInstanceState.getBooleanArray("booked_seats");
            selectedCount = savedInstanceState.getInt("selected_count", 0);

            if (seatStates == null) seatStates = new boolean[54];
            if (bookedSeats == null) bookedSeats = new boolean[54];
        }

        get_movie_intent();
        assign_seats();
        snacks_button_click();
        confirm_booking_button();

        selectedText.setText("Seats Selected: " + selectedCount);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void init() {
        grid = findViewById(R.id.seat_grid);
        selectedText = findViewById(R.id.selected_count);
        snacks = findViewById(R.id.get_snack_button);
        booking = findViewById(R.id.confirm_booking_button);
    }

    private void get_movie_intent() {
        Intent intent = getIntent();
        String movieName = intent.getStringExtra("MOVIE_NAME");
        TextView movieNameText = findViewById(R.id.movie_name);
        movieNameText.setText(movieName);
    }

    private void assign_seats() {
        grid.removeAllViews();

        int rows = 6;
        int cols = 9;
        int index = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                MaterialButton seat = new MaterialButton(this);

                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = 80;
                params.height = 80;
                params.setMargins(12, 12, 12, 12);
                seat.setLayoutParams(params);

                seat.setText("");
                seat.setCornerRadius(12);

                final int currentIndex = index;

                //SET COLOR BASED ON STATE
                if (bookedSeats[currentIndex]) {
                    seat.setBackgroundColor(Color.DKGRAY); // booked
                    seat.setEnabled(false); // cannot click
                } else if (seatStates[currentIndex]) {
                    seat.setBackgroundColor(Color.GRAY); // selected
                } else {
                    seat.setBackgroundColor(Color.GREEN); // available
                }

                seat.setOnClickListener(v -> {

                    // ignore if already booked
                    if (bookedSeats[currentIndex]) return;

                    if (!seatStates[currentIndex]) {
                        seat.setBackgroundColor(Color.GRAY);
                        seatStates[currentIndex] = true;
                        selectedCount++;
                    } else {
                        seat.setBackgroundColor(Color.GREEN);
                        seatStates[currentIndex] = false;
                        selectedCount--;
                    }

                    selectedText.setText("Seats Selected: " + selectedCount);
                });

                grid.addView(seat);
                index++;
            }
        }
    }

    private void snacks_button_click() {
        snacks.setOnClickListener(v -> {
            Intent intent = new Intent(Screen4.this, Screen5.class);

            String movieName = ((TextView) findViewById(R.id.movie_name)).getText().toString();

            intent.putExtra("movie_name", movieName);
            intent.putExtra("selected_seats", selectedCount);
            intent.putExtra("ticket_price", selectedCount * 10.0);

            startActivity(intent);
        });
    }

    private void confirm_booking_button() {
        booking.setOnClickListener(v -> {

            // LOCK SELECTED SEATS
            for (int i = 0; i < seatStates.length; i++) {
                if (seatStates[i]) {
                    bookedSeats[i] = true;   // permanent booking
                    seatStates[i] = false;  // clear selection
                }
            }

            selectedCount = 0;

            Intent intent = new Intent(Screen4.this, Screen6.class);

            String movieName = ((TextView) findViewById(R.id.movie_name)).getText().toString();
            int ticketQty = 0;

            // count booked seats
            for (boolean b : bookedSeats) {
                if (b) ticketQty++;
            }

            double ticketPrice = ticketQty * 10.0;

            int qty1 = 0, qty2 = 0, qty3 = 0, qty4 = 0;

            intent.putExtra("movie_name", movieName);
            intent.putExtra("selected_seats", ticketQty);
            intent.putExtra("ticket_price", ticketPrice);

            intent.putExtra("snack_qty1", qty1);
            intent.putExtra("snack_qty2", qty2);
            intent.putExtra("snack_qty3", qty3);
            intent.putExtra("snack_qty4", qty4);

            startActivity(intent);
        });
    }

    // SAVE STATE
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBooleanArray("seat_states", seatStates);
        outState.putBooleanArray("booked_seats", bookedSeats);
        outState.putInt("selected_count", selectedCount);
    }
}