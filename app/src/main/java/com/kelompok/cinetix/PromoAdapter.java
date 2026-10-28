package com.kelompok.cinetix;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PromoAdapter extends RecyclerView.Adapter<PromoAdapter.PromoViewHolder> {

    public interface OnPromoClickListener {
        void onPromoClick(Promo promo);
    }

    private final List<Promo> promoList;
    private final OnPromoClickListener listener;

    public PromoAdapter(List<Promo> promoList, OnPromoClickListener listener) {
        this.promoList = promoList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PromoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_promo, parent, false);
        return new PromoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PromoViewHolder holder, int position) {
        Promo promo = promoList.get(position);
        holder.ivPromo.setImageResource(promo.getImageRes());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onPromoClick(promo);
            }
        });
    }

    @Override
    public int getItemCount() {
        return promoList != null ? promoList.size() : 0;
    }

    public static class PromoViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPromo;

        public PromoViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPromo = itemView.findViewById(R.id.ivPromo);
        }
    }
}
