package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.List;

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

class PromoData {
    public static List<Promo> getPromos() {
        List<Promo> promos = new ArrayList<>();

        promos.add(new Promo("Cinema Collectible Card", R.drawable.promo_1));
        promos.add(new Promo("Weekend Hemat di XXI", R.drawable.promo_2));
        promos.add(new Promo("Diskon 25 Ribu", R.drawable.promo_3));
        promos.add(new Promo("Tambah 50k, dapat popcord + soft drink", R.drawable.promo_4));
        promos.add(new Promo("Exclusive Merchandise", R.drawable.banner_1));

        return promos;
    }


}