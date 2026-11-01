package com.kelompok.cinetix;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/** Adapter chip kategori (Combo, Popcorn, ...) di MfoodCafeActivity. */
public class MfoodCategoryAdapter extends RecyclerView.Adapter<MfoodCategoryAdapter.ViewHolder> {

    public interface OnCategoryClickListener {
        void onCategoryClick(String category);
    }

    private final String[] categories;
    private final OnCategoryClickListener listener;
    private String selected;

    public MfoodCategoryAdapter(String[] categories, String selected, OnCategoryClickListener listener) {
        this.categories = categories;
        this.selected = selected;
        this.listener = listener;
    }

    public void setSelected(String category) {
        selected = category;
        notifyDataSetChanged();
    }

    public int indexOf(String category) {
        for (int i = 0; i < categories.length; i++) {
            if (categories[i].equals(category)) return i;
        }
        return 0;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mfood_category, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String category = categories[position];
        boolean active = category.equals(selected);

        holder.tvCategory.setText(category);
        // Chip aktif: putih dengan teks hitam. Tidak aktif: abu gelap dengan teks abu terang.
        holder.tvCategory.setBackgroundResource(active ? R.drawable.mf_bg_chip_active : R.drawable.mf_bg_chip_inactive);
        holder.tvCategory.setTextColor(active ? Color.parseColor("#111111") : Color.parseColor("#CFCFCF"));
        holder.tvCategory.setTypeface(null, active ? Typeface.BOLD : Typeface.NORMAL);
        holder.tvCategory.setOnClickListener(v -> listener.onCategoryClick(category));
    }

    @Override
    public int getItemCount() {
        return categories.length;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvCategory;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory = itemView.findViewById(R.id.tvCategory);
        }
    }
}
