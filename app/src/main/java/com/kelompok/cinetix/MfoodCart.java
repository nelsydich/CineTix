package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Keranjang m.food (singleton), sehingga isi keranjang tetap ada
 * walaupun pengguna pindah halaman lalu kembali lagi.
 * Satu keranjang hanya untuk satu bioskop, seperti aplikasi asli.
 * Setiap menu punya satu baris (MfoodCartLine) berisi pilihan, catatan, dan jumlah.
 */
public final class MfoodCart {

    private static MfoodCart instance;

    private int cinemaId = -1;
    private String cinemaName = "";
    /** key = id menu. LinkedHashMap agar urutan sesuai urutan ditambahkan. */
    private final Map<Integer, MfoodCartLine> lines = new LinkedHashMap<>();

    private MfoodCart() { }

    public static synchronized MfoodCart get() {
        if (instance == null) {
            instance = new MfoodCart();
        }
        return instance;
    }

    /**
     * Menandai bioskop yang sedang dibuka.
     * @return true jika keranjang dikosongkan karena sebelumnya berisi pesanan dari bioskop lain.
     */
    public boolean setCinema(int id, String name) {
        boolean cleared = false;
        if (id != cinemaId) {
            cleared = !lines.isEmpty();
            lines.clear();
            cinemaId = id;
        }
        cinemaName = name;
        return cleared;
    }

    public int getCinemaId() { return cinemaId; }
    public String getCinemaName() { return cinemaName; }

    // ---------- Jam pengambilan (diisi dari bottom sheet "Choose a pick up time for today") ----------

    private String pickupTime = "";
    private boolean pickupNow = false;

    public void setPickup(String time, boolean now) {
        pickupTime = time;
        pickupNow = now;
    }

    public String getPickupTime() { return pickupTime; }
    public boolean isPickupNow() { return pickupNow; }

    // ---------- Metode pembayaran (diisi dari bottom sheet "Select payment method") ----------

    private String paymentName = "";
    private int paymentLogoRes = 0;

    public void setPayment(String name, int logoRes) {
        paymentName = name;
        paymentLogoRes = logoRes;
    }

    public String getPaymentName() { return paymentName; }
    public int getPaymentLogoRes() { return paymentLogoRes; }
    public boolean hasPayment() { return paymentLogoRes != 0; }

    /** Simpan (atau ganti, jika Edit) satu baris dari bottom sheet detail menu. */
    public void putLine(MfoodCartLine line) {
        lines.put(line.getItemId(), line);
    }

    public MfoodCartLine getLine(int itemId) {
        return lines.get(itemId);
    }

    public List<MfoodCartLine> getLines() {
        return new ArrayList<>(lines.values());
    }

    public int getQuantity(int itemId) {
        MfoodCartLine line = lines.get(itemId);
        return line == null ? 0 : line.getQuantity();
    }

    /** Tambah 1 (tombol +). Hanya berlaku untuk menu yang sudah ada di keranjang. */
    public void increase(int itemId) {
        MfoodCartLine line = lines.get(itemId);
        if (line != null) {
            line.setQuantity(line.getQuantity() + 1);
        }
    }

    /** Kurangi 1 (tombol -). Jika menjadi 0, menu dihapus dari keranjang. */
    public void decrease(int itemId) {
        MfoodCartLine line = lines.get(itemId);
        if (line == null) return;
        if (line.getQuantity() <= 1) {
            lines.remove(itemId);
        } else {
            line.setQuantity(line.getQuantity() - 1);
        }
    }

    public boolean isEmpty() {
        return lines.isEmpty();
    }

    /** Total jumlah item (misal 2 Paket Segar + 1 Hotdog = 3). */
    public int getTotalItems() {
        int total = 0;
        for (MfoodCartLine line : lines.values()) {
            total += line.getQuantity();
        }
        return total;
    }

    public int getTotalPrice() {
        int total = 0;
        for (MfoodCartLine line : lines.values()) {
            total += line.getLineTotal();
        }
        return total;
    }

    /** Kosongkan keranjang setelah pesanan selesai dibayar. */
    public void clear() {
        lines.clear();
        pickupTime = "";
        pickupNow = false;
        paymentName = "";
        paymentLogoRes = 0;
    }
}
