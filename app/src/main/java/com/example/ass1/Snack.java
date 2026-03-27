package com.example.ass1;

public class Snack {
    private String name;
    private double price;
    private int imageResId;

    public Snack(String name, double price, int imageResId) {
        this.name = name;
        this.price = price;
        this.imageResId = imageResId;
    }

    public String getName()    { return name; }
    public double getPrice()   { return price; }
    public int getImageResId() { return imageResId; }
}