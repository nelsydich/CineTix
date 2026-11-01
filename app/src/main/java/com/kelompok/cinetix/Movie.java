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
    private final String producer;
    private final String director;
    private final String writers;
    private final String production;

    public Movie(int id, String title, String format, String category, String genre, int duration, String ageRating, String synopsis, int posterRes, String releaseDate, boolean isComingSoon, List<String> cinemaType, String producer, String director, String writers, String production) {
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
        this.producer = producer;
        this.director = director;
        this.writers = writers;
        this.production = production;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getFormat() {
        return format;
    }

    public String getCategory() {
        return category;
    }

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

    public List<String> getCinemaType() {
        return cinemaType;
    }

    public String getProducer() {
        return producer;
    }

    public String getDirector() {
        return director;
    }

    public String getWriters() {
        return writers;
    }

    public String getProduction() {
        return production;
    }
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
            String producer,
            String director,
            String writers,
            String production,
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
                List.of(cinemaType),
                producer,
                director,
                writers,
                production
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
                "\t\t\t\tEmpat sahabat, Bene, Boris, Jegel, dan Oki, mengelola sebuah rumah hantu di pasar malam yang sepi pengunjung. Ketika usaha mereka terancam bangkrut, mereka berusaha mencari cara agar wahana tersebut kembali ramai dan mampu menarik perhatian pengunjung. Namun, sebuah kejadian tak terduga justru mengubah keadaan ketika salah satu pengunjung mengalami insiden di dalam rumah hantu." + "\n\n" + "\t\t\t\tDemi menyelamatkan usaha sekaligus menghindari masalah yang lebih besar, keempat sahabat itu berusaha menyembunyikan kejadian tersebut.Berbagai keputusan konyol dan situasi tak terduga membuat persahabatan mereka diuji.Di tengah kekacauan itu, mereka",
                R.drawable.agaklaen, "01 Feb 2024", false,
                "Ernest Prakasa, Dipa Andika",
                "Muhadkly Acho",
                "Muhadkly Acho",
                "Imajinari",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                2, "Dune: Part Two", "2D",
                "Now playing", "Sci-Fi, Adventure, Drama",
                166, "13+",
                "\t\t\t\tSetelah kehancuran House Atreides, Paul Atreides melanjutkan perjalanannya di Arrakis bersama Chani dan kaum Fremen.Ia berusaha memahami kehidupan masyarakat gurun sekaligus membangun kepercayaan dengan kelompok yang telah lama melawan kekuasaan House Harkonnen.Sementara itu, ancaman politik dan perebutan kendali atas Arrakis semakin membesar karena planet tersebut menyimpan sumber daya yang sangat berharga." + "\n\n" + "\t\t\t\tKetika Paul semakin dekat dengan kaum Fremen, ia mulai dihadapkan pada ramalan dan kemungkinan masa depan yang dapat mengubah seluruh alam semesta.Bersama Chani dan para sekutunya, ia harus menentukan langkah di tengah konflik, pengkhianatan, serta kekuatan besar yang saling berebut kekuasaan.Perjalanan tersebut membuat Paul harus mempertimbangkan harga yang harus dibayar untuk membalas kehancuran keluarganya.",
                R.drawable.dunepart2, "28 Feb 2024", false,
                "Mary Parent, Cale Boyter, Denis Villeneuve, Tanya Lapointe",
                "Denis Villeneuve",
                "Denis Villeneuve, Jon Spaihts",
                "Legendary Pictures",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                3, "Kung Fu Panda 4", "2D",
                "Now playing", "Animation, Action, Comedy",
                94, "SU",
                "\t\t\t\tPo telah menjalani banyak petualangan sebagai Dragon Warrior dan kini menghadapi tanggung jawab baru sebagai pemimpin spiritual Lembah Damai. Sebelum menjalankan peran tersebut, ia harus menemukan sosok yang tepat untuk menggantikannya sebagai Dragon Warrior. Namun, Po masih kesulitan meninggalkan kebiasaannya bertarung dan menerima perubahan besar dalam hidupnya." + "\n\n" + "\t\t\t\tDi tengah pencarian itu, Po bertemu Zhen, seekor rubah licik yang memiliki pengetahuan tentang ancaman baru bernama The Chameleon. Musuh tersebut mampu berubah wujud dan meniru kemampuan para ahli kung fu. Po dan Zhen harus bekerja sama menghadapi bahaya yang mengancam dunia kung fu sekaligus memahami arti kepercayaan dan tanggung jawab."
                , R.drawable.kungfu4, "08 Mar 2024", false,
                "Rebecca Huntley",
                "Mike Mitchell",
                "Jonathan Aibel, Glenn Berger, Darren Lemke",
                "DreamWorks Animation",
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                4, "Inside Out 2", "2D",
                "Now playing", "Animation, Comedy, Family",
                96, "SU",
                "\t\t\t\tRiley kini beranjak remaja dan mulai menghadapi perubahan besar dalam kehidupan sosial maupun emosionalnya. Di dalam markas pikirannya, Joy, Sadness, Anger, Fear, dan Disgust berusaha menjaga keseimbangan agar Riley dapat menjalani hari-harinya. Namun, masa remaja membawa perubahan yang tidak sederhana, termasuk munculnya emosi-emosi baru yang belum pernah mereka hadapi sebelumnya." + "\n\n" + "\t\t\t\tAnxiety, Envy, Embarrassment, dan Ennui hadir dan mulai memengaruhi cara Riley melihat dirinya sendiri serta orang-orang di sekitarnya. Perbedaan cara pandang antara emosi lama dan emosi baru memicu kekacauan di dalam pikirannya. Mereka harus belajar bekerja sama agar Riley dapat memahami perasaannya, menerima perubahan, dan menemukan jati diri di tengah tekanan untuk menjadi pribadi yang lebih dewasa."
                , R.drawable.insideout2, "14 Jun 2024", false,
                "Mark Nielsen",
                "Kelsey Mann",
                "Meg LeFauve, Dave Holstein",
                "Pixar Animation Studios",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                5, "Deadpool & Wolverine", "2D",
                "Now playing", "Action, Comedy, Sci-Fi",
                127, "17+",
                "\t\t\t\tWade Wilson, yang dikenal sebagai Deadpool, berusaha menjalani kehidupan yang lebih tenang setelah meninggalkan masa lalunya sebagai tentara bayaran. Namun, kehidupannya kembali berubah ketika sebuah organisasi misterius dari luar realitas mengungkap ancaman yang dapat menghapus dunia tempat ia tinggal. Untuk menghadapi situasi tersebut, Wade membutuhkan bantuan seseorang yang memiliki kemampuan bertarung luar biasa." + "\n\n" + "\t\t\t\tIa kemudian berusaha merekrut Wolverine, seorang mutan yang memiliki masa lalu kelam dan tidak tertarik terlibat dalam urusan Deadpool. Keduanya terpaksa bekerja sama dalam perjalanan lintas realitas yang penuh bahaya. Dengan kepribadian yang bertolak belakang, mereka harus menghadapi musuh kuat sekaligus menyelesaikan persoalan pribadi yang selama ini membayangi kehidupan masing-masing."
                , R.drawable.deadpoolwolfrine, "26 Jul 2024", false,
                "Kevin Feige, Ryan Reynolds, Shawn Levy, Lauren Shuler Donner",
                "Shawn Levy",
                "Ryan Reynolds, Rhett Reese, Paul Wernick, Zeb Wells, Shawn Levy",
                "Marvel Studios",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                6, "Gladiator II", "2D",
                "Now playing", "Action, Drama, Adventure",
                148, "17+",
                "\t\t\t\tBertahun-tahun setelah peristiwa film sebelumnya, Lucius Verus hidup jauh dari Roma setelah kehilangan keluarganya dan menyaksikan kekejaman kekuasaan. Ketika wilayah tempat tinggalnya diserang oleh pasukan Romawi, ia ditangkap dan dipaksa memasuki dunia para gladiator. Pengalaman tersebut membangkitkan kembali kenangan tentang masa lalu serta kebenciannya terhadap para penguasa yang telah merenggut kehidupannya." + "\n\n" + "\t\t\t\tDi bawah bimbingan seorang pelatih gladiator, Lucius mulai memperlihatkan kemampuan bertarung dan keberanian yang menarik perhatian masyarakat. Sementara itu, kekuasaan Roma berada di tangan kaisar yang kejam dan penuh ambisi. Lucius harus menentukan apakah ia akan terus berjuang demi keselamatannya sendiri atau menggunakan kesempatan tersebut untuk menghadapi kekuasaan yang telah menghancurkan hidupnya.", R.drawable.gladiator2, "15 Nov 2024", false,
                "Douglas Wick, Lucy Fisher, Ridley Scott, Michael Pruss",
                "Ridley Scott",
                "David Scarpa",
                "Scott Free Productions, Paramount Pictures",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                7, "Mufasa: The Lion King", "2D",
                "Now playing", "Animation, Adventure, Drama",
                118, "SU",
                "\t\t\t\tMufasa tumbuh sebagai anak singa yatim piatu yang harus bertahan hidup tanpa keluarga dan perlindungan. Dalam perjalanannya, ia bertemu Taka, seekor singa muda dari garis keturunan kerajaan. Pertemuan tersebut menjadi awal persahabatan yang membawa keduanya menjalani perjalanan panjang melintasi wilayah berbahaya, bertemu berbagai karakter, dan menghadapi ancaman dari kelompok singa lain." + "\n\n" + "\t\t\t\tSeiring waktu, Mufasa memperlihatkan keberanian, kepedulian, serta kemampuan memimpin yang membuatnya dihormati oleh hewan-hewan lain. Namun, perjalanan menuju takdirnya sebagai raja tidak selalu berjalan mudah. Persahabatan, kesetiaan, dan ambisi menjadi bagian penting dari kisah yang mengungkap bagaimana Mufasa membangun jati dirinya dan menemukan arti keluarga serta kepemimpinan.", R.drawable.mufasa, "20 Dec 2024", false,
                "Adele Romanski, Mark Ceryak, Peter Tobyansen",
                "Barry Jenkins",
                "Jeff Nathanson",
                "Walt Disney Pictures",
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                8, "Jumanji: Welcome to the Jungle", "2D, 4DX",
                "Now playing", "Adventure, Action, Comedy",
                119, "13+",
                "\t\t\t\tSpencer, Fridge, Bethany, dan Martha merupakan empat remaja dengan kepribadian serta latar belakang yang berbeda. Suatu hari, mereka menemukan sebuah permainan video bernama Jumanji dan secara tidak sengaja terseret masuk ke dalam dunia permainan tersebut. Di sana, mereka berubah menjadi karakter dengan penampilan dan kemampuan yang sangat berbeda dari kehidupan asli mereka." + "\n\n" + "\t\t\t\tUntuk dapat kembali ke dunia nyata, keempat remaja tersebut harus menyelesaikan misi berbahaya dan menghadapi berbagai tantangan di dalam permainan. Mereka harus belajar memanfaatkan kemampuan masing-masing, bekerja sama, serta mengatasi ketakutan yang selama ini dimiliki. Petualangan tersebut mengajarkan mereka tentang keberanian, persahabatan, dan pentingnya menerima diri sendiri.", R.drawable.jumanji3, "20 Dec 2017", false,
                "Matt Tolmach, William Teitler",
                "Jake Kasdan",
                "Chris McKenna, Erik Sommers, Scott Rosenberg, Jeff Pinkner",
                "Columbia Pictures, Matt Tolmach Productions, Radar Pictures, Seven Bucks Productions",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                9, "The Angry Birds Movie 2", "2D",
                "Now playing", "Animation, Comedy, Family",
                97, "SU",
                "\t\t\t\tSetelah perseteruan panjang antara burung dan babi, Red dan teman-temannya mulai menikmati kehidupan yang lebih damai di Bird Island. Namun, ketenangan tersebut terganggu ketika sebuah pulau misterius mengirimkan ancaman yang membahayakan kedua kelompok. Untuk menghadapi ancaman yang lebih besar, burung-burung dan babi-babi harus mengesampingkan permusuhan mereka." + "\n\n" + "\t\t\t\tRed, Chuck, Bomb, dan Silver bekerja sama dengan Leonard serta beberapa karakter lain dalam sebuah misi rahasia. Mereka harus menyusup ke wilayah musuh, menghadapi berbagai jebakan, dan menyelesaikan tugas yang membutuhkan kekompakan. Di tengah perbedaan sifat dan kebiasaan, mereka belajar bahwa kerja sama terkadang menjadi satu-satunya cara untuk melindungi tempat tinggal mereka.", R.drawable.burungmarah3, "14 Aug 2019", false,
                "John Cohen",
                "Thurop Van Orman",
                "Peter Ackerman",
                "Rovio Animation, Sony Pictures Animation",
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                10, "Avengers: Endgame", "2D",
                "Now playing", "Action, Sci-Fi, Adventure",
                181, "13+",
                "\t\t\t\tSetelah Thanos menghapus separuh kehidupan di alam semesta, para Avengers yang tersisa harus menjalani kehidupan dengan kehilangan besar. Dunia berubah drastis dan banyak orang masih berusaha menerima kenyataan tersebut. Ketika muncul sebuah peluang untuk membalikkan keadaan, para pahlawan kembali berkumpul dan merancang rencana berisiko demi memulihkan kehidupan yang telah hilang." + "\n\n" + "\t\t\t\tMisi tersebut membawa mereka menjelajahi berbagai peristiwa penting di masa lalu dan menguji kekuatan, kecerdikan, serta pengorbanan masing-masing anggota. Namun, upaya untuk mengubah keadaan tidak berjalan tanpa konsekuensi. Para Avengers harus menghadapi ancaman terbesar yang pernah mereka hadapi dan menentukan seberapa jauh mereka bersedia berkorban demi menyelamatkan alam semesta.", R.drawable.avengers_doomsday, "24 Apr 2019", false,
                "Kevin Feige",
                "Anthony Russo, Joe Russo",
                "Christopher Markus, Stephen McFeely",
                "Marvel Studios",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                11, "Spider-Man: No Way Home", "2D",
                "Now playing", "Action, Adventure, Sci-Fi",
                148, "13+",
                "\t\t\t\tKehidupan Peter Parker berubah setelah identitasnya sebagai Spider-Man diketahui oleh publik. Tekanan dari masyarakat dan dampaknya terhadap orang-orang terdekat membuat Peter meminta bantuan Doctor Strange untuk mengembalikan rahasia identitasnya. Sebuah mantra yang seharusnya mengubah ingatan orang-orang justru mengalami gangguan dan membuka jalan bagi ancaman dari berbagai realitas." + "\n\n" + "\t\t\t\tPeter kemudian berhadapan dengan sosok-sosok berbahaya yang memiliki hubungan dengan Spider-Man dari dunia lain. Ia harus memahami bahwa setiap tindakan memiliki konsekuensi, terutama ketika keselamatan orang-orang yang dicintainya dipertaruhkan. Dalam situasi yang semakin rumit, Peter dituntut mengambil keputusan sulit tentang tanggung jawab, pengorbanan, dan arti menjadi seorang pahlawan.", R.drawable.dunepart2, "15 Dec 2021", false,
                "Kevin Feige, Amy Pascal",
                "Jon Watts",
                "Chris McKenna, Erik Sommers",
                "Marvel Studios, Pascal Pictures",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                12, "Jurassic World Dominion", "2D, 4DX",
                "Now playing", "Action, Adventure, Sci-Fi",
                147, "13+",
                "\t\t\t\tBeberapa tahun setelah dinosaurus dilepaskan ke dunia, manusia harus beradaptasi dengan kehidupan bersama makhluk prasejarah yang kini tersebar di berbagai wilayah. Kehadiran dinosaurus menimbulkan tantangan baru bagi keseimbangan alam dan keselamatan manusia. Owen Grady dan Claire Dearing berusaha melindungi Maisie Lockwood, sementara berbagai pihak memiliki kepentingan berbeda terhadap masa depan makhluk-makhluk tersebut." + "\n\n" + "\t\t\t\tDi sisi lain, penelitian dan eksperimen yang dilakukan oleh sebuah perusahaan besar memunculkan ancaman yang lebih luas. Sejumlah tokoh dari generasi sebelumnya kembali terlibat untuk mengungkap kebenaran di balik kejadian tersebut. Mereka harus bekerja sama menghadapi situasi berbahaya yang mempertemukan manusia, dinosaurus, serta persoalan etika dalam pemanfaatan ilmu pengetahuan.", R.drawable.gladiator2, "10 Jun 2022", false,
                "Frank Marshall, Patrick Crowley",
                "Colin Trevorrow",
                "Emily Carmichael, Colin Trevorrow",
                "Amblin Entertainment",
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                13, "The Batman", "2D",
                "Now playing", "Action, Crime, Thriller",
                176, "13+",
                "\t\t\t\tGotham City berada dalam keadaan penuh ketakutan akibat serangkaian pembunuhan yang menargetkan tokoh-tokoh penting. Bruce Wayne, yang telah menjalani kehidupan sebagai Batman selama dua tahun, mulai menyelidiki kasus tersebut dan menemukan petunjuk yang mengarah pada jaringan korupsi di dalam kota. Setiap petunjuk membawa dirinya semakin dekat dengan sosok misterius yang dikenal sebagai Riddler." + "\n\n" + "\t\t\t\tDalam penyelidikannya, Batman bekerja sama dengan Letnan James Gordon dan bertemu Selina Kyle, seorang perempuan yang memiliki hubungan dengan dunia kriminal Gotham. Ia harus mengungkap rahasia yang melibatkan keluarga berpengaruh dan institusi kota. Semakin dalam penyelidikan berlangsung, semakin besar pula tantangan bagi Batman untuk membedakan keadilan dan balas dendam.", R.drawable.deadpoolwolfrine, "02 Mar 2022", false,
                "Dylan Clark",
                "Matt Reeves",
                "Matt Reeves, Peter Craig",
                "DC Films, 6th & Idaho Productions",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                14, "Puss in Boots: The Last Wish", "2D",
                "Now playing", "Animation, Adventure, Comedy",
                102, "SU",
                "\t\t\t\tPuss in Boots menyadari bahwa gaya hidupnya yang penuh petualangan telah membuatnya kehilangan sebagian besar dari sembilan nyawanya. Kini, ia hanya memiliki satu kesempatan tersisa dan harus menghadapi kenyataan bahwa dirinya tidak lagi bisa bertindak ceroboh seperti dahulu. Ketika mendengar tentang sebuah permohonan ajaib yang dapat mengabulkan satu keinginan, Puss memutuskan untuk mencari bintang tersebut." + "\n\n" + "\t\t\t\tDalam perjalanan, ia bertemu kembali dengan Kitty Softpaws dan berkenalan dengan seekor anjing bernama Perrito. Mereka harus bersaing dengan sejumlah pemburu keinginan yang memiliki tujuan masing-masing, termasuk sosok misterius yang mengincar Puss. Petualangan ini membuat Puss mempertanyakan arti keberanian, persahabatan, dan kesempatan kedua dalam hidupnya.", R.drawable.kungfu4, "21 Dec 2022", false,
                "Mark Swift",
                "Joel Crawford",
                "Joel Crawford, Januel Mercado, Paul Fisher",
                "DreamWorks Animation",
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                15, "A Quiet Place: Day One", "2D",
                "Now playing", "Horror, Thriller, Sci-Fi",
                99, "17+",
                "\t\t\t\tDi tengah kekacauan yang terjadi pada hari pertama invasi makhluk asing di Bumi, Samira sedang berada di New York bersama kucing kesayangannya, Frodo. Ketika makhluk-makhluk misterius yang memiliki pendengaran sangat tajam mulai menyerang manusia, kota yang ramai berubah menjadi tempat berbahaya. Samira harus mencari cara untuk bertahan hidup sambil menghadapi situasi yang semakin tidak terkendali." + "\n\n" + "\t\t\t\tDalam perjalanan melintasi kota, ia bertemu Eric, seorang pria yang juga berusaha menyelamatkan diri. Keduanya kemudian saling membantu untuk mencari tempat aman di tengah kehancuran. Ketika suara sekecil apa pun dapat menarik perhatian para makhluk tersebut, mereka harus berhati-hati dalam setiap langkah dan menemukan keberanian untuk bertahan di dunia yang berubah dalam waktu singkat.", R.drawable.agaklaen, "26 Jun 2024", false,
                "Michael Bay, Andrew Form, Brad Fuller, John Krasinski",
                "Michael Sarnoski",
                "Michael Sarnoski",
                "Platinum Dunes",
                "cinema_xxi_logo", "the_premiere_logo"
        ));
        return movies;
    }


    public static List<Movie> getComingSoon() {
        List<Movie> movies = new ArrayList<>();

        movies.add(createMovie(
                16, "Avengers: Doomsday", "2D",
                "Coming soon", "Action, Sci-Fi, Adventure",
                150, "13+",
                "\t\t\t\tDunia berada dalam ketegangan ketika Doctor Doom muncul sebagai ancaman besar yang berpotensi mengancam berbagai realitas. Para pahlawan dari kelompok dan dunia yang berbeda harus menghadapi situasi yang belum pernah mereka alami sebelumnya. Di tengah ketidakpastian, mereka mulai menyadari bahwa ancaman tersebut membutuhkan kerja sama dari banyak pihak dengan kemampuan dan latar belakang yang beragam." + "\n\n" + "\t\t\t\tKetika konflik semakin meluas, para pahlawan harus menentukan cara terbaik untuk melindungi dunia mereka dan menghadapi kekuatan Doctor Doom. Keputusan yang diambil tidak hanya menguji kekuatan mereka, tetapi juga kepercayaan, persatuan, dan kesediaan untuk berkorban. Kisah ini menjadi awal dari pertempuran besar yang dapat mengubah masa depan berbagai alam semesta.", R.drawable.avengers_doomsday, "18 Dec 2026", true,
                "Kevin Feige, Louis D'Esposito, Jonathan Schwartz",
                "Anthony Russo, Joe Russo",
                "Stephen McFeely",
                "Marvel Studios, AGBO",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                17, "Dune: Messiah", "2D",
                "Coming soon", "Sci-Fi, Adventure, Drama",
                155, "13+",
                "\t\t\t\tSetelah menjadi Kaisar, Paul Atreides harus menghadapi konsekuensi dari kekuasaan besar yang telah ia peroleh. Keputusan-keputusannya memengaruhi kehidupan masyarakat di Arrakis dan berbagai wilayah lain, sementara pengaruh politik serta keagamaan yang mengelilinginya semakin kuat. Di tengah situasi tersebut, Paul berusaha mempertahankan kendali atas kekaisaran sekaligus memahami dampak dari ramalan yang berkaitan dengan dirinya." + "\n\n" + "\t\t\t\tKonflik dengan berbagai kelompok yang menentang kekuasaannya semakin memperumit keadaan. Hubungan pribadi, kesetiaan, dan kepentingan politik saling bertabrakan ketika masa depan kekaisaran dipertaruhkan. Paul harus menghadapi pertanyaan tentang harga sebuah kekuasaan dan apakah ia masih dapat mengendalikan jalan hidup yang telah terbentuk di sekelilingnya.", R.drawable.dunepart2, "18 Dec 2026", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                18, "Jumanji 3", "2D, 4DX",
                "Coming soon", "Adventure, Action, Comedy",
                120, "13+",
                "\t\t\t\tPermainan Jumanji kembali menjadi pusat petualangan ketika sekelompok pemain menemukan bahwa dunia permainan tersebut belum selesai menghadirkan kejutan. Spencer, Martha, Fridge, dan Bethany kembali terhubung dengan permainan yang membawa mereka ke lingkungan berbahaya. Kali ini, mereka harus menghadapi perubahan mekanisme permainan dan tantangan yang membuat perjalanan menjadi semakin tidak terduga." + "\n\n" + "\t\t\t\tDengan bantuan karakter-karakter yang mereka temui, para pemain harus menjelajahi wilayah baru, menghadapi rintangan, dan mencari jalan untuk menyelesaikan misi. Setiap anggota kelompok memiliki kemampuan serta kelemahan masing-masing, sehingga kerja sama menjadi hal yang sangat penting. Petualangan ini kembali menguji keberanian mereka dalam menghadapi bahaya sekaligus memperkuat persahabatan.", R.drawable.jumanji3, "11 Dec 2026", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                19, "Angry Birds 3", "2D",
                "Coming soon", "Animation, Family, Comedy",
                96, "SU",
                "\t\t\t\tKehidupan di Bird Island dan Pig Island kembali berubah ketika Red, Chuck, Bomb, dan teman-temannya menghadapi ancaman baru. Setelah berbagai kejadian sebelumnya, mereka harus bekerja sama untuk menjaga keamanan tempat tinggal mereka. Namun, situasi kali ini menghadirkan tantangan yang tidak hanya menguji kemampuan bertarung, tetapi juga hubungan di antara para karakter." + "\n\n" + "\t\t\t\tDengan bantuan sekutu lama dan teman-teman baru, mereka berusaha mengungkap sumber masalah yang mengancam kehidupan di pulau tersebut. Berbagai kesalahpahaman dan perbedaan pendapat membuat perjalanan mereka penuh kejadian lucu sekaligus menegangkan. Mereka harus belajar saling percaya dan menemukan cara untuk menghadapi ancaman bersama.", R.drawable.burungmarah3, "23 Dec 2026", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                20, "Shrek 5", "2D",
                "Coming soon", "Animation, Comedy, Fantasy",
                100, "SU",
                "\t\t\t\tShrek dan Fiona telah membangun kehidupan keluarga di Far Far Away bersama anak-anak mereka. Meskipun menikmati kehidupan sebagai seorang ayah, Shrek mulai merindukan kebebasan dan petualangan yang dahulu menjadi bagian dari kehidupannya. Rutinitas sehari-hari membuatnya mempertanyakan apakah dirinya masih dapat menemukan kembali sisi dirinya yang dulu." + "\n\n" + "\t\t\t\tKetika sebuah kesempatan tak terduga muncul, Shrek kembali terlibat dalam petualangan yang membawanya berhadapan dengan berbagai karakter dan situasi baru. Ia harus memahami konsekuensi dari keinginannya serta menyadari betapa pentingnya keluarga dan kehidupan yang telah dibangunnya. Perjalanan tersebut menguji cara pandangnya tentang kebahagiaan, tanggung jawab, dan penerimaan diri.", R.drawable.kungfu4, "23 Dec 2026", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                21, "Sonic the Hedgehog 4", "2D, 4DX",
                "Coming soon", "Action, Adventure, Family",
                110, "SU",
                "\t\t\t\tSonic kembali menjalani kehidupan bersama Tails dan Knuckles setelah berbagai ancaman yang pernah mereka hadapi. Namun, kedamaian mereka tidak berlangsung lama ketika muncul kekuatan baru yang berpotensi membahayakan dunia. Sonic harus menggunakan kecepatan dan kemampuannya untuk memahami ancaman tersebut, sementara teman-temannya berusaha mencari cara agar situasi tidak semakin memburuk." + "\n\n" + "\t\t\t\tDalam petualangan baru ini, mereka menghadapi lawan dan tantangan yang menguji kekompakan tim. Sonic juga harus belajar bahwa mengandalkan kecepatan saja tidak selalu cukup untuk menyelesaikan masalah. Kepercayaan, kerja sama, dan keberanian mengambil keputusan menjadi kunci ketika mereka berusaha melindungi orang-orang yang mereka sayangi.", R.drawable.kungfu4, "19 Mar 2027", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                22, "Frozen 3", "2D",
                "Coming soon", "Animation, Fantasy, Musical",
                110, "SU",
                "\t\t\t\tAnna dan Elsa kembali menjalani kehidupan di Arendelle setelah berbagai peristiwa yang mengubah kerajaan mereka. Namun, sebuah panggilan misterius membawa keduanya pada petualangan baru untuk mencari jawaban tentang masa lalu dan kekuatan yang memengaruhi keluarga mereka. Bersama Kristoff, Olaf, dan Sven, mereka meninggalkan kenyamanan kerajaan untuk menjelajahi wilayah yang belum dikenal." + "\n\n" + "\t\t\t\tPerjalanan tersebut menghadirkan berbagai rahasia dan tantangan yang menguji hubungan antara kedua saudari. Anna dan Elsa harus menghadapi ketidakpastian serta memahami lebih jauh asal-usul kekuatan yang dimiliki Elsa. Di tengah perjalanan, mereka belajar bahwa keberanian, kepercayaan, dan ikatan keluarga dapat menjadi kekuatan penting untuk menghadapi masa depan.", R.drawable.insideout2, "24 Nov 2027", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                23, "The Batman: Part II", "2D",
                "Coming soon", "Action, Crime, Thriller",
                150, "13+",
                "\t\t\t\tBruce Wayne kembali menjalani perannya sebagai Batman ketika Gotham City menghadapi ancaman kriminal yang semakin kompleks. Setelah berbagai peristiwa yang mengguncang kota, ia berusaha mengungkap jaringan kejahatan yang melibatkan sejumlah tokoh berpengaruh. Penyelidikan tersebut membawanya pada petunjuk-petunjuk baru yang menunjukkan bahwa ancaman terhadap Gotham jauh lebih besar daripada yang terlihat." + "\n\n" + "\t\t\t\tDi tengah tekanan untuk melindungi warga, Bruce harus menghadapi sisi gelap kota sekaligus persoalan yang belum selesai dari masa lalunya. Ia perlu menentukan siapa yang dapat dipercaya dan bagaimana mempertahankan prinsipnya ketika keadilan terasa semakin sulit dicapai. Perjalanan ini kembali menguji batas antara identitas Bruce Wayne dan sosok Batman.", R.drawable.gladiator2, "01 Oct 2027", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                24, "Spider-Man: Beyond the Spider-Verse", "2D",
                "Coming soon", "Animation, Action, Sci-Fi",
                120, "13+",
                "\t\t\t\tMiles Morales masih berusaha memahami tanggung jawabnya sebagai Spider-Man setelah berbagai kejadian yang membawanya melintasi dunia-dunia paralel. Hubungannya dengan para Spider-People dari berbagai realitas membuka pemahaman baru tentang luasnya multiverse. Namun, perbedaan pandangan mengenai cara menjaga keseimbangan antarrealitas membuat Miles berada dalam situasi yang semakin rumit." + "\n\n" + "\t\t\t\tKetika sebuah konflik besar mengancam masa depan orang-orang yang ia sayangi, Miles harus menentukan jalan yang menurutnya benar. Ia menghadapi pilihan sulit antara mengikuti aturan yang ditetapkan kelompok Spider-People atau memperjuangkan keyakinannya sendiri. Perjalanan ini menguji keberanian, identitas, dan pemahaman Miles tentang arti menjadi pahlawan.", R.drawable.dunepart2, "18 Jun 2027", true,
                "Phil Lord, Christopher Miller, Amy Pascal, Avi Arad, Jinko Gotoh",
                "Bob Persichetti, Justin K. Thompson",
                "Phil Lord, Christopher Miller, David Callaham",
                "Sony Pictures Animation, Columbia Pictures, Lord Miller",
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                25, "The Lord of the Rings: The Hunt for Gollum", "2D",
                "Coming soon", "Fantasy, Adventure, Drama",
                140, "13+",
                "\t\t\t\tBertahun-tahun sebelum peristiwa utama The Lord of the Rings, sebuah misi penting dilakukan untuk melacak keberadaan Gollum dan mencari tahu informasi yang ia ketahui tentang cincin misterius. Sosok Gollum menyimpan rahasia yang dapat memengaruhi masa depan Middle-earth, sehingga keberadaannya menjadi perhatian bagi pihak-pihak yang memahami bahaya kekuatan cincin tersebut." + "\n\n" + "\t\t\t\tDalam perjalanan pencarian, para tokoh harus menelusuri wilayah berbahaya dan menghadapi ancaman yang mengintai di sepanjang jalan. Jejak Gollum membawa mereka pada rangkaian peristiwa yang berkaitan dengan masa lalu serta kekuatan gelap yang mulai bergerak. Misi tersebut menjadi perlombaan melawan waktu untuk memperoleh informasi penting sebelum jatuh ke tangan yang salah.", R.drawable.mufasa, "17 Dec 2027", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                26, "The Super Mario Galaxy Movie", "2D",
                "Coming soon", "Animation, Adventure, Comedy",
                100, "SU",
                "\t\t\t\tMario dan teman-temannya kembali menghadapi petualangan baru yang membawa mereka melampaui dunia yang selama ini dikenal. Sebuah kejadian tak terduga membuka jalan menuju wilayah antariksa yang dipenuhi planet unik, lingkungan asing, dan tantangan baru. Mario harus menjelajahi tempat-tempat tersebut sambil berusaha memahami ancaman yang dapat mengganggu keseimbangan dunia." + "\n\n" + "\t\t\t\tDalam perjalanannya, ia bertemu sekutu dan menghadapi berbagai rintangan yang membutuhkan keberanian serta kecerdikan. Setiap tempat menghadirkan pengalaman berbeda, mulai dari tantangan gravitasi hingga musuh dengan kemampuan yang tidak biasa. Bersama teman-temannya, Mario berusaha menyelesaikan misi dan melindungi orang-orang yang penting baginya.", R.drawable.kungfu4, "03 Apr 2026", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                27, "Mortal Kombat 2", "2D",
                "Coming soon", "Action, Fantasy, Martial Arts",
                115, "17+",
                "\t\t\t\tAncaman dari Outworld semakin dekat ketika para petarung Earthrealm bersiap menghadapi konflik yang dapat menentukan nasib dunia mereka. Setelah peristiwa sebelumnya, para pejuang harus memperkuat kemampuan dan menyatukan kekuatan untuk menghadapi lawan-lawan yang jauh lebih berbahaya. Pertarungan tidak hanya menuntut kekuatan fisik, tetapi juga keberanian dan tekad untuk mempertahankan kehidupan di Earthrealm." + "\n\n" + "\t\t\t\tDi tengah persiapan tersebut, muncul berbagai tantangan yang menguji kesetiaan dan kemampuan setiap petarung. Mereka harus menghadapi musuh kuat, memahami strategi lawan, dan menentukan siapa yang dapat dipercaya. Dengan taruhan yang semakin besar, perjuangan mempertahankan Earthrealm menjadi pertarungan yang menuntut pengorbanan dari semua pihak.", R.drawable.deadpoolwolfrine, "08 May 2026", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                28, "Toy Story 5", "2D",
                "Coming soon", "Animation, Comedy, Family",
                105, "SU",
                "\t\t\t\tWoody, Buzz Lightyear, dan teman-teman mainan lainnya harus menghadapi perubahan ketika teknologi semakin memengaruhi kehidupan anak-anak. Kehadiran perangkat dan hiburan digital mengubah cara anak-anak bermain, sehingga para mainan mulai mempertanyakan peran mereka dalam kehidupan pemiliknya. Situasi tersebut membawa mereka pada pengalaman baru yang tidak selalu mudah dipahami." + "\n\n" + "\t\t\t\tDi tengah perubahan itu, Woody dan Buzz berusaha menemukan cara untuk tetap berarti bagi anak-anak sekaligus menjaga persahabatan di antara kelompok mainan. Mereka menghadapi tantangan yang menguji kesetiaan, tujuan, dan pemahaman tentang arti menjadi sebuah mainan. Petualangan ini mengangkat pertanyaan tentang bagaimana persahabatan dapat bertahan ketika dunia di sekitar terus berubah.", R.drawable.insideout2, "19 Jun 2026", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo"
        ));

        movies.add(createMovie(
                29, "The Odyssey", "2D",
                "Coming soon", "Adventure, Drama, Fantasy",
                150, "13+",
                "\t\t\t\tSetelah perang Troya berakhir, Odysseus memulai perjalanan panjang untuk kembali ke Ithaca dan berkumpul dengan keluarganya. Namun, perjalanan pulang yang seharusnya menjadi akhir dari peperangan justru berubah menjadi petualangan penuh bahaya. Ia dan para awak kapalnya harus menghadapi lautan luas, wilayah asing, serta makhluk-makhluk dari mitologi yang menguji kemampuan dan keberanian mereka." + "\n\n" + "\t\t\t\tDalam perjalanan tersebut, Odysseus menghadapi godaan, kehilangan, dan berbagai keputusan sulit yang mengancam keselamatan kelompoknya. Sementara itu, kerinduan terhadap rumah dan keluarganya menjadi alasan untuk terus bertahan. Perjalanan ini menguji kecerdikan serta keteguhan Odysseus dalam menghadapi kekuatan yang jauh melampaui kemampuan manusia.",R.drawable.gladiator2, "17 Jul 2026", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo", "the_premiere_logo"
        ));

        movies.add(createMovie(
                30, "Moana 2", "2D",
                "Coming soon", "Animation, Adventure, Musical",
                100, "SU",
                "\t\t\t\tMoana kembali menerima panggilan dari leluhurnya setelah menemukan petunjuk tentang keberadaan komunitas manusia yang tersebar di lautan luas. Bersama Maui dan rekan-rekan baru, ia memulai perjalanan melintasi wilayah samudra yang belum pernah dijelajahi. Misi tersebut membawanya menghadapi tantangan alam, kekuatan misterius, serta rahasia yang berkaitan dengan hubungan antarpulau." + "\n\n" + "\t\t\t\tDalam perjalanan itu, Moana harus mengandalkan keberanian dan pengetahuannya sebagai pelaut untuk menyatukan kembali masyarakat yang terpisah. Ia juga belajar bekerja sama dengan anggota kru yang memiliki kemampuan dan kepribadian berbeda. Dengan tekad untuk menjawab panggilan leluhur, Moana berusaha membuka jalan menuju masa depan baru bagi bangsanya.", R.drawable.mufasa, "27 Nov 2024", true,
                "-",
                "-",
                "-",
                "-",
                "cinema_xxi_logo"
        ));

        return movies;
    }

}