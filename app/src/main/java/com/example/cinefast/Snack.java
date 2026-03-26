package com.example.cinefast;

public class Snack {
    private String name;
    private double price;
    private String detail;
    private int imageResId;
    private int quantity;

    public Snack(String name, double price,String detail, int imageResId) {
        this.name = name;
        this.price = price;
        this.detail = detail;
        this.imageResId = imageResId;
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

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
