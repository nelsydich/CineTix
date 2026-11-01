package com.kelompok.cinetix;

/** Satu pilihan di detail menu, misalnya "Sprite (L)" (Free) atau "Lemon Tea (L)" (+Rp15.000). */
public class MfoodOption {

    private final String name;
    private final int extraPrice;

    public MfoodOption(String name, int extraPrice) {
        this.name = name;
        this.extraPrice = extraPrice;
    }

    public String getName() { return name; }
    public int getExtraPrice() { return extraPrice; }

    /** Teks harga di kanan: "Free" atau "+Rp15.000". */
    public String getPriceLabel() {
        return extraPrice == 0 ? "Free" : "+" + MfoodUi.rupiah(extraPrice);
    }
}
