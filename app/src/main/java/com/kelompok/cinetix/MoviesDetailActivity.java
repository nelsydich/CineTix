package com.kelompok.cinetix;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MoviesDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_movies_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView title = findViewById(R.id.tv_movies_detail_title);
        TextView genre = findViewById(R.id.tv_movies_detail_genre);
        TextView duration = findViewById(R.id.tv_movies_detail_duration);
        TextView ageRating = findViewById(R.id.tv_movies_detail_age_rating);
        TextView format = findViewById(R.id.tv_movies_detail_format);
        ImageView background = findViewById(R.id.img_gradient_background);
        ImageView poster = findViewById(R.id.iv_movies_detail_poster);

        Bundle bundle = getIntent().getExtras();

        if (bundle == null) {
            finish();
            return;
        }

        MoviesScheduleFragment moviesScheduleFragment = new MoviesScheduleFragment();
        MoviesDetailsFragment moviesDetailsFragment = new MoviesDetailsFragment();
        moviesScheduleFragment.setArguments(bundle);
        moviesDetailsFragment.setArguments(bundle);

        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_movies_detail, moviesScheduleFragment).commit();

        TextView btnSchedule = findViewById(R.id.btn_movies_detail_schedule);
        TextView btnDetails = findViewById(R.id.btn_movies_detail_details);

        setActiveTab(btnSchedule, btnDetails);

        btnSchedule.setOnClickListener(v -> {
            setActiveTab(btnSchedule, btnDetails);

            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_movies_detail, moviesScheduleFragment).commit();
        });

        btnDetails.setOnClickListener(v -> {
            setActiveTab(btnDetails, btnSchedule);

            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_movies_detail, moviesDetailsFragment).commit();
        });


        int movieId = bundle.getInt("movie_id", -1);

        Movie selectedMovie = getMovieById(movieId);

        if (selectedMovie != null) {
            title.setText(selectedMovie.getTitle());
            genre.setText(selectedMovie.getGenre());
            duration.setText(String.valueOf(formatDuration(selectedMovie.getDuration())));
            ageRating.setText(selectedMovie.getAgeRating());
            format.setText(selectedMovie.getFormat());
            background.setImageResource(selectedMovie.getPosterRes());
            poster.setImageResource(selectedMovie.getPosterRes());
        } else {
            title.setText("Movie not found");
            genre.setText("null");
            duration.setText("null");
            ageRating.setText("null");
            format.setText("null");
        }

        ImageView btnBack = findViewById(R.id.btn_back_movies_detail);
        btnBack.setOnClickListener(v -> {
            finish();
        });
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

    private String formatDuration(int minutes) {
        int hours = minutes / 60;
        int remainingMinutes = minutes % 60;

        return hours + "h " + remainingMinutes + "m";
    }

    private void setActiveTab(TextView active, TextView inactive) {

        active.setTypeface(null, android.graphics.Typeface.BOLD);
        active.setTextColor(android.graphics.Color.WHITE);
        active.setTextSize(16);
        active.setBackgroundResource(R.drawable.bg_tab_movies_detail);

        inactive.setTypeface(null, android.graphics.Typeface.NORMAL);
        inactive.setTextColor(android.graphics.Color.GRAY);
        active.setTextSize(14);
        inactive.setBackgroundResource(0);
    }
}