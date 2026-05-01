package com.example.cinefast;

public class Booking {
    private String bookingId;
    private String movieName;
    private String seats;
    private int totalPrice;
    private String dateTime;
    private int moviePoster;

    public Booking() {
    }

    public Booking(String bookingId, String movieName, String seats, int totalPrice, String dateTime, int moviePoster) {
        this.bookingId = bookingId;
        this.movieName = movieName;
        this.seats = seats;
        this.totalPrice = totalPrice;
        this.dateTime = dateTime;
        this.moviePoster = moviePoster;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getSeats() {
        return seats;
    }

    public int getTotalPrice() {
        return totalPrice;
    }

    public String getDateTime() {
        return dateTime;
    }

    public int getMoviePoster() {
        return moviePoster;
    }
}