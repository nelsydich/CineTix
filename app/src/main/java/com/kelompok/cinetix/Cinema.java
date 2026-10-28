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

        cinemas.add(new Cinema(1, "AEON MALL TANJUNG BARAT XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(2, "AGORA MALL XXI", List.of("cinema_xxi_logo", "the_premiere_logo", "imax_logo")));
        cinemas.add(new Cinema(3, "Arion XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(4, "ARTHA GADING XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(5, "BASSURA XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(6, "BAYWALK PLUIT XXI", List.of("cinema_xxi_logo", "the_premiere_logo")));
        cinemas.add(new Cinema(7, "BLOK M SQUARE", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(8, "BLOK M XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(9, "CIJANTUNG XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(10, "CIPINANG XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(11, "CIPLAZ CENGKARENG XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(12, "CIPLAZ KLENDER XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(13, "CITRA XPERIENCE XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(14, "CITRA XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(15, "CITY PLAZA JATINEGARA XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(16, "DAAN MOGOT XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(17, "DJAKARTA XXI", List.of("cinema_xxi_logo")));
        cinemas.add(new Cinema(18, "EMPORIUM PLUIT XXI", List.of("cinema_xxi_logo", "the_premiere_logo")));

        return cinemas;
    }
}
