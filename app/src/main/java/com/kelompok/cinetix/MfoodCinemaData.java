package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Data dummy XXI Café per kota.
 * Data CITRA XXI mengikuti aplikasi asli; alamat dan telepon bioskop lain hanya CONTOH.
 */
public final class MfoodCinemaData {

    public static final String[] CITIES = {"JAKARTA", "BOGOR", "DEPOK", "TANGERANG", "BEKASI"};

    private static final String SAMPLE_PHONE = "(021) 000 0000";

    private static final List<MfoodCinema> ALL = Arrays.asList(
            // Jakarta (urutan jarak mengikuti screenshot aplikasi asli)
            new MfoodCinema(1, "CITRA XXI", "JAKARTA", 1.05, "MALL CIPUTRA Lantai 5",
                    "Jl. Arteri S. Parman - Grogol\nJakarta Barat", "(021) 560 0404", "11:30 - 21:00"),
            new MfoodCinema(2, "SEASONS CITY XXI", "JAKARTA", 2.1, "SEASONS CITY Lantai 3",
                    "Alamat contoh\nJakarta Barat", SAMPLE_PHONE, "12:00 - 21:00"),
            new MfoodCinema(3, "TAMAN ANGGREK XXI", "JAKARTA", 2.31, "MAL TAMAN ANGGREK Lantai 4",
                    "Alamat contoh\nJakarta Barat", SAMPLE_PHONE, "10:00 - 22:00"),
            new MfoodCinema(4, "EMPORIUM PLUIT XXI", "JAKARTA", 3.98, "EMPORIUM PLUIT MALL Lantai 5",
                    "Alamat contoh\nJakarta Utara", SAMPLE_PHONE, "11:30 - 21:00"),
            new MfoodCinema(5, "GRAND PARAGON XXI", "JAKARTA", 4.18, "GRAND PARAGON MALL Lantai 3",
                    "Alamat contoh\nJakarta Barat", SAMPLE_PHONE, "12:00 - 21:00"),
            new MfoodCinema(6, "LIPPO MALL PURI XXI", "JAKARTA", 5.31, "LIPPO MALL PURI Lantai 3",
                    "Alamat contoh\nJakarta Barat", SAMPLE_PHONE, "10:00 - 22:00"),
            new MfoodCinema(7, "DJAKARTA XXI", "JAKARTA", 5.64, "DJAKARTA THEATER Lantai 1",
                    "Jl. M.H. Thamrin\nJakarta Pusat", SAMPLE_PHONE, "12:00 - 21:00"),
            new MfoodCinema(8, "CIPLAZ CENGKARENG XXI", "JAKARTA", 5.72, "CIPLAZ CENGKARENG Lantai 3",
                    "Alamat contoh\nJakarta Barat", SAMPLE_PHONE, "11:30 - 21:00"),
            new MfoodCinema(9, "PLAZA SENAYAN XXI", "JAKARTA", 7.4, "PLAZA SENAYAN Lantai 5",
                    "Alamat contoh\nJakarta Pusat", SAMPLE_PHONE, "10:00 - 22:00"),
            new MfoodCinema(10, "KOTA KASABLANKA XXI", "JAKARTA", 9.85, "KOTA KASABLANKA Lantai 2",
                    "Alamat contoh\nJakarta Selatan", SAMPLE_PHONE, "10:00 - 22:00"),

            // Kota lain
            new MfoodCinema(11, "BOTANI XXI", "BOGOR", 1.6, "BOTANI SQUARE Lantai 2",
                    "Alamat contoh\nBogor", SAMPLE_PHONE, "11:30 - 21:00"),
            new MfoodCinema(12, "CIBINONG CITY XXI", "BOGOR", 8.2, "CIBINONG CITY MALL Lantai 3",
                    "Alamat contoh\nBogor", SAMPLE_PHONE, "12:00 - 21:00"),
            new MfoodCinema(13, "MARGO CITY XXI", "DEPOK", 2.45, "MARGO CITY Lantai 3",
                    "Alamat contoh\nDepok", SAMPLE_PHONE, "10:00 - 22:00"),
            new MfoodCinema(14, "DEPOK TOWN SQUARE XXI", "DEPOK", 3.1, "DETOS Lantai 3",
                    "Alamat contoh\nDepok", SAMPLE_PHONE, "11:30 - 21:00"),
            new MfoodCinema(15, "SUMMARECON MAL SERPONG XXI", "TANGERANG", 3.7, "SUMMARECON MAL SERPONG Lantai 2",
                    "Alamat contoh\nTangerang", SAMPLE_PHONE, "10:00 - 22:00"),
            new MfoodCinema(16, "BREEZE XXI", "TANGERANG", 6.25, "THE BREEZE BSD Lantai 1",
                    "Alamat contoh\nTangerang Selatan", SAMPLE_PHONE, "12:00 - 21:00"),
            new MfoodCinema(17, "SUMMARECON BEKASI XXI", "BEKASI", 2.9, "SUMMARECON MAL BEKASI Lantai 3",
                    "Alamat contoh\nBekasi", SAMPLE_PHONE, "10:00 - 22:00"),
            new MfoodCinema(18, "MEGA BEKASI XXI", "BEKASI", 4.05, "MEGA BEKASI HYPERMALL Lantai 2",
                    "Alamat contoh\nBekasi", SAMPLE_PHONE, "11:30 - 21:00")
    );

    private MfoodCinemaData() { }

    /** Daftar bioskop di satu kota, diurutkan dari yang paling dekat. */
    public static List<MfoodCinema> getByCity(String city) {
        List<MfoodCinema> result = new ArrayList<>();
        for (MfoodCinema cinema : ALL) {
            if (cinema.getCity().equalsIgnoreCase(city)) {
                result.add(cinema);
            }
        }
        Collections.sort(result, new Comparator<MfoodCinema>() {
            @Override
            public int compare(MfoodCinema a, MfoodCinema b) {
                return Double.compare(a.getDistanceKm(), b.getDistanceKm());
            }
        });
        return result;
    }

    public static MfoodCinema findById(int id) {
        for (MfoodCinema cinema : ALL) {
            if (cinema.getId() == id) {
                return cinema;
            }
        }
        return null;
    }
}
