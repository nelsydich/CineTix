
package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.List;

public class Cinema {

    private final int id;
    private final String name;
    private final List<String> cinemaType;
    private final List<CinemaMovieSchedule> movieSchedules;

    public Cinema(
            int id,
            String name,
            List<String> cinemaType,
            List<CinemaMovieSchedule> movieSchedules
    ) {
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

class CinemaData {

    // Helper untuk membuat jadwal film
    private static CinemaMovieSchedule schedule(
            int movieId,
            String format,
            int price,
            String... showtimes
    ) {
        return new CinemaMovieSchedule(
                movieId,
                format,
                price,
                List.of(showtimes)
        );
    }

    // Helper untuk membuat data bioskop
    private static Cinema createCinema(
            int id,
            String name,
            List<String> cinemaType,
            CinemaMovieSchedule... schedules
    ) {
        return new Cinema(
                id,
                name,
                cinemaType,
                List.of(schedules)
        );
    }

    public static List<Cinema> getCinemas() {

        List<Cinema> cinemas = new ArrayList<>();

        // 1. AEON MALL TANJUNG BARAT XXI
        cinemas.add(createCinema(
                1, "AEON MALL TANJUNG BARAT XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(1, "Regular 2D", 55000, "13:15", "15:10", "17:05", "19:00", "20:55"),
                schedule(2, "Regular 2D", 55000, "12:30", "15:15", "18:00", "20:45"),
                schedule(3, "Regular 2D", 50000, "13:00", "15:00", "17:00"),
                schedule(4, "The Premiere", 100000, "14:00", "17:00", "20:00"),
                schedule(16, "IMAX", 75000, "12:00", "15:30", "19:00")
        ));

        // 2. AGORA MALL XXI
        cinemas.add(createCinema(
                2, "AGORA MALL XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo", "imax_logo"),
                schedule(1, "Regular 2D", 55000, "12:30", "15:30", "18:30"),
                schedule(2, "IMAX", 85000, "13:00", "16:30", "20:00"),
                schedule(5, "The Premiere", 120000, "14:00", "17:00", "20:00"),
                schedule(6, "Regular 2D", 60000, "12:00", "15:00", "18:00"),
                schedule(17, "IMAX", 85000, "13:30", "17:00", "20:30")
        ));

        // 3. ARION XXI
        cinemas.add(createCinema(
                3, "ARION XXI",
                List.of("cinema_xxi_logo"),
                schedule(1, "Regular 2D", 45000, "12:15", "14:30", "16:45", "19:00"),
                schedule(3, "Regular 2D", 45000, "13:00", "15:00", "17:00"),
                schedule(7, "Regular 2D", 45000, "12:30", "15:00", "17:30"),
                schedule(8, "Regular 2D", 50000, "14:00", "17:00", "20:00")
        ));

        // 4. ARTHA GADING XXI
        cinemas.add(createCinema(
                4, "ARTHA GADING XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(2, "Regular 2D", 50000, "12:00", "15:00", "18:00"),
                schedule(4, "Regular 2D", 50000, "13:00", "15:30", "18:00"),
                schedule(5, "The Premiere", 110000, "14:00", "17:00", "20:00"),
                schedule(9, "Regular 2D", 45000, "12:30", "15:00", "17:30"),
                schedule(18, "Regular 2D", 50000, "13:30", "16:30", "19:30"),
                schedule(19, "Regular 2D", 45000, "14:00", "16:00", "18:00")
        ));

        // 5. BASSURA XXI
        cinemas.add(createCinema(
                5, "BASSURA XXI",
                List.of("cinema_xxi_logo"),
                schedule(1, "Regular 2D", 45000, "12:00", "14:15", "16:30", "18:45"),
                schedule(3, "Regular 2D", 45000, "13:00", "15:00", "17:00"),
                schedule(6, "Regular 2D", 50000, "12:30", "15:30", "18:30"),
                schedule(10, "Regular 2D", 50000, "14:00", "17:00", "20:00")
        ));

        // 6. BAYWALK PLUIT XXI
        cinemas.add(createCinema(
                6, "BAYWALK PLUIT XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(2, "IMAX", 85000, "12:00", "15:30", "19:00"),
                schedule(4, "Regular 2D", 55000, "13:00", "15:30", "18:00"),
                schedule(5, "The Premiere", 120000, "14:00", "17:00", "20:00"),
                schedule(7, "Regular 3D", 65000, "12:30", "15:00", "17:30"),
                schedule(11, "Regular 2D", 55000, "13:30", "16:30", "19:30"),
                schedule(20, "Regular 3D", 65000, "14:00", "17:00", "20:00")
        ));

        // 7. BLOK M SQUARE XXI
        cinemas.add(createCinema(
                7, "BLOK M SQUARE XXI",
                List.of("cinema_xxi_logo"),
                schedule(1, "Regular 2D", 50000, "12:00", "14:00", "16:00", "18:00"),
                schedule(3, "Regular 2D", 50000, "13:00", "15:00", "17:00"),
                schedule(8, "Regular 2D", 50000, "14:00", "16:30", "19:00"),
                schedule(12, "Regular 2D", 50000, "12:30", "15:30", "18:30")
        ));

        // 8. BLOK M XXI
        cinemas.add(createCinema(
                8, "BLOK M XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(2, "Regular 2D", 55000, "12:00", "15:00", "18:00"),
                schedule(5, "The Premiere", 110000, "13:00", "16:00", "19:00"),
                schedule(6, "Regular 2D", 55000, "14:00", "17:00", "20:00"),
                schedule(13, "IMAX", 80000, "12:30", "16:00", "19:30"),
                schedule(21, "Regular 2D", 50000, "13:30", "16:30", "19:30")
        ));

        // 9. CIJANTUNG XXI
        cinemas.add(createCinema(
                9, "CIJANTUNG XXI",
                List.of("cinema_xxi_logo"),
                schedule(1, "Regular 2D", 45000, "12:00", "14:15", "16:30"),
                schedule(4, "Regular 2D", 45000, "13:00", "15:30", "18:00"),
                schedule(7, "Regular 3D", 55000, "12:30", "15:00", "17:30"),
                schedule(14, "Regular 2D", 45000, "14:00", "16:30", "19:00")
        ));

        // 10. CIPINANG XXI
        cinemas.add(createCinema(
                10, "CIPINANG XXI",
                List.of("cinema_xxi_logo"),
                schedule(2, "Regular 2D", 45000, "12:00", "15:00", "18:00"),
                schedule(3, "Regular 2D", 45000, "13:00", "15:00", "17:00"),
                schedule(5, "Regular 2D", 50000, "14:00", "17:00", "20:00"),
                schedule(9, "Regular 2D", 45000, "12:30", "15:00", "17:30"),
                schedule(22, "Regular 3D", 60000, "13:30", "16:30", "19:30")
        ));

        // 11. CIPLAZ CENGKARENG XXI
        cinemas.add(createCinema(
                11, "CIPLAZ CENGKARENG XXI",
                List.of("cinema_xxi_logo"),
                schedule(1, "Regular 2D", 45000, "12:00", "14:30", "17:00"),
                schedule(6, "Regular 2D", 45000, "13:00", "16:00", "19:00"),
                schedule(10, "Regular 2D", 50000, "12:30", "15:30", "18:30"),
                schedule(15, "Regular 2D", 45000, "14:00", "16:00", "18:00")
        ));

        // 12. CIPLAZ KLENDER XXI
        cinemas.add(createCinema(
                12, "CIPLAZ KLENDER XXI",
                List.of("cinema_xxi_logo"),
                schedule(3, "Regular 2D", 45000, "12:00", "14:00", "16:00"),
                schedule(4, "Regular 2D", 45000, "13:00", "15:30", "18:00"),
                schedule(8, "Regular 2D", 45000, "14:00", "17:00", "20:00"),
                schedule(11, "Regular 2D", 50000, "12:30", "15:30", "18:30"),
                schedule(23, "Regular 2D", 50000, "13:30", "16:30", "19:30")
        ));

        // 13. CITRA XPERIENCE XXI
        cinemas.add(createCinema(
                13, "CITRA XPERIENCE XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(2, "IMAX", 85000, "12:00", "15:30", "19:00"),
                schedule(5, "The Premiere", 120000, "13:00", "16:00", "19:00"),
                schedule(7, "Regular 3D", 65000, "12:30", "15:00", "17:30"),
                schedule(12, "Regular 2D", 55000, "14:00", "17:00", "20:00"),
                schedule(16, "IMAX", 85000, "13:30", "17:00", "20:30"),
                schedule(24, "Regular 3D", 65000, "14:30", "17:30", "20:30")
        ));

        // 14. CITRA XXI
        cinemas.add(createCinema(
                14, "CITRA XXI",
                List.of("cinema_xxi_logo"),
                schedule(1, "Regular 2D", 45000, "12:00", "14:00", "16:00"),
                schedule(3, "Regular 2D", 45000, "13:00", "15:00", "17:00"),
                schedule(9, "Regular 2D", 45000, "12:30", "15:00", "17:30"),
                schedule(14, "Regular 2D", 45000, "14:00", "16:30", "19:00")
        ));

        // 15. CITY PLAZA JATINEGARA XXI
        cinemas.add(createCinema(
                15, "CITY PLAZA JATINEGARA XXI",
                List.of("cinema_xxi_logo"),
                schedule(2, "Regular 2D", 45000, "12:00", "15:00", "18:00"),
                schedule(4, "Regular 2D", 45000, "13:00", "15:30", "18:00"),
                schedule(6, "Regular 2D", 50000, "12:30", "15:30", "18:30"),
                schedule(10, "Regular 2D", 50000, "14:00", "17:00", "20:00"),
                schedule(25, "Regular 2D", 50000, "13:30", "16:30", "19:30")
        ));

        // 16. DAAN MOGOT XXI
        cinemas.add(createCinema(
                16, "DAAN MOGOT XXI",
                List.of("cinema_xxi_logo"),
                schedule(1, "Regular 2D", 45000, "12:00", "14:15", "16:30"),
                schedule(5, "Regular 2D", 50000, "13:00", "16:00", "19:00"),
                schedule(7, "Regular 2D", 45000, "12:30", "15:00", "17:30"),
                schedule(13, "Regular 2D", 50000, "14:00", "17:00", "20:00")
        ));

        // 17. DJAKARTA XXI
        cinemas.add(createCinema(
                17, "DJAKARTA XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(2, "Regular 2D", 60000, "12:00", "15:00", "18:00"),
                schedule(5, "The Premiere", 130000, "13:00", "16:00", "19:00"),
                schedule(6, "Regular 2D", 60000, "14:00", "17:00", "20:00"),
                schedule(11, "IMAX", 85000, "12:30", "16:00", "19:30"),
                schedule(17, "IMAX", 85000, "13:30", "17:00", "20:30"),
                schedule(26, "Regular 3D", 70000, "14:30", "17:30", "20:30")
        ));

        // 18. EMPORIUM PLUIT XXI
        cinemas.add(createCinema(
                18, "EMPORIUM PLUIT XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(1, "Regular 2D", 55000, "12:00", "14:30", "17:00"),
                schedule(4, "Regular 3D", 65000, "13:00", "15:30", "18:00"),
                schedule(8, "Regular 2D", 55000, "12:30", "15:30", "18:30"),
                schedule(12, "Regular 2D", 55000, "14:00", "17:00", "20:00"),
                schedule(16, "IMAX", 85000, "13:30", "17:00", "20:30"),
                schedule(20, "The Premiere", 120000, "14:30", "17:30", "20:30")
        ));

        // 19. GANDARIA CITY XXI
        cinemas.add(createCinema(
                19, "GANDARIA CITY XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo", "imax_logo"),
                schedule(2, "IMAX", 90000, "12:00", "15:30", "19:00"),
                schedule(5, "The Premiere", 140000, "13:00", "16:00", "19:00"),
                schedule(6, "IMAX", 90000, "14:00", "17:30", "21:00"),
                schedule(13, "Regular 2D", 60000, "12:30", "15:30", "18:30"),
                schedule(17, "IMAX", 90000, "13:30", "17:00", "20:30"),
                schedule(24, "Regular 3D", 70000, "14:30", "17:30", "20:30"),
                schedule(29, "IMAX", 90000, "12:15", "15:45", "19:15")
        ));

        // 20. GRAND INDONESIA XXI
        cinemas.add(createCinema(
                20, "GRAND INDONESIA XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo", "imax_logo"),
                schedule(2, "IMAX", 95000, "12:00", "15:30", "19:00"),
                schedule(5, "The Premiere", 150000, "13:00", "16:00", "19:00"),
                schedule(6, "IMAX", 95000, "14:00", "17:30", "21:00"),
                schedule(10, "Regular 2D", 65000, "12:30", "15:30", "18:30"),
                schedule(16, "IMAX", 95000, "13:30", "17:00", "20:30"),
                schedule(17, "IMAX", 95000, "14:30", "18:00", "21:30"),
                schedule(25, "The Premiere", 150000, "12:15", "15:15", "18:15"),
                schedule(29, "IMAX", 95000, "12:45", "16:15", "19:45")
        ));

        // 21. KOTA KASABLANKA XXI
        cinemas.add(createCinema(
                21, "KOTA KASABLANKA XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(1, "Regular 2D", 60000, "12:00", "14:30", "17:00"),
                schedule(3, "Regular 3D", 70000, "13:00", "15:30", "18:00"),
                schedule(5, "The Premiere", 130000, "14:00", "17:00", "20:00"),
                schedule(8, "Regular 2D", 60000, "12:30", "15:30", "18:30"),
                schedule(14, "Regular 2D", 60000, "13:30", "16:00", "18:30"),
                schedule(18, "Regular 2D", 60000, "14:30", "17:30", "20:30")
        ));

        // 22. MALL KELAPA GADING XXI
        cinemas.add(createCinema(
                22, "MALL KELAPA GADING XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo", "imax_logo"),
                schedule(2, "IMAX", 90000, "12:00", "15:30", "19:00"),
                schedule(4, "Regular 3D", 75000, "13:00", "15:30", "18:00"),
                schedule(5, "The Premiere", 140000, "14:00", "17:00", "20:00"),
                schedule(7, "Regular 3D", 75000, "12:30", "15:00", "17:30"),
                schedule(13, "IMAX", 90000, "13:30", "17:00", "20:30"),
                schedule(20, "Regular 3D", 75000, "14:30", "17:30", "20:30"),
                schedule(22, "The Premiere", 140000, "12:15", "15:15", "18:15")
        ));

        // 23. PONDOK INDAH MALL XXI
        cinemas.add(createCinema(
                23, "PONDOK INDAH MALL XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo", "imax_logo"),
                schedule(2, "IMAX", 95000, "12:00", "15:30", "19:00"),
                schedule(5, "The Premiere", 150000, "13:00", "16:00", "19:00"),
                schedule(6, "Regular 2D", 65000, "14:00", "17:00", "20:00"),
                schedule(11, "Regular 2D", 65000, "12:30", "15:30", "18:30"),
                schedule(17, "IMAX", 95000, "13:30", "17:00", "20:30"),
                schedule(23, "Regular 2D", 65000, "14:30", "17:30", "20:30"),
                schedule(25, "The Premiere", 150000, "12:15", "15:15", "18:15")
        ));

        // 24. PLAZA SENAYAN XXI
        cinemas.add(createCinema(
                24, "PLAZA SENAYAN XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(1, "Regular 2D", 60000, "12:00", "14:30", "17:00"),
                schedule(2, "Regular 2D", 60000, "13:00", "16:00", "19:00"),
                schedule(5, "The Premiere", 135000, "14:00", "17:00", "20:00"),
                schedule(6, "Regular 2D", 60000, "12:30", "15:30", "18:30"),
                schedule(12, "Regular 2D", 60000, "13:30", "16:30", "19:30")
        ));

        // 25. PONDOK GEDE XXI
        cinemas.add(createCinema(
                25, "PONDOK GEDE XXI",
                List.of("cinema_xxi_logo"),
                schedule(1, "Regular 2D", 45000, "12:00", "14:15", "16:30"),
                schedule(3, "Regular 2D", 45000, "13:00", "15:00", "17:00"),
                schedule(7, "Regular 2D", 45000, "12:30", "15:00", "17:30"),
                schedule(9, "Regular 2D", 45000, "14:00", "16:30", "19:00"),
                schedule(15, "Regular 2D", 50000, "13:30", "16:00", "18:30")
        ));

        // 26. SUMMARECON MALL BEKASI XXI
        cinemas.add(createCinema(
                26, "SUMMARECON MALL BEKASI XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo", "imax_logo"),
                schedule(2, "IMAX", 85000, "12:00", "15:30", "19:00"),
                schedule(4, "Regular 3D", 70000, "13:00", "15:30", "18:00"),
                schedule(5, "The Premiere", 125000, "14:00", "17:00", "20:00"),
                schedule(7, "Regular 3D", 70000, "12:30", "15:00", "17:30"),
                schedule(16, "IMAX", 85000, "13:30", "17:00", "20:30"),
                schedule(21, "Regular 2D", 55000, "14:30", "17:30", "20:30"),
                schedule(28, "Regular 3D", 70000, "12:15", "15:15", "18:15")
        ));

        // 27. LIPPO MALL PURI XXI
        cinemas.add(createCinema(
                27, "LIPPO MALL PURI XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(1, "Regular 2D", 55000, "12:00", "14:30", "17:00"),
                schedule(4, "Regular 3D", 65000, "13:00", "15:30", "18:00"),
                schedule(5, "The Premiere", 120000, "14:00", "17:00", "20:00"),
                schedule(10, "Regular 2D", 55000, "12:30", "15:30", "18:30"),
                schedule(18, "Regular 2D", 55000, "13:30", "16:30", "19:30"),
                schedule(26, "Regular 3D", 65000, "14:30", "17:30", "20:30")
        ));

        // 28. MALL TAMAN ANGGREK XXI
        cinemas.add(createCinema(
                28, "MALL TAMAN ANGGREK XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(2, "Regular 2D", 60000, "12:00", "15:00", "18:00"),
                schedule(3, "Regular 3D", 70000, "13:00", "15:00", "17:00"),
                schedule(5, "The Premiere", 130000, "14:00", "17:00", "20:00"),
                schedule(6, "Regular 2D", 60000, "12:30", "15:30", "18:30"),
                schedule(13, "Regular 2D", 60000, "13:30", "16:30", "19:30"),
                schedule(19, "Regular 3D", 70000, "14:30", "17:30", "20:30")
        ));

        // 29. SENAYAN CITY XXI
        cinemas.add(createCinema(
                29, "SENAYAN CITY XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(2, "Regular 2D", 65000, "12:00", "15:00", "18:00"),
                schedule(5, "The Premiere", 150000, "13:00", "16:00", "19:00"),
                schedule(6, "Regular 2D", 65000, "14:00", "17:00", "20:00"),
                schedule(11, "Regular 2D", 65000, "12:30", "15:30", "18:30"),
                schedule(17, "IMAX", 95000, "13:30", "17:00", "20:30"),
                schedule(24, "Regular 3D", 75000, "14:30", "17:30", "20:30"),
                schedule(29, "The Premiere", 150000, "12:15", "15:15", "18:15"),
                schedule(30, "Regular 3D", 75000, "13:15", "16:15", "19:15")
        ));

        // 30. TRANS STUDIO MALL CIBUBUR XXI
        cinemas.add(createCinema(
                30, "TRANS STUDIO MALL CIBUBUR XXI",
                List.of("cinema_xxi_logo", "the_premiere_logo"),
                schedule(1, "Regular 2D", 50000, "12:00", "14:30", "17:00"),
                schedule(3, "Regular 2D", 50000, "13:00", "15:00", "17:00"),
                schedule(4, "Regular 3D", 60000, "12:30", "15:00", "17:30"),
                schedule(7, "Regular 2D", 50000, "14:00", "16:30", "19:00"),
                schedule(12, "Regular 2D", 50000, "13:30", "16:30", "19:30"),
                schedule(16, "IMAX", 80000, "12:15", "15:45", "19:15"),
                schedule(20, "Regular 3D", 60000, "14:30", "17:30", "20:30")
        ));

        return cinemas;
    }
}
