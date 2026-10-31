package com.kelompok.cinetix;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.jetbrains.annotations.Async;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ScheduleDate {
    private LocalDate date;

    public ScheduleDate(LocalDate date) {
        this.date = date;
    }

    public  LocalDate getDate() {
        return date;
    }

    public static List<ScheduleDate> getScheduleDates() {
        List<ScheduleDate> scheduleDates = new ArrayList<>();

        LocalDate today = LocalDate.now();

        for (int i = 0; i < 6; i++) {
            scheduleDates.add(new ScheduleDate(today.plusDays(i)));
        }

        return scheduleDates;
    }

    public static class ScheduleDateAdapter extends RecyclerView.Adapter<ScheduleDateAdapter.ScheduleDateViewHolder> {
        private List<ScheduleDate> ScheduleDates;
        private int selectedPosition = 0;

        public ScheduleDateAdapter(List<ScheduleDate> ScheduleDates) {
            this.ScheduleDates = ScheduleDates;
        }

        private int dpToPx(View view, int dp) {
            return (int) (
                    dp * view.getResources().getDisplayMetrics().density + 0.5f
            );
        }

        public class ScheduleDateViewHolder extends RecyclerView.ViewHolder {

            LinearLayout container;
            TextView dayName, dayNumber;

            public ScheduleDateViewHolder(@NonNull View itemView) {
                super(itemView);

                container = itemView.findViewById(R.id.layout_schedule_date);
                dayName = itemView.findViewById(R.id.tv_movies_detail_day_name);
                dayNumber = itemView.findViewById(R.id.tv_movies_detail_day_number);
            }
        }

        @NonNull
        @Override
        public ScheduleDateViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent, int viewType) {

            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_movies_movies_detail_date, parent, false);

            return new ScheduleDateViewHolder(view);
        }

        @Override
        public void onBindViewHolder(
                @NonNull ScheduleDateViewHolder holder, int position) {

            ScheduleDate item = ScheduleDates.get(position);
            LocalDate date = item.getDate();

            String day = position == 0
                    ? "Today"
                    : date.getDayOfWeek().getDisplayName(
                    TextStyle.SHORT, Locale.ENGLISH);

            holder.dayName.setText(day);
            holder.dayNumber.setText(String.valueOf(date.getDayOfMonth()));

            RecyclerView.LayoutParams params =
                    (RecyclerView.LayoutParams) holder.itemView.getLayoutParams();

            if (position == 0) {
                params.leftMargin = dpToPx(holder.itemView, 17);
            } else {
                params.leftMargin = 0;
            }

            if (position == ScheduleDates.size() - 1) {
                params.rightMargin = dpToPx(holder.itemView, 17);
            } else {
                params.rightMargin = 0;
            }

            holder.itemView.setLayoutParams(params);

            boolean isSelected = selectedPosition == position;

            holder.container.setBackgroundResource(
                    isSelected
                            ? R.drawable.bg_date_rv_active
                            : R.drawable.bg_date_rv_inactive
            );

            holder.dayName.setTextColor(
                    Color.parseColor(isSelected ? "#102E2B" : "#A0A0A0"));

            holder.dayNumber.setTextColor(
                    Color.parseColor(isSelected ? "#102E2B" : "#FFFFFF"));

            holder.itemView.setOnClickListener(v -> {
                int previousPosition = selectedPosition;
                selectedPosition = holder.getBindingAdapterPosition();

                notifyItemChanged(previousPosition);
                notifyItemChanged(selectedPosition);
            });
        }

        @Override
        public int getItemCount() {
            return ScheduleDates.size();
        }
    }
}
