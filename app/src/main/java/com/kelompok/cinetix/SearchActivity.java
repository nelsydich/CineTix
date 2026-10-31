package com.kelompok.cinetix;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SearchActivity extends AppCompatActivity {

    private LinearLayout containerSearchResult;

    private EditText etSearch;

    private ExecutorService executorService =
            Executors.newSingleThreadExecutor();

    private Handler mainHandler =
            new Handler(Looper.getMainLooper());

    private int searchRequestId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        RecyclerView rvCategorySearch = findViewById(R.id.rv_category_search);
        rvCategorySearch.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false) {
            @Override
            public boolean canScrollHorizontally() {
                return false;
            }
        });
        List<String> categoriesData = Arrays.asList("All", "Movies", "Cinemas");
        MoviesActivity.MoviesCategoryAdapter adapter = new MoviesActivity.MoviesCategoryAdapter(categoriesData, (category, position) -> {});
        rvCategorySearch.setAdapter(adapter);

        // list result search
        containerSearchResult = findViewById(R.id.search_result_container);

        etSearch = findViewById(R.id.et_search);

        etSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchMovie(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

//        displaySearchResults(MovieData.getMovies());


    }

    private void displaySearchResults(List<Movie> movies) {

        containerSearchResult.removeAllViews();

        for (Movie movie : movies) {

            View item = LayoutInflater.from(this).inflate(
                    R.layout.item_search_result,
                    containerSearchResult,
                    false
            );

            ImageView ivPoster =
                    item.findViewById(R.id.search_poster);

            TextView tvTitle =
                    item.findViewById(R.id.search_title);

            TextView tvFormat =
                    item.findViewById(R.id.search_format);

            ivPoster.setImageResource(movie.getPosterRes());
            tvTitle.setText(movie.getTitle());
            tvFormat.setText(movie.getFormat());

            item.setOnClickListener(v -> {

                Intent intent = new Intent(
                        SearchActivity.this,
                        MoviesDetailActivity.class
                );

                intent.putExtra("movie_id", movie.getId());

                startActivity(intent);
            });

            containerSearchResult.addView(item);
        }
    }

    private void searchMovie(String keyword) {

        int requestId = ++searchRequestId;

        executorService.execute(() -> {

            List<Movie> results = new ArrayList<>();

            String query = keyword.trim().toLowerCase(Locale.ROOT);

            if (!query.isEmpty()) {

                for (Movie movie : MovieData.getMovies()) {

                    if (movie.getTitle()
                            .toLowerCase(Locale.ROOT)
                            .contains(query)) {

                        results.add(movie);
                    }
                }
            }

            mainHandler.post(() -> {
                if (requestId != searchRequestId) {
                    return;
                }

                displaySearchResults(results);
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        searchRequestId++;
        executorService.shutdownNow();
    }
}