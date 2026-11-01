package com.kelompok.cinetix;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/** Adapter daftar XXI Café di MfoodActivity. */
public class MfoodCinemaAdapter extends RecyclerView.Adapter<MfoodCinemaAdapter.ViewHolder> {

    public interface OnCinemaClickListener {
        void onCinemaClick(MfoodCinema cinema);
    }

    private final List<MfoodCinema> cinemas = new ArrayList<>();
    private final OnCinemaClickListener listener;

    public MfoodCinemaAdapter(OnCinemaClickListener listener) {
        this.listener = listener;
    }

    public void submit(List<MfoodCinema> newCinemas) {
        cinemas.clear();
        cinemas.addAll(newCinemas);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mfood_cinema, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MfoodCinema cinema = cinemas.get(position);
        holder.tvName.setText(cinema.getName());
        holder.tvDistance.setText(cinema.getDistanceText());
        holder.card.setOnClickListener(v -> listener.onCinemaClick(cinema));
    }

    @Override
    public int getItemCount() {
        return cinemas.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final View card;
        final TextView tvName;
        final TextView tvDistance;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.cardCinema);
            tvName = itemView.findViewById(R.id.tvCinemaName);
            tvDistance = itemView.findViewById(R.id.tvCinemaDistance);
        }
    }
}
