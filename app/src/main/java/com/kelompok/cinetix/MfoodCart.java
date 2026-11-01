package com.kelompok.cinetix;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Keranjang m.food (singleton), sehingga isi keranjang tetap ada
 * walaupun pengguna pindah halaman lalu kembali lagi.
 * Satu keranjang hanya untuk satu bioskop, seperti aplikasi asli.
 */
public final class MfoodCart {

    private static MfoodCart instance;

    private int cinemaId = -1;
    private String cinemaName = "";
    /** key = id menu, value = jumlah. LinkedHashMap agar urutan sesuai urutan ditambahkan. */
    private final Map<Integer, Integer> quantities = new LinkedHashMap<>();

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
            cleared = !quantities.isEmpty();
            quantities.clear();
            cinemaId = id;
        }
        cinemaName = name;
        return cleared;
    }

    public int getCinemaId() { return cinemaId; }
    public String getCinemaName() { return cinemaName; }

    public int getQuantity(int itemId) {
        Integer qty = quantities.get(itemId);
        return qty == null ? 0 : qty;
    }

    public void add(int itemId) {
        quantities.put(itemId, getQuantity(itemId) + 1);
    }

    /** Kurangi 1. Jika menjadi 0, menu dihapus dari keranjang. */
    public void remove(int itemId) {
        int qty = getQuantity(itemId) - 1;
        if (qty <= 0) {
            quantities.remove(itemId);
        } else {
            quantities.put(itemId, qty);
        }
    }

    public boolean isEmpty() {
        return quantities.isEmpty();
    }

    /** Total jumlah item (misal 2 Paket Segar + 1 Hotdog = 3). */
    public int getTotalItems() {
        int total = 0;
        for (int qty : quantities.values()) {
            total += qty;
        }
        return total;
    }

    public int getTotalPrice() {
        int total = 0;
        for (Map.Entry<Integer, Integer> entry : quantities.entrySet()) {
            MfoodMenuItem item = MfoodMenuData.findById(entry.getKey());
            if (item != null) {
                total += item.getPrice() * entry.getValue();
            }
        }
        return total;
    }

    public Map<Integer, Integer> getQuantities() {
        return quantities;
    }

    public void clear() {
        quantities.clear();
    }
}
