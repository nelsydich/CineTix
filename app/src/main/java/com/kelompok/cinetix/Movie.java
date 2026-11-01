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

    private static Movie createMovie(
            int id,
            String title,
            String format,
            String category,
            String genre,
            int duration,
            String ageRating,
            String synopsis,
            int poster,
            String releaseDate,
            boolean comingSoon,
            String... cinemaType
    ) {
        return new Movie(
                id,
                title,
                format,
                category,
                genre,
                duration,
                ageRating,
                synopsis,
                poster,
                releaseDate,
                comingSoon,
                List.of(cinemaType)
        );
    }

    public static List<Movie> getMovies() {
        List<Movie> movies = new ArrayList<>();
        movies.addAll(getNowPlaying());
        movies.addAll(getComingSoon());
        return movies;
    }

    public static List<Movie> getNowPlaying() {
        List<Movie> movies = new ArrayList<>();
        movies.add(createMovie(
                1, "Agak Laen", "2D",
                "Now playing", "Comedy, Horror",
                119, "13+",
                "Empat sekawan penjaga rumah hantu di pasar malam berusaha menyelamatkan wahana mereka dari kebangkrutan.",
                R.drawable.agaklaen, "01 Feb 2024", false,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                2, "Dune: Part Two", "2D",
                "Now playing", "Sci-Fi, Adventure, Drama",
                166, "13+",
                "Paul Atreides bersatu dengan Chani dan kaum Fremen untuk membalaskan kehancuran keluarganya sekaligus menghadapi takdir besar di Arrakis.",
                R.drawable.dunepart2, "28 Feb 2024", false,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                3, "Kung Fu Panda 4", "2D",
                "Now playing", "Animation, Action, Comedy",
                94, "SU",
                "Po harus menemukan penerus Dragon Warrior dan menghadapi musuh baru yang mampu meniru kekuatan lawan-lawannya.",
                R.drawable.kungfu4, "08 Mar 2024", false,
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                4, "Inside Out 2", "2D",
                "Now playing", "Animation, Comedy, Family",
                96, "SU",
                "Riley memasuki masa remaja dan menghadapi berbagai emosi baru yang mengubah kehidupan di dalam pikirannya.",
                R.drawable.insideout2, "14 Jun 2024", false,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                5, "Deadpool & Wolverine", "2D",
                "Now playing", "Action, Comedy, Sci-Fi",
                127, "17+",
                "Deadpool mengajak Wolverine dalam sebuah perjalanan berbahaya untuk menyelamatkan dunia mereka.",
                R.drawable.deadpoolwolfrine, "26 Jul 2024", false,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                6, "Gladiator II", "2D",
                "Now playing", "Action, Drama, Adventure",
                148, "17+",
                "Lucius menghadapi kekuasaan Romawi dan berjuang mempertahankan kehormatan serta masa depan kekaisaran.",
                R.drawable.gladiator2, "15 Nov 2024", false,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                7, "Mufasa: The Lion King", "2D",
                "Now playing", "Animation, Adventure, Drama",
                118, "SU",
                "Kisah perjalanan Mufasa dari masa kecil hingga menjadi raja Pride Lands yang legendaris.",
                R.drawable.mufasa, "20 Dec 2024", false,
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                8, "Jumanji: Welcome to the Jungle", "2D, 4DX",
                "Now playing", "Adventure, Action, Comedy",
                119, "13+",
                "Empat remaja masuk ke dalam dunia permainan Jumanji dan harus menyelesaikan petualangan untuk kembali ke dunia nyata.",
                R.drawable.jumanji3, "20 Dec 2017", false,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                9, "The Angry Birds Movie 2", "2D",
                "Now playing", "Animation, Comedy, Family",
                97, "SU",
                "Red dan kawan-kawannya harus bekerja sama dengan musuh lama untuk menghadapi ancaman baru.",
                R.drawable.burungmarah3, "14 Aug 2019", false,
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                10, "Avengers: Endgame", "2D",
                "Now playing", "Action, Sci-Fi, Adventure",
                181, "13+",
                "Para Avengers yang tersisa berusaha membalikkan kehancuran akibat tindakan Thanos dan menyelamatkan alam semesta.",
                R.drawable.avengers_doomsday, "24 Apr 2019", false,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                11, "Spider-Man: No Way Home", "2D",
                "Now playing", "Action, Adventure, Sci-Fi",
                148, "13+",
                "Peter Parker meminta bantuan Doctor Strange untuk mengembalikan identitas rahasianya, tetapi sebuah kesalahan membuka ancaman dari multiverse.",
                R.drawable.dunepart2, "15 Dec 2021", false,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                12, "Jurassic World Dominion", "2D, 4DX",
                "Now playing", "Action, Adventure, Sci-Fi",
                147, "13+",
                "Manusia dan dinosaurus harus hidup berdampingan ketika makhluk prasejarah mulai menyebar ke seluruh dunia.",
                R.drawable.gladiator2, "10 Jun 2022", false,
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                13, "The Batman", "2D",
                "Now playing", "Action, Crime, Thriller",
                176, "13+",
                "Batman menyelidiki rangkaian kejahatan misterius yang mengungkap korupsi besar di Kota Gotham.",
                R.drawable.deadpoolwolfrine, "02 Mar 2022", false,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                14, "Puss in Boots: The Last Wish", "2D",
                "Now playing", "Animation, Adventure, Comedy",
                102, "SU",
                "Puss in Boots menyadari bahwa dirinya telah menghabiskan sebagian besar nyawanya dan berusaha menemukan keinginan terakhir.",
                R.drawable.kungfu4, "21 Dec 2022", false,
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                15, "A Quiet Place: Day One", "2D",
                "Now playing", "Horror, Thriller, Sci-Fi",
                99, "17+",
                "Seorang perempuan berusaha bertahan hidup ketika makhluk asing dengan pendengaran tajam mulai menyerang kota New York.",
                R.drawable.agaklaen, "26 Jun 2024", false,
                "cinema_xxi_logo", "the_premiere_logo"
        ));
        return movies;
    }

    public static List<Movie> getComingSoon() {
        List<Movie> movies = new ArrayList<>();
        // TODO: ganti dengan gambar asli (coming_1, coming_2, coming_3) jika sudah tersedia
        movies.add(createMovie(
                16, "Avengers: Doomsday", "2D",
                "Coming soon", "Action, Sci-Fi, Adventure",
                150, "13+",
                "Para pahlawan dari berbagai dunia harus bersatu menghadapi ancaman besar yang dipimpin oleh Doctor Doom.",
                R.drawable.avengers_doomsday, "18 Dec 2026", true,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                17, "Dune: Messiah", "2D",
                "Coming soon", "Sci-Fi, Adventure, Drama",
                155, "13+",
                "Paul Atreides menghadapi konsekuensi dari kekuasaannya sebagai Kaisar di tengah konflik politik dan keagamaan.",
                R.drawable.dunepart2, "18 Dec 2026", true,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                18, "Jumanji 3", "2D, 4DX",
                "Coming soon", "Adventure, Action, Comedy",
                120, "13+",
                "Petualangan baru dimulai ketika permainan Jumanji kembali membawa para pemain ke dalam dunia yang penuh tantangan.",
                R.drawable.jumanji3, "11 Dec 2026", true,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                19, "Angry Birds 3", "2D",
                "Coming soon", "Animation, Family, Comedy",
                96, "SU",
                "Red dan Silver menghadapi tantangan baru ketika kehidupan keluarga dan ancaman misterius mulai mengganggu Bird Island.",
                R.drawable.burungmarah3, "23 Dec 2026", true,
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                20, "Shrek 5", "2D",
                "Coming soon", "Animation, Comedy, Fantasy",
                100, "SU",
                "Shrek dan keluarganya kembali dalam petualangan baru yang penuh humor dan kejutan di dunia Far Far Away.",
                R.drawable.kungfu4, "23 Dec 2026", true,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                21, "Sonic the Hedgehog 4", "2D, 4DX",
                "Coming soon", "Action, Adventure, Family",
                110, "SU",
                "Sonic dan teman-temannya kembali menghadapi ancaman baru yang menguji kecepatan dan persahabatan mereka.",
                R.drawable.kungfu4, "19 Mar 2027", true,
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                22, "Frozen 3", "2D",
                "Coming soon", "Animation, Fantasy, Musical",
                110, "SU",
                "Anna dan Elsa kembali menjelajahi dunia Arendelle dan menghadapi misteri baru yang berkaitan dengan kekuatan es.",
                R.drawable.insideout2, "24 Nov 2027", true,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                23, "The Batman: Part II", "2D",
                "Coming soon", "Action, Crime, Thriller",
                150, "13+",
                "Bruce Wayne kembali menghadapi kejahatan dan konspirasi yang mengancam keamanan Kota Gotham.",
                R.drawable.gladiator2, "01 Oct 2027", true,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                24, "Spider-Man: Beyond the Spider-Verse", "2D",
                "Coming soon", "Animation, Action, Sci-Fi",
                120, "13+",
                "Miles Morales melanjutkan perjalanan melintasi multiverse untuk menghadapi konflik yang menentukan masa depannya.",
                R.drawable.dunepart2, "18 Jun 2027", true,
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                25, "The Lord of the Rings: The Hunt for Gollum", "2D",
                "Coming soon", "Fantasy, Adventure, Drama",
                140, "13+",
                "Sebuah perjalanan dimulai untuk menemukan Gollum sebelum rahasia tentang cincin kekuasaan jatuh ke tangan yang salah.",
                R.drawable.mufasa, "17 Dec 2027", true,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                26, "The Super Mario Galaxy Movie", "2D",
                "Coming soon", "Animation, Adventure, Comedy",
                100, "SU",
                "Mario dan teman-temannya menjelajahi galaksi baru dan menghadapi berbagai tantangan di luar Kerajaan Jamur.",
                R.drawable.kungfu4, "03 Apr 2026", true,
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                27, "Mortal Kombat 2", "2D",
                "Coming soon", "Action, Fantasy, Martial Arts",
                115, "17+",
                "Para petarung Earthrealm kembali menghadapi pertarungan berbahaya untuk mempertahankan dunia mereka.",
                R.drawable.deadpoolwolfrine, "08 May 2026", true,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                28, "Toy Story 5", "2D",
                "Coming soon", "Animation, Comedy, Family",
                105, "SU",
                "Woody, Buzz, dan teman-temannya menghadapi perubahan baru ketika teknologi mulai memengaruhi kehidupan anak-anak.",
                R.drawable.insideout2, "19 Jun 2026", true,
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                29, "The Odyssey", "2D",
                "Coming soon", "Adventure, Drama, Fantasy",
                150, "13+",
                "Perjalanan panjang Odysseus untuk kembali ke rumah setelah perang Troya dipenuhi berbagai rintangan dan makhluk mitologi.",
                R.drawable.gladiator2, "17 Jul 2026", true,
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                30, "Moana 2", "2D",
                "Coming soon", "Animation, Adventure, Musical",
                100, "SU",
                "Moana kembali berlayar melintasi lautan untuk menjawab panggilan leluhur dan menemukan pulau-pulau baru.",
                R.drawable.mufasa, "27 Nov 2024", true,
                "cinema_xxi_logo"
        ));
        return movies;
    }
}