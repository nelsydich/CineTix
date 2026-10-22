package com.kelompok.cinetix;

public class Studio {
    private final String name;
    private final String description;
    private final int imageRes;

    public Studio(String name, String description, int imageRes) {
        this.name = name;
        this.description = description;
        this.imageRes = imageRes;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getImageRes() {
        return imageRes;
    }
}
