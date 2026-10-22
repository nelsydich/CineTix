package com.kelompok.cinetix;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StudioAdapter extends RecyclerView.Adapter<StudioAdapter.StudioViewHolder> {

    public interface OnStudioClickListener {
        void onLearnMoreClick(Studio studio);
    }

    private final List<Studio> studioList;
    private final OnStudioClickListener listener;

    public StudioAdapter(List<Studio> studioList, OnStudioClickListener listener) {
        this.studioList = studioList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public StudioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_studio, parent, false);
        return new StudioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudioViewHolder holder, int position) {
        Studio studio = studioList.get(position);
        holder.ivStudio.setImageResource(studio.getImageRes());
        holder.tvStudioName.setText(studio.getName());
        holder.tvStudioDesc.setText(studio.getDescription());

        View.OnClickListener clickListener = v -> {
            if (listener != null) {
                listener.onLearnMoreClick(studio);
            }
        };

        holder.btnLearnMore.setOnClickListener(clickListener);
        holder.itemView.setOnClickListener(clickListener);
    }

    @Override
    public int getItemCount() {
        return studioList != null ? studioList.size() : 0;
    }

    public static class StudioViewHolder extends RecyclerView.ViewHolder {
        ImageView ivStudio;
        TextView tvStudioName;
        TextView tvStudioDesc;
        TextView btnLearnMore;

        public StudioViewHolder(@NonNull View itemView) {
            super(itemView);
            ivStudio = itemView.findViewById(R.id.ivStudio);
            tvStudioName = itemView.findViewById(R.id.tvStudioName);
            tvStudioDesc = itemView.findViewById(R.id.tvStudioDesc);
            btnLearnMore = itemView.findViewById(R.id.btnLearnMore);
        }
    }
}
