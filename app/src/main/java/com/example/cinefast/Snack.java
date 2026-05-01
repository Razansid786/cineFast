package com.example.cinefast;

public class Snack {
    private String name;
    private double price;
    private String detail;
    private int imageResId;
    private String imageName; // For SQLite image storage as string
    private int quantity;

    public Snack(String name, String detail, double price, String imageName) {
        this.name = name;
        this.detail = detail;
        this.price = price;
        this.imageName = imageName;
        this.quantity = 0;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDetail() {
        return detail;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public String getImageName() {
        return imageName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}