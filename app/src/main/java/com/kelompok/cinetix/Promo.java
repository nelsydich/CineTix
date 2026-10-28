package com.kelompok.cinetix;

public class Promo {
    private final String title;
    private final int imageRes;

    public Promo(String title, int imageRes) {
        this.title = title;
        this.imageRes = imageRes;
    }

    public String getTitle() {
        return title;
    }

    public int getImageRes() {
        return imageRes;
    }
}
