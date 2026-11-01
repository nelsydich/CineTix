package com.kelompok.cinetix;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Satu baris di keranjang: menu + pilihan yang dipilih + catatan + jumlah.
 * Pilihan disimpan sebagai indeks per kelompok, supaya bottom sheet bisa dibuka lagi (Edit)
 * dengan pilihan yang sama.
 */
public class MfoodCartLine {

    private final int itemId;
    private int quantity;
    private final List<Set<Integer>> selections;
    private final String note;

    public MfoodCartLine(int itemId, int quantity, List<Set<Integer>> selections, String note) {
        this.itemId = itemId;
        this.quantity = quantity;
        // Salin agar perubahan di bottom sheet tidak ikut mengubah isi keranjang
        this.selections = new ArrayList<>();
        for (Set<Integer> set : selections) {
            this.selections.add(new HashSet<>(set));
        }
        this.note = note == null ? "" : note.trim();
    }

    public int getItemId() { return itemId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public List<Set<Integer>> getSelections() { return selections; }
    public String getNote() { return note; }

    public MfoodMenuItem getItem() {
        return MfoodMenuData.findById(itemId);
    }

    /** Total harga tambahan untuk 1 porsi (misal tambahan Lemon Tea +Rp15.000). */
    public int getExtraPerUnit() {
        int extra = 0;
        List<MfoodOptionGroup> groups = MfoodMenuData.getOptionGroups(itemId);
        for (int g = 0; g < groups.size() && g < selections.size(); g++) {
            for (int index : selections.get(g)) {
                extra += groups.get(g).getOptions().get(index).getExtraPrice();
            }
        }
        return extra;
    }

    /** Harga baris ini = (harga menu + tambahan) x jumlah. */
    public int getLineTotal() {
        MfoodMenuItem item = getItem();
        int base = item == null ? 0 : item.getPrice();
        return (base + getExtraPerUnit()) * quantity;
    }

    /**
     * Baris pilihan untuk halaman Order confirmation, contoh "Pilihan... : Sprite (L)".
     * Judul kelompok dipotong seperti di aplikasi asli.
     */
    public List<String> getChosenOptionLabels() {
        List<String> labels = new ArrayList<>();
        List<MfoodOptionGroup> groups = MfoodMenuData.getOptionGroups(itemId);
        for (int g = 0; g < groups.size() && g < selections.size(); g++) {
            String title = groups.get(g).getTitle();
            String shortTitle = title.length() > 8 ? title.substring(0, 7) + "..." : title;
            List<MfoodOption> options = groups.get(g).getOptions();
            for (int i = 0; i < options.size(); i++) {
                if (selections.get(g).contains(i)) {
                    labels.add(shortTitle + " : " + options.get(i).getName());
                }
            }
        }
        return labels;
    }

    /** Nama semua pilihan yang dipilih, urut sesuai kelompok. */
    public List<String> getChosenOptionNames() {
        List<String> names = new ArrayList<>();
        List<MfoodOptionGroup> groups = MfoodMenuData.getOptionGroups(itemId);
        for (int g = 0; g < groups.size() && g < selections.size(); g++) {
            List<MfoodOption> options = groups.get(g).getOptions();
            for (int i = 0; i < options.size(); i++) {
                if (selections.get(g).contains(i)) {
                    names.add(options.get(i).getName());
                }
            }
        }
        return names;
    }
}
