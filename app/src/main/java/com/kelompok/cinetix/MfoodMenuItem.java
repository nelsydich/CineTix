package com.kelompok.cinetix;

/** Satu menu makanan/minuman di XXI Café. */
public class MfoodMenuItem {

    private final int id;
    private final String name;
    private final String category;
    private final String description;
    private final int price;
    private final int imageRes;

    public MfoodMenuItem(int id, String name, String category, String description, int price, int imageRes) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.price = price;
        this.imageRes = imageRes;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public int getPrice() { return price; }
    public int getImageRes() { return imageRes; }
}
