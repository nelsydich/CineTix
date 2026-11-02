package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.List;

public class Banner {
    private int imageRes;

    public Banner(int imageRes) {
        this.imageRes = imageRes;
    }

    public int getImageRes() {
        return imageRes;
    }

}

class BannerData {

    public static List<Integer> getBanners() {
        List<Integer> banners = new ArrayList<>();

        banners.add(R.drawable.banner_1);
        banners.add(R.drawable.banner_2);
        banners.add(R.drawable.banner_3);
        banners.add(R.drawable.promo_1);
        banners.add(R.drawable.promo_2);
        banners.add(R.drawable.promo_3);
        banners.add(R.drawable.promo_4);

        return banners;
    }
}