package com.example.cinefast;

public class Movie {
    private String name;
    private String genre;
    private String duration;
    private String url;
    private int posterResId;
    private String posterName;

    public Movie(String name, String genre, String duration, String url, int posterResId) {
        this.name = name;
        this.genre = genre;
        this.duration = duration;
        this.url = url;
        this.posterResId = posterResId;
    }

    public Movie() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getPosterResId() {
        return posterResId;
    }

    public void setPosterResId(int posterResId) {
        this.posterResId = posterResId;
    }

    public String getPosterName() {
        return posterName;
    }

    public void setPosterName(String posterName) {
        this.posterName = posterName;
    }
}