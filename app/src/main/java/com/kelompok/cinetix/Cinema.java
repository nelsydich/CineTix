package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private final int id;
    private final String name;
    private final List<String> cinemaType;

    private final List<CinemaMovieSchedule> movieSchedules;


    public Cinema(int id, String name, List<String> cinemaType, List<CinemaMovieSchedule> movieSchedules) {
        this.id = id;
        this.name = name;
        this.cinemaType = cinemaType;
        this.movieSchedules = movieSchedules;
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

    public List<CinemaMovieSchedule> getMovieSchedules() {
        return movieSchedules;
    }
}

class CinemaData {
    public static List<Cinema> getCinemas() {
        List<Cinema> cinemas = new ArrayList<>();

        List<CinemaMovieSchedule> aeonSchedules = List.of(
                new CinemaMovieSchedule(
                        1,
                        "Regular 2D",
                        55000,
                        List.of("13:15", "15:10", "17:05", "19:00", "20:55")
                ),

                new CinemaMovieSchedule(
                        2,
                        "Regular 2D",
                        55000,
                        List.of("14:00", "16:30", "19:00")
                )
        );
        List<CinemaMovieSchedule> agoraSchedules = List.of(

                new CinemaMovieSchedule(
                        1,
                        "Regular 2D",
                        55000,
                        List.of("12:30", "15:30", "18:30")
                ),

                new CinemaMovieSchedule(
                        3,
                        "Regular 2D",
                        50000,
                        List.of("15:00", "17:30", "20:00")
                )
        );

        cinemas.add(new Cinema(1, "AEON MALL TANJUNG BARAT XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(2, "AGORA MALL XXI", List.of("cinema_xxi_logo", "the_premiere_logo", "imax_logo"), agoraSchedules));
        cinemas.add(new Cinema(3, "Arion XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(4, "ARTHA GADING XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(5, "BASSURA XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(6, "BAYWALK PLUIT XXI", List.of("cinema_xxi_logo", "the_premiere_logo"), aeonSchedules));
        cinemas.add(new Cinema(7, "BLOK M SQUARE", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(8, "BLOK M XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(9, "CIJANTUNG XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(10, "CIPINANG XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(11, "CIPLAZ CENGKARENG XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(12, "CIPLAZ KLENDER XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(13, "CITRA XPERIENCE XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(14, "CITRA XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(15, "CITY PLAZA JATINEGARA XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(16, "DAAN MOGOT XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(17, "DJAKARTA XXI", List.of("cinema_xxi_logo"), aeonSchedules));
        cinemas.add(new Cinema(18, "EMPORIUM PLUIT XXI", List.of("cinema_xxi_logo", "the_premiere_logo"), aeonSchedules));

        return cinemas;
    }
}

class CinemaMovieSchedule {
    private final int movieId;
    private final String format;
    private final int price;
    private final List<String> showtimes;

    public CinemaMovieSchedule(
            int movieId,
            String format,
            int price,
            List<String> showtimes
    ) {
        this.movieId = movieId;
        this.format = format;
        this.price = price;
        this.showtimes = showtimes;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getFormat() {
        return format;
    }

    public int getPrice() {
        return price;
    }

    public List<String> getShowtimes() {
        return showtimes;
    }
}
