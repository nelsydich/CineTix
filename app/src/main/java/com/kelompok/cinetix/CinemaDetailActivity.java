package com.kelompok.cinetix;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.transition.AutoTransition;
import android.transition.TransitionManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CinemaDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cinema_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        int cinemaId = getIntent().getIntExtra("cinema_id", -1);

        Cinema cinema = getCinemaById(cinemaId);
        List<String> cinemaTypeData = cinema.getCinemaType();

        TextView cinemaName = findViewById(R.id.tv_cinema_detail_name);
        cinemaName.setText(cinema.getName());

        RecyclerView rvDate = findViewById(R.id.rv_cinema_detail_date);
        RecyclerView rvType = findViewById(R.id.rv_cinema_detail_type);
        LinearLayout containerFilm = findViewById(R.id.container_cinema_detail_film);

        rvDate.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        ScheduleDate.ScheduleDateAdapter scheduleDateAdapter = new ScheduleDate.ScheduleDateAdapter(ScheduleDate.getScheduleDates());
        rvDate.setAdapter(scheduleDateAdapter);

        rvType.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false) {
            @Override
            public boolean canScrollHorizontally() {
                return false;
            }
        });
        SelectedCinemaTypeImageAdapter adapter = new SelectedCinemaTypeImageAdapter(cinemaTypeData, (category, position) -> {
        });
//        CinemaActivity.CinemaTypeImageAdapter typeAdapter = new CinemaActivity.CinemaTypeImageAdapter(cinemaTypeData);
        rvType.setAdapter(adapter);

        final View[] expandedItem = {null};

        for (Movie movie : MovieData.getMovies()) {

            CinemaMovieSchedule selectedSchedule = null;

            for (CinemaMovieSchedule schedule : cinema.getMovieSchedules()) {
                if (schedule.getMovieId() == movie.getId()) {
                    selectedSchedule = schedule;
                    break;
                }
            }

            if (selectedSchedule == null) {
                continue;
            }

            View item = LayoutInflater.from(this).inflate(R.layout.item_cinema_expanded_card_movie, containerFilm, false);

            LinearLayout header = item.findViewById(R.id.cinema_header);
            LinearLayout detail = item.findViewById(R.id.cinema_detail);
            TextView tv_title = item.findViewById(R.id.tv_cinema_detail_movie_name);
            TextView tv_genre = item.findViewById(R.id.tv_cinema_detail_genre);
            TextView tv_duration = item.findViewById(R.id.tv_cinema_detail_duration);
            TextView tv_format_header = item.findViewById(R.id.tv_cinema_detail_format);
            TextView tv_price = item.findViewById(R.id.tv_cinema_detail_schedule_price);
            ImageView iv_poster = item.findViewById(R.id.iv_cinema_detail_poster);
            ImageView arrow = item.findViewById(R.id.iv_cinema_arrow);
            TextView tv_age_rating = item.findViewById(R.id.tv_cinema_detail_age_rating);
            TextView tv_format_schedule = item.findViewById(R.id.tv_cinema_detail_schedule_format);
            RecyclerView rvSchedule =
                    item.findViewById(R.id.rv_cinema_detail_schedule);

            tv_title.setText(movie.getTitle());
            tv_genre.setText(movie.getGenre());
            tv_duration.setText(formatDuration(movie.getDuration()));
            tv_age_rating.setText(movie.getAgeRating());
            tv_format_header.setText(movie.getFormat());
            iv_poster.setImageResource(movie.getPosterRes());

            tv_format_schedule.setText(selectedSchedule.getFormat());

            tv_price.setText(
                    "Rp " + String.format(
                            Locale.getDefault(),
                            "%,d",
                            selectedSchedule.getPrice()
                    )
            );

            rvSchedule.setLayoutManager(new GridLayoutManager(this, 2));
            rvSchedule.addItemDecoration(new MoviesActivity.GridSpacingItemDecoration(2, 5, false));
            MoviesScheduleFragment.ShowTimeAdapter showTimeAdapter = new MoviesScheduleFragment.ShowTimeAdapter(selectedSchedule.getShowtimes());
            rvSchedule.setAdapter(showTimeAdapter);


            header.setOnClickListener(v -> {

                AutoTransition transition = new AutoTransition();
                transition.setDuration(300);

                if (expandedItem[0] == item) {

                    TransitionManager.beginDelayedTransition(
                            containerFilm, transition
                    );

                    detail.setVisibility(View.GONE);
                    arrow.animate()
                            .rotation(0)
                            .setDuration(300)
                            .start();

                    expandedItem[0] = null;
                } else {

                    TransitionManager.beginDelayedTransition(
                            containerFilm, transition
                    );

                    detail.setVisibility(View.VISIBLE);

                    arrow.animate()
                            .rotation(180)
                            .setDuration(300)
                            .start();

                    expandedItem[0] = item;
                }
            });

            containerFilm.addView(item);

        }

        ImageView btnBack = findViewById(R.id.btn_back_cinema_detail);
        btnBack.setOnClickListener(v -> {
            finish();
        });

    }

    public Cinema getCinemaById(int id) {
        List<Cinema> allCinemas = CinemaData.getCinemas();

        for (Cinema cinema : allCinemas) {
            if (cinema.getId() == id) {
                return cinema;
            }
        }

        return null;
    }

    private String formatDuration(int minutes) {
        int hours = minutes / 60;
        int remainingMinutes = minutes % 60;

        return hours + "h " + remainingMinutes + "m";
    }

    static class SelectedCinemaTypeImageAdapter
            extends RecyclerView.Adapter<SelectedCinemaTypeImageAdapter.SelectedCinemaTypeImageViewHolder> {
        private final List<String> imageNames;
        private int selectedPosition = 0;
        private final OnCategoryClickListener listener;

        public interface OnCategoryClickListener {
            void onCategoryClick(String category, int position);
        }

        SelectedCinemaTypeImageAdapter(List<String> imageNames, OnCategoryClickListener listener) {
            this.imageNames = new ArrayList<>(imageNames);
            this.listener = listener;
        }

        static class SelectedCinemaTypeImageViewHolder extends RecyclerView.ViewHolder {
            ImageView image;

            SelectedCinemaTypeImageViewHolder(View itemView) {
                super(itemView);
                image = itemView.findViewById(R.id.iv_cinema_type);
            }
        }

        @NonNull
        @Override
        public SelectedCinemaTypeImageViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent, int viewType) {

            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_selected_cinema_type, parent, false);

            return new SelectedCinemaTypeImageViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull SelectedCinemaTypeImageViewHolder holder, int position) {

            String imageName = imageNames.get(position);

            int imageResId = holder.itemView.getResources()
                    .getIdentifier(
                            imageName,
                            "drawable",
                            holder.itemView.getContext().getPackageName()
                    );

            if (imageResId != 0) {
                holder.image.setImageResource(imageResId);
            } else {
                holder.image.setImageDrawable(null);
            }

            holder.itemView.setSelected(
                    position == selectedPosition
            );

            holder.itemView.setOnClickListener(v -> {
                int previousPosition = selectedPosition;
                selectedPosition = holder.getBindingAdapterPosition();

                if (selectedPosition == RecyclerView.NO_POSITION) {
                    selectedPosition = previousPosition;
                    return;
                }

                notifyItemChanged(previousPosition);
                notifyItemChanged(selectedPosition);

                if (listener != null) {
                    listener.onCategoryClick(
                            imageNames.get(selectedPosition),
                            selectedPosition
                    );
                }

            });

        }

        @Override
        public int getItemCount() {
            return imageNames.size();
        }
    }
}