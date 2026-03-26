package com.example.cinefast;

import javax.xml.namespace.QName;

public class Movie {
    private String name;
    private String genre;
    private String duration;
    private String url;
    private int posterResId;

    public Movie(String name, String genre, String duration, String url, int posterResId) {
        this.name = name;
        this.genre = genre;
        this.duration = duration;
        this.url = url;
        this.posterResId = posterResId;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public String getDuration() {
        return duration;
    }

    public String getUrl() {
        return url;
    }

    public int getPosterResId() {
        return posterResId;
    }
}
