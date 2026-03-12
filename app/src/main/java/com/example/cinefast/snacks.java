package com.example.cinefast;

public class snacks {
    int Image;
    String Name;
    int Price;
    String Detail;

    public snacks(int image, String name, int price,String detail) {
        Image = image;
        Name = name;
        Detail =detail;
        Price = price;
    }
    public String getDetail() {
        return Detail;
    }

    public void setDetail(String detail) {
        this.Detail = detail;
    }


    public String getName() {
        return Name;
    }

    public int getImage() {
        return Image;
    }

    public int getPrice() {
        return Price;
    }

    public void setImage(int image) {
        Image = image;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setPrice(int price) {
        Price = price;
    }
}
