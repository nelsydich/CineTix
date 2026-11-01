package com.kelompok.cinetix;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

public class MoviesScheduleFragment extends Fragment {

    public MoviesScheduleFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_movies_schedule, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        LinearLayout container = view.findViewById(R.id.movies_detail_container_place);
        int horizontalPadding = dpToPx(15);
        int verticalPadding = dpToPx(20);
        int bottomSpacing = dpToPx(12);

        List<String> placeCityData = Arrays.asList("JAKARTA", "BOGOR", "DEPOK", "TANGERANG", "BEKASI");
        RecyclerView rvPlace = view.findViewById(R.id.rv_movies_detail_place);
        rvPlace.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        CinemaActivity.CinemaPlaceCityAdapter placeAdapter = new CinemaActivity.CinemaPlaceCityAdapter(placeCityData, (category, position) -> {
        });
        rvPlace.setAdapter(placeAdapter);

        Bundle bundle = getArguments();

        int movieId = bundle.getInt("movie_id");

        Movie movie = getMovieById(movieId);
        List<String> cinemaTypeData = movie.getCinemaType();

        RecyclerView cinemaType = view.findViewById(R.id.rv_movies_detail_cinema_type);
        CinemaDetailActivity.SelectedCinemaTypeImageAdapter typeAdapter = new CinemaDetailActivity.SelectedCinemaTypeImageAdapter(cinemaTypeData, (category, position) -> {});
        cinemaType.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false) {
            @Override
            public boolean canScrollHorizontally() {
                return false;
            }
        });
        cinemaType.setAdapter(typeAdapter);

        RecyclerView rvSchedule = view.findViewById(R.id.rv_movies_detail_schedule_date);
        rvSchedule.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        ScheduleDate.ScheduleDateAdapter dateAdapter = new ScheduleDate.ScheduleDateAdapter(ScheduleDate.getScheduleDates());
        rvSchedule.setAdapter(dateAdapter);

        // list cinema
        final View[] expandedItem = {null};

        for (Cinema cinema : CinemaData.getCinemas()) {

            View item = LayoutInflater.from(requireContext()).inflate(R.layout.item_movies_expanded_card_place, container, false);

            LinearLayout header = item.findViewById(R.id.movies_header);
            LinearLayout detail = item.findViewById(R.id.movies_detail);
            TextView cinemaName = item.findViewById(R.id.tv_movies_detail_cinema);
            ImageView arrow = item.findViewById(R.id.iv_arrow);
            TextView tv_format = item.findViewById(R.id.tv_movies_detail_schedule_format);
            TextView tv_price = item.findViewById(R.id.tv_movies_detail_schedule_price);

            cinemaName.setText(cinema.getName());

            boolean hasSchedule = false;

            for (CinemaMovieSchedule schedule : cinema.getMovieSchedules()) {

                if (schedule.getMovieId() != movieId) {
                    continue;
                }

                hasSchedule = true;

                tv_format.setText(schedule.getFormat());
                tv_price.setText("Rp " + String.format("%,d", schedule.getPrice()));


                RecyclerView rvMoviesSchedule = item.findViewById(R.id.rv_movies_detail_schedule);
                rvMoviesSchedule.setLayoutManager(new GridLayoutManager(requireContext(), 2));
                rvMoviesSchedule.addItemDecoration(new MoviesActivity.GridSpacingItemDecoration(2, 5, false));
                ShowTimeAdapter showTimeAdapter = new ShowTimeAdapter(schedule.getShowtimes());
                rvMoviesSchedule.setAdapter(showTimeAdapter);
            }

            if (hasSchedule == false) {
                continue;
            }

            header.setOnClickListener(v -> {

                AutoTransition transition = new AutoTransition();
                transition.setDuration(300);

                if (expandedItem[0] == item) {

                    TransitionManager.beginDelayedTransition(
                            container, transition
                    );

                    detail.setVisibility(View.GONE);
                    arrow.animate()
                            .rotation(0)
                            .setDuration(300)
                            .start();
                    expandedItem[0] = null;
                } else {

                    TransitionManager.beginDelayedTransition(
                            container, transition
                    );

                    detail.setVisibility(View.VISIBLE);
                    arrow.animate()
                            .rotation(180)
                            .setDuration(300)
                            .start();
                    expandedItem[0] = item;
                }
            });

            container.addView(item);

        }

    }

    public static class ShowTimeAdapter extends RecyclerView.Adapter<ShowTimeAdapter.ShowTimeViewHolder> {
        final List<String> showTimes;

        public ShowTimeAdapter(List<String> showtimes) {
            this.showTimes = showtimes;
        }

        public class ShowTimeViewHolder extends RecyclerView.ViewHolder {

            TextView time;

            public ShowTimeViewHolder(@NonNull View itemView) {
                super(itemView);

                time = itemView.findViewById(R.id.tv_showtime);
            }
        }

        @NonNull
        @Override
        public ShowTimeViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent, int viewType) {

            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_movies_detail_showtime, parent, false);

            return new ShowTimeViewHolder(view);
        }

        @Override
        public void onBindViewHolder(
                @NonNull ShowTimeViewHolder holder, int position) {

            holder.time.setText(showTimes.get(position));
        }

        @Override
        public int getItemCount() {
            return showTimes.size();
        }
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

    public Movie getMovieById(int id) {
        List<Movie> allMovies = MovieData.getMovies();

        for (Movie movie : allMovies) {
            if (movie.getId() == id) {
                return movie;
            }
        }

        return null;
    }

}