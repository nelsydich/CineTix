package com.kelompok.cinetix;

public class Movie {
    private final int id;
    private final String title;
    private final String genre;
    private final int durationMinutes;
    private final String ageRating;
    private final String synopsis;
    private final int posterRes;
    private final String releaseDate;
    private final boolean isComingSoon;

    public Movie(int id, String title, String genre, int durationMinutes, String ageRating, String synopsis, int posterRes, String releaseDate, boolean isComingSoon) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
        this.ageRating = ageRating;
        this.synopsis = synopsis;
        this.posterRes = posterRes;
        this.releaseDate = releaseDate;
        this.isComingSoon = isComingSoon;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getAgeRating() {
        return ageRating;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public int getPosterRes() {
        return posterRes;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public boolean isComingSoon() {
        return isComingSoon;
    }
}
