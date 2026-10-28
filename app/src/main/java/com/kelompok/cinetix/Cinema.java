package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private final int id;
    private final String name;
    private final List<String> cinemaType;


    public Cinema(int id, String name, List<String> cinemaType) {
        this.id = id;
        this.name = name;
        this.cinemaType = cinemaType;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getCinemaType() {
        return cinemaType;
    }
}

class CinemaData {
    public static List<Cinema> getCinemas() {
        List<Cinema> cinemas = new ArrayList<>();

        cinemas.add(new Cinema(1, "AEON MALL TANJUNG BARAT XXI", List.of("cinema_xxi")));
        cinemas.add(new Cinema(2, "AGORA MALL XXI", List.of("cinema_xxi", "the_premiere", "imax")));
        cinemas.add(new Cinema(3, "ARTHA GADING XXI", List.of("cinema_xxi")));
        cinemas.add(new Cinema(4, "BASSURA XXI", List.of("cinema_xxi")));

        return cinemas;
    }
}
