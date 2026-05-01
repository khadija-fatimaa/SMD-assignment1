package com.example.ass1;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private final Context context;
    private final List<Booking> bookingList;

    public BookingAdapter(Context context, List<Booking> bookingList) {
        this.context     = context;
        this.bookingList = bookingList;
    }

    @NonNull @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = bookingList.get(position);

        holder.tvMovieName.setText(booking.getMovieName());
        holder.tvDateTime.setText("Date: " + booking.getDateTime());
        holder.tvSeats.setText("Tickets: " + booking.getSeats());
        holder.tvPrice.setText("Total: $" + String.format("%.2f", booking.getTotalPrice()));

        // Set poster image
        int posterId = context.getResources().getIdentifier(
                booking.getMoviePoster(), "drawable", context.getPackageName());
        if (posterId != 0) {
            holder.ivPoster.setImageResource(posterId);
        } else {
            holder.ivPoster.setImageResource(R.drawable.movie1);
        }

        // Cancel button
        holder.btnCancel.setOnClickListener(v -> {
            showCancelDialog(booking, position);
        });
    }

    private void showCancelDialog(Booking booking, int position) {
        new AlertDialog.Builder(context)
                .setTitle("Cancel Booking")
                .setMessage("Are you sure you want to cancel this booking?")
                .setPositiveButton("Yes, Cancel", (dialog, which) -> {
                    // Check if booking is in the future
                    if (isBookingInFuture(booking.getDateTime())) {
                        cancelBooking(booking, position);
                    } else {
                        Toast.makeText(context,
                                "Cannot cancel past bookings", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

    /**
     * Cancellation Rule: booking can ONLY be cancelled if date/time is in the future
     */
    private boolean isBookingInFuture(String dateTimeStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
            Date bookingDate = sdf.parse(dateTimeStr);
            return bookingDate != null && bookingDate.after(new Date());
        } catch (ParseException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void cancelBooking(Booking booking, int position) {
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        // Remove from Firebase
        FirebaseDatabase.getInstance().getReference("bookings")
                .child(userId)
                .child(booking.getBookingId())
                .removeValue()
                .addOnSuccessListener(unused -> {
                    // Remove from list and update RecyclerView
                    bookingList.remove(position);
                    notifyItemRemoved(position);
                    notifyItemRangeChanged(position, bookingList.size());
                    Toast.makeText(context, "Booking Cancelled Successfully", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(context, "Cancellation failed: " + e.getMessage(),
                                Toast.LENGTH_SHORT).show());
    }

    @Override
    public int getItemCount() { return bookingList.size(); }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPoster;
        TextView tvMovieName, tvDateTime, tvSeats, tvPrice;
        Button btnCancel;

        BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPoster    = itemView.findViewById(R.id.iv_booking_poster);
            tvMovieName = itemView.findViewById(R.id.tv_booking_movie);
            tvDateTime  = itemView.findViewById(R.id.tv_booking_datetime);
            tvSeats     = itemView.findViewById(R.id.tv_booking_seats);
            tvPrice     = itemView.findViewById(R.id.tv_booking_price);
            btnCancel   = itemView.findViewById(R.id.btn_cancel_booking);
        }
    }
}