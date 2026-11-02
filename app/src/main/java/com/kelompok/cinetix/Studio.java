package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.List;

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

class StudioData {
    public static List<Studio> getStudios() {
        List<Studio> studios = new ArrayList<>();

        studios.add(new Studio("Deluxe Studio", "Enjoy the movie experience with comfortable chairs at affordable prices.", R.drawable.deluxe_studio_banner));
        studios.add(new Studio("The Premiere Studio", "Enjoy premium facilities and services from reclining seats to exceptional dine-in menus.", R.drawable.the_premiere_studio_banner));
        studios.add(new Studio("IMAX Studio", "Enjoy feasting your eyes on a high-definition movie with a 4K laser projection system", R.drawable.imax_studio_banner));

        return studios;
    }

}