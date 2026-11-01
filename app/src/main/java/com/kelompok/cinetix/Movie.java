package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.List;

public class Movie {
    private final int id;
    private final String title;
    private final String format;
    private final String category;
    private final String genre;
    private final int duration;
    private final String ageRating;
    private final String synopsis;
    private final int posterRes;
    private final String releaseDate;
    private final boolean isComingSoon;
    private final List<String> cinemaType;

    public Movie(int id, String title, String format, String category, String genre, int duration, String ageRating, String synopsis, int posterRes, String releaseDate, boolean isComingSoon, List<String> cinemaType) {
        this.id = id;
        this.title = title;
        this.format = format;
        this.category = category;
        this.genre = genre;
        this.duration = duration;
        this.ageRating = ageRating;
        this.synopsis = synopsis;
        this.posterRes = posterRes;
        this.releaseDate = releaseDate;
        this.isComingSoon = isComingSoon;
        this.cinemaType = cinemaType;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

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

    public List<String> getCinemaType() {return cinemaType;}
}

class MovieData {

    public static List<Movie> getMovies() {
        List<Movie> movies = new ArrayList<>();
        movies.addAll(getNowPlaying());
        movies.addAll(getComingSoon());
        return movies;
    }

    public static List<Movie> getNowPlaying() {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie(
                1,
                "Agak Laen",
                "2D" ,
                "Now playing",
                "Komedi, Horor",
                119,
                "13+",
                "Empat sekawan penjaga rumah hantu di pasar malam berusaha mencari cara menyulap wahana mereka agar tidak bangkrut.",
                R.drawable.agaklaen,
                "01 Feb 2024",
                false,
                List.of("cinema_xxi_logo", "the_premiere_logo")
        ));
        movies.add(new Movie(
                2,
                "Dune: Part Two",
                "2D" ,
                "Now playing",
                "Komedi, Horor",
                119,
                "13+",
                "Paul Atreides bersatu kembali dengan Chani dan kaum Fremen saat dia melakukan pembalasan terhadap para konspirator yang menghancurkan keluarganya.",
                R.drawable.dunepart2,
                "28 Feb 2024",
                false,
                List.of("cinema_xxi_logo")
        ));
        movies.add(new Movie(
                3,
                "Kung Fu Panda 4",
                "2D" ,
                "Now playing",
                "Komedi, Horor",
                119,
                "13+",
                "Po ditunjuk untuk menjadi Pemimpin Spiritual Lembah Kedamaian dan harus menemukan serta melatih Dragon Warrior baru.",
                R.drawable.kungfu4,
                "03 Mar 2024",
                false,
                List.of("cinema_xxi_logo")
        ));
        return movies;
    }

    public static List<Movie> getComingSoon() {
        List<Movie> movies = new ArrayList<>();
        // TODO: ganti dengan gambar asli (coming_1, coming_2, coming_3) jika sudah tersedia
        movies.add(new Movie(
                4,
                "Inside Out 2",
                "2D" ,
                "Coming soon",
                "Komedi, Horor",
                119,
                "13+",
                "Kembali ke dalam pikiran Riley yang baru menginjak usia remaja.",
                R.drawable.insideout2,
                "14 Jun 2026",
                true,
                List.of("cinema_xxi_logo", "the_premiere_logo")
        ));
        movies.add(new Movie(
                5,
                "Deadpool & Wolverine",
                "2D" ,
                "Coming soon",
                "Komedi, Horor",
                119,
                "13+",
                "Wolverine yang sedang pulih dari cedera bertemu dengan Deadpool.",
                R.drawable.deadpoolwolfrine,
                "26 Jul 2026",
                true,
                List.of("cinema_xxi_logo")
        ));
        movies.add(new Movie(
                6,
                "Gladiator II",
                "2D" ,
                "Coming soon",
                "Komedi, Horor",
                119,
                "13+",
                "Kisah Lucius, putra Lucilla yang mengagumi Maximus sejak kecil.",
                R.drawable.gladiator2,
                "22 Nov 2026",
                true,
                List.of("cinema_xxi_logo", "the_premiere_logo")
        ));
        movies.add(new Movie(
                7,
                "Avenger Doomsday",
                "2D" ,
                "Coming soon",
                "Adventure, Action, Heroic",
                119,
                "13+",
                "Ancaman baru datang dari Dr. Doom. Bagaimana Avengers bisa melindungi semesta?",
                R.drawable.avengers_doomsday,
                "18 Des 2026",
                true,
                List.of("cinema_xxi_logo")
        ));
        movies.add(new Movie(
                8,
                "Mufasa: The Lion King",
                "2D" ,
                "Coming soon",
                "Komedi, Horor",
                119,
                "13+",
                "Kisah asal-usul Mufasa menjadi raja Pride Lands yang legendaris.",
                R.drawable.mufasa,
                "20 Des 2026",
                true,
                List.of("cinema_xxi_logo")
        ));
        movies.add(new Movie(
                9,
                "Angry Birds 3",
                "2D" ,
                "Coming soon",
                "Family, Adventure, Animation",
                96,
                "13+",
                "Dinamika keluarga dan perjalanan Red menjadi seorang ayah. Setelah menikah dengan Silver, mereka membesarkan tiga anak yang sedang tumbuh remaja dan memiliki kepribadian pemberontak. Di tengah kekacauan mengurus anak dan tugasnya sebagai pelindung pulau, sebuah ancaman misterius baru datang mengintai Bird Island dan Piggy Island",
                R.drawable.burungmarah3,
                "23 Des 2026",
                true,
                List.of("cinema_xxi_logo")
        ));
        movies.add(new Movie(
                10,
                "Jumanji: Open World",
                "2D" ,
                "Coming soon",
                "Family, Adventure, Action",
                96,
                "13+",
                "Kali ini game Jumanji rusak dan keluar dari konsolnya. Hal ini menyebabkan dunia game dan karakternya (seperti avatar ikonik mereka) lepas kendali ke dunia nyata dan menciptakan kekacauan total.",
                R.drawable.jumanji3,
                "25 Des 2026",
                true,
                List.of("cinema_xxi_logo")
        ));
        return movies;
    }
}