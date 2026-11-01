package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Data dummy menu XXI Café.
 * Nama dan harga menu Combo mengikuti screenshot aplikasi asli; menu lain contoh.
 * Gambar: ganti file food_*.png di res/drawable dengan foto asli jika ada (nama file tetap).
 */
public final class MfoodMenuData {

    public static final String[] CATEGORIES = {
            "Combo", "Popcorn", "Fritters", "Light Meal", "Bakery & Pastry", "Drinks"
    };

    private static final List<MfoodMenuItem> ALL = Arrays.asList(
            // Combo
            new MfoodMenuItem(1, "Paket Segar", "Combo",
                    "1 Popcorn Salt (S) + 1 Mineral Water 600 ml", 48000, R.drawable.food_combo),
            new MfoodMenuItem(2, "Paket 121,000", "Combo",
                    "1 Popcorn Mix (M) + 2 Soft Drinks (L) / XXI Java Tea Special (L)", 121000, R.drawable.food_combo),
            new MfoodMenuItem(3, "Combo A Special", "Combo",
                    "1 Popcorn Salt Small + 1 Soft Drink/XXI Java Tea Small + 1 Extra Lychee Jelly", 50000, R.drawable.food_combo),
            new MfoodMenuItem(4, "Combo A", "Combo",
                    "Popcorn Small Salt + XXI Java Tea/Soft Drink Small", 45000, R.drawable.food_combo),
            new MfoodMenuItem(5, "Popcorn Tower Combo", "Combo",
                    "1 Popcorn Tower Salt/Sweet Glaze/Mix/Cornell + 2 Soft Drink Large", 200000, R.drawable.food_combo),

            // Popcorn
            new MfoodMenuItem(6, "Popcorn Salt (S)", "Popcorn",
                    "Popcorn asin klasik ukuran kecil", 30000, R.drawable.food_popcorn),
            new MfoodMenuItem(7, "Popcorn Caramel (M)", "Popcorn",
                    "Popcorn karamel manis ukuran sedang", 50000, R.drawable.food_popcorn),
            new MfoodMenuItem(8, "Popcorn Mix (L)", "Popcorn",
                    "Setengah asin, setengah karamel, ukuran besar", 65000, R.drawable.food_popcorn),

            // Fritters
            new MfoodMenuItem(9, "French Fries", "Fritters",
                    "Kentang goreng renyah dengan saus sambal", 35000, R.drawable.food_fritters),
            new MfoodMenuItem(10, "Chicken Pops", "Fritters",
                    "Potongan ayam goreng tepung dengan saus BBQ", 40000, R.drawable.food_fritters),

            // Light Meal
            new MfoodMenuItem(11, "Hotdog", "Light Meal",
                    "Roti lembut dengan sosis sapi, mustard dan saus tomat", 40000, R.drawable.food_light_meal),
            new MfoodMenuItem(12, "Chicken Rice Bowl", "Light Meal",
                    "Nasi dengan ayam teriyaki dan sayuran", 55000, R.drawable.food_light_meal),

            // Bakery & Pastry
            new MfoodMenuItem(13, "Butter Croissant", "Bakery & Pastry",
                    "Croissant mentega yang renyah", 30000, R.drawable.food_bakery),
            new MfoodMenuItem(14, "Chocolate Donut", "Bakery & Pastry",
                    "Donat lembut dengan topping cokelat", 22000, R.drawable.food_bakery),

            // Drinks
            new MfoodMenuItem(15, "Mineral Water 600 ml", "Drinks",
                    "Air mineral dingin", 15000, R.drawable.food_drinks),
            new MfoodMenuItem(16, "Soft Drink (L)", "Drinks",
                    "Pilihan Coca-Cola, Fanta, atau Sprite ukuran besar", 30000, R.drawable.food_drinks),
            new MfoodMenuItem(17, "XXI Java Tea (L)", "Drinks",
                    "Teh melati khas XXI ukuran besar", 32000, R.drawable.food_drinks)
    );

    private MfoodMenuData() { }

    // ---------- Pilihan di detail menu ----------

    private static final int EXTRA_DRINK = 15000;

    private static MfoodOption free(String name) {
        return new MfoodOption(name, 0);
    }

    private static MfoodOption extra(String name, int price) {
        return new MfoodOption(name, price);
    }

    /**
     * Kelompok pilihan untuk satu menu. Menu tanpa pilihan mengembalikan list kosong
     * (bottom sheet tetap terbuka untuk catatan dan jumlah, seperti aplikasi asli).
     * Pilihan "Popcorn Tower Combo" mengikuti aplikasi asli; menu lain contoh.
     */
    public static List<MfoodOptionGroup> getOptionGroups(int itemId) {
        List<MfoodOptionGroup> groups = new ArrayList<>();
        switch (itemId) {
            case 5: // Popcorn Tower Combo (2 minuman + 1 popcorn)
                groups.add(MfoodOptionGroup.single("Pilihan Minuman",
                        free("Sprite (L)"), free("Fanta (L)"), free("Coca-Cola (L)"), free("Lemon Tea (L)")));
                groups.add(MfoodOptionGroup.multiple("Pilihan Minuman (Tambah 15.000)",
                        extra("Lemon Tea (L)", EXTRA_DRINK), extra("Coca-Cola (L)", EXTRA_DRINK),
                        extra("Fanta (L)", EXTRA_DRINK), extra("Sprite (L)", EXTRA_DRINK)));
                groups.add(MfoodOptionGroup.single("Pilihan Minuman",
                        free("Fanta (L)"), free("Coca-Cola (L)"), free("Sprite (L)"), free("Lemon Tea (L)")));
                groups.add(MfoodOptionGroup.multiple("Pilihan Minuman (Tambah 15.000)",
                        extra("Fanta (L)", EXTRA_DRINK), extra("Coca-Cola (L)", EXTRA_DRINK),
                        extra("Sprite (L)", EXTRA_DRINK), extra("Lemon Tea (L)", EXTRA_DRINK)));
                groups.add(MfoodOptionGroup.single("Pilihan Popcorn",
                        free("Popcorn Salt Tower"),
                        extra("Popcorn Mix Tower (add change)", 50000),
                        extra("Popcorn Cornell Tower (add change)", 150000),
                        extra("Popcorn Sweet Glaze Tower (add change)", 50000)));
                break;

            case 2: // Paket 121,000 (2 minuman)
                groups.add(MfoodOptionGroup.single("Pilihan Minuman",
                        free("Coca-Cola (L)"), free("Fanta (L)"), free("Sprite (L)"),
                        free("XXI Java Tea Special (L)")));
                groups.add(MfoodOptionGroup.single("Pilihan Minuman",
                        free("Coca-Cola (L)"), free("Fanta (L)"), free("Sprite (L)"),
                        free("XXI Java Tea Special (L)")));
                break;

            case 3: // Combo A Special
            case 4: // Combo A
                groups.add(MfoodOptionGroup.single("Pilihan Minuman",
                        free("Coca-Cola (S)"), free("Fanta (S)"), free("Sprite (S)"),
                        free("XXI Java Tea (S)")));
                break;

            case 7: // Popcorn Caramel (M)
            case 8: // Popcorn Mix (L)
                groups.add(MfoodOptionGroup.multiple("Tambahan",
                        extra("Extra Caramel Sauce", 5000)));
                break;

            case 9: // French Fries
            case 10: // Chicken Pops
                groups.add(MfoodOptionGroup.single("Pilihan Saus",
                        free("Saus Sambal"), free("Saus Tomat"), extra("Saus Keju", 5000)));
                break;

            case 16: // Soft Drink (L)
                groups.add(MfoodOptionGroup.single("Pilihan Minuman",
                        free("Coca-Cola (L)"), free("Fanta (L)"), free("Sprite (L)")));
                groups.add(MfoodOptionGroup.multiple("Tambahan",
                        extra("Extra Lychee Jelly", 8000)));
                break;

            default:
                // Tidak ada pilihan
                break;
        }
        return groups;
    }

    public static List<MfoodMenuItem> getByCategory(String category) {
        List<MfoodMenuItem> result = new ArrayList<>();
        for (MfoodMenuItem item : ALL) {
            if (item.getCategory().equals(category)) {
                result.add(item);
            }
        }
        return result;
    }

    public static MfoodMenuItem findById(int id) {
        for (MfoodMenuItem item : ALL) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
}
