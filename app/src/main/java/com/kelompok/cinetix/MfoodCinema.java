package com.kelompok.cinetix;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Data satu XXI Café (bioskop) untuk fitur m.food.
 * Sengaja dipisah dari Cinema.java milik halaman Cinema agar tidak saling mengganggu.
 */
public class MfoodCinema {

    private final int id;
    private final String name;
    private final String city;
    private final double distanceKm;
    private final String mall;
    private final String address;
    private final String phone;
    private final String hours;

    public MfoodCinema(int id, String name, String city, double distanceKm,
                       String mall, String address, String phone, String hours) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.distanceKm = distanceKm;
        this.mall = mall;
        this.address = address;
        this.phone = phone;
        this.hours = hours;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public double getDistanceKm() { return distanceKm; }
    public String getMall() { return mall; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getHours() { return hours; }

    /** Contoh: 2.10 -> "2.1 km", 1.05 -> "1.05 km" (nol di belakang dibuang, seperti aplikasi asli). */
    public String getDistanceText() {
        DecimalFormat format = new DecimalFormat("0.##", DecimalFormatSymbols.getInstance(Locale.US));
        return format.format(distanceKm) + " km";
    }
}
