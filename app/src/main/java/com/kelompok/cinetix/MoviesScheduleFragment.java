package com.kelompok.cinetix;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.Gravity;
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

        int movieId = requireActivity().getIntent().getIntExtra("movie_id", -1);

        Movie movie = getMovieById(movieId);
        List<String> cinemaTypeData = movie.getCinemaType();
        RecyclerView cinemaType = view.findViewById(R.id.rv_movies_detail_cinema_type);
        CinemaActivity.CinemaTypeImageAdapter typeAdapter = new CinemaActivity.CinemaTypeImageAdapter(cinemaTypeData);
        cinemaType.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        cinemaType.setAdapter(typeAdapter);

        // list cinema
        for (Cinema cinema : CinemaData.getCinemas()) {
            LinearLayout linearLayout = new LinearLayout(requireContext());

            linearLayout.setOrientation(LinearLayout.HORIZONTAL);
            linearLayout.setGravity(Gravity.CENTER_VERTICAL);
            linearLayout.setPadding(
                    horizontalPadding,
                    verticalPadding,
                    horizontalPadding,
                    verticalPadding
            );
            linearLayout.setBackgroundResource(R.drawable.bg_mfood_place); // ini ntar ubah expanded card


            TextView text = new TextView(requireContext());
            ImageView arrow = new ImageView(requireContext());

            text.setText(cinema.getName());
            text.setTextColor(Color.WHITE);
            text.setTextSize(16);

            arrow.setImageResource(R.drawable.arrow_down_icon);
            arrow.setRotation(270);
            arrow.setImageTintList(ColorStateList.valueOf(Color.WHITE));

            LinearLayout.LayoutParams textParams =
                    new LinearLayout.LayoutParams(
                            0,
                            ViewGroup.LayoutParams.WRAP_CONTENT,
                            1
                    );

            LinearLayout.LayoutParams imageParams =
                    new LinearLayout.LayoutParams(
                            dpToPx(20),
                            dpToPx(20)
                    );

            linearLayout.addView(text, textParams);
            linearLayout.addView(arrow, imageParams);

            LinearLayout.LayoutParams itemParams =
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT
                    );

            itemParams.bottomMargin = bottomSpacing;

            container.addView(linearLayout, itemParams);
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