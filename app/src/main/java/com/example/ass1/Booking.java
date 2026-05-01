package com.example.ass1;

public class Booking {
    private String bookingId;
    private String userId;
    private String movieName;
    private String seats;
    private double totalPrice;
    private String dateTime;      // stored as "yyyy-MM-dd HH:mm" string
    private String moviePoster;   // poster URL or resource name

    // Required empty constructor for Firebase
    public Booking() {}

    public Booking(String bookingId, String userId, String movieName,
                   String seats, double totalPrice, String dateTime, String moviePoster) {
        this.bookingId   = bookingId;
        this.userId      = userId;
        this.movieName   = movieName;
        this.seats       = seats;
        this.totalPrice  = totalPrice;
        this.dateTime    = dateTime;
        this.moviePoster = moviePoster;
    }

    public String getBookingId()  { return bookingId; }
    public String getUserId()     { return userId; }
    public String getMovieName()  { return movieName; }
    public String getSeats()      { return seats; }
    public double getTotalPrice() { return totalPrice; }
    public String getDateTime()   { return dateTime; }
    public String getMoviePoster(){ return moviePoster; }

    public void setBookingId(String bookingId)   { this.bookingId = bookingId; }
    public void setUserId(String userId)         { this.userId = userId; }
    public void setMovieName(String movieName)   { this.movieName = movieName; }
    public void setSeats(String seats)           { this.seats = seats; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public void setDateTime(String dateTime)     { this.dateTime = dateTime; }
    public void setMoviePoster(String moviePoster){ this.moviePoster = moviePoster; }
}
