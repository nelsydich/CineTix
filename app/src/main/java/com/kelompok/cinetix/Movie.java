package com.kelompok.cinetix;

public class Movie {
    private final int id;
    private final String title;
    private final int poster;
    private final String format;
    private final String category;
    private final String genre;
    private final int duration;
    private final String ageRating;
    private final String synopsis;
    private final int posterRes;
    private final String releaseDate;
    private final boolean isComingSoon;

    public Movie(int id, String title, int poster, String format, String category, String genre, int duration, String ageRating, String synopsis, int posterRes, String releaseDate, boolean isComingSoon) {
        this.id = id;
        this.title = title;
        this.poster = poster;
        this.format = format;
        this.category = category;
        this.genre = genre;
        this.duration = duration;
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

    public int getPoster() {return poster;}

    public String getFormat() {return format;}

    public String getCategory() {return category;}

    public String getGenre() {
        return genre;
    }

    public int getDuration() {
        return duration;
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
