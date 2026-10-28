package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.List;

public class MovieData {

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
                R.drawable.poster_1,
                "2D" ,
                "Now playing",
                "Komedi • Horor",
                119,
                "13+",
                "Empat sekawan penjaga rumah hantu di pasar malam berusaha mencari cara menyulap wahana mereka agar tidak bangkrut.",
                R.drawable.poster_1,
                "01 Feb 2024",
                false
        ));
        movies.add(new Movie(
                2,
                "Dune: Part Two",
                R.drawable.poster_1,
                "2D" ,
                "Now playing",
                "Komedi • Horor",
                119,
                "13+",
                "Paul Atreides bersatu kembali dengan Chani dan kaum Fremen saat dia melakukan pembalasan terhadap para konspirator yang menghancurkan keluarganya.",
                R.drawable.poster_2,
                "28 Feb 2024",
                false
        ));
        movies.add(new Movie(
                3,
                "Kung Fu Panda 4",
                R.drawable.poster_1,
                "2D" ,
                "Now playing",
                "Komedi • Horor",
                119,
                "13+",
                "Po ditunjuk untuk menjadi Pemimpin Spiritual Lembah Kedamaian dan harus menemukan serta melatih Dragon Warrior baru.",
                R.drawable.poster_3,
                "03 Mar 2024",
                false
        ));
        return movies;
    }

    public static List<Movie> getComingSoon() {
        List<Movie> movies = new ArrayList<>();
        // TODO: ganti dengan gambar asli (coming_1, coming_2, coming_3) jika sudah tersedia
        movies.add(new Movie(
                4,
                "Inside Out 2",
                R.drawable.poster_1,
                "2D" ,
                "Coming soon",
                "Komedi • Horor",
                119,
                "13+",
                "Kembali ke dalam pikiran Riley yang baru menginjak usia remaja.",
                R.drawable.poster_1,
                "14 Jun 2026",
                true
        ));
        movies.add(new Movie(
                5,
                "Deadpool & Wolverine",
                R.drawable.poster_1,
                "2D" ,
                "Coming soon",
                "Komedi • Horor",
                119,
                "13+",
                "Wolverine yang sedang pulih dari cedera bertemu dengan Deadpool.",
                R.drawable.poster_2,
                "26 Jul 2026",
                true
        ));
        movies.add(new Movie(
                6,
                "Gladiator II",
                R.drawable.poster_1,
                "2D" ,
                "Coming soon",
                "Komedi • Horor",
                119,
                "13+",
                "Kisah Lucius, putra Lucilla yang mengagumi Maximus sejak kecil.",
                R.drawable.poster_3,
                "22 Nov 2026",
                true
        ));
        movies.add(new Movie(
                7,
                "Mufasa: The Lion King",
                R.drawable.poster_1,
                "2D" ,
                "Coming soon",
                "Komedi • Horor",
                119,
                "13+",
                "Kisah asal-usul Mufasa menjadi raja Pride Lands yang legendaris.",
                R.drawable.poster_1,
                "20 Des 2026",
                true
        ));
        return movies;
    }
}
