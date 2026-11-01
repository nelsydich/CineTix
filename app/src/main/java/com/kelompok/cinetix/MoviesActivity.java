package com.kelompok.cinetix;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MoviesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_movies);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView rvMovies = findViewById(R.id.rv_movies);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        rvMovies.setLayoutManager(gridLayoutManager);
        rvMovies.addItemDecoration(new GridSpacingItemDecoration(2, 15, false));
        List<Movie> moviesData = MovieData.getMovies();

        MoviesMoviesAdapter moviesAdapter = new MoviesMoviesAdapter(moviesData);
        rvMovies.setAdapter(moviesAdapter);

        RecyclerView rvCategories = findViewById(R.id.rv_categories);
        List<String> categoriesData = Arrays.asList("Now playing", "Advance ticket sales", "Coming soon");
        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);

        MoviesCategoryAdapter adapter = new MoviesCategoryAdapter(categoriesData, (category, position) -> {
            // Menampilkan kategori yang dipilih


            // Nanti di sini bisa dipakai untuk memfilter daftar film
        });

        rvCategories.setLayoutManager(layoutManager);
        rvCategories.setAdapter(adapter);

        ImageView btnBack = findViewById(R.id.btn_back_movies);
        btnBack.setOnClickListener(v -> {
            finish();
        });
    }

    static class MoviesMoviesAdapter extends RecyclerView.Adapter<MoviesMoviesAdapter.MovieViewHolder> {
        final List<Movie> allMovies;
        final List<Movie> displayedMovies;

        public MoviesMoviesAdapter(List<Movie> movies) {
            allMovies = new ArrayList<>(movies);
            displayedMovies = new ArrayList<>(movies);
        }

        private String formatDuration(int minutes) {
            int hours = minutes / 60;
            int remainingMinutes = minutes % 60;

            return hours + "h " + remainingMinutes + "m";
        }

        @Override
        public MovieViewHolder onCreateViewHolder(
                ViewGroup parent,
                int viewType
        ) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_movies_movies, parent, false);

            return new MovieViewHolder(view);
        }

        @Override
        public void onBindViewHolder(
                MovieViewHolder holder,
                int position
        ) {
            Movie movie = displayedMovies.get(position);

            holder.poster.setImageResource(movie.getPosterRes());
            holder.title.setText(movie.getTitle());
            holder.duration.setText(formatDuration(movie.getDuration()));
            holder.age.setText(movie.getAgeRating());
            holder.format.setText(movie.getFormat());

            holder.itemView.setOnClickListener(v -> {
                Bundle bundle = new Bundle();

                bundle.putInt("movie_id", movie.getId());
                bundle.putString("movie_producer", movie.getProducer());
                bundle.putString("movie_director", movie.getDirector());
                bundle.putString("movie_writers", movie.getWriters());
                bundle.putString("movie_production", movie.getProduction());
                bundle.putString("movie_synopsis", movie.getSynopsis());

                Intent intent = new Intent(holder.itemView.getContext(), MoviesDetailActivity.class);
                intent.putExtras(bundle);
                holder.itemView.getContext().startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return displayedMovies.size();
        }

        public void filterByCategory(String category) {
            displayedMovies.clear();

            for (Movie movie : allMovies) {
                if (movie.getCategory().equals(category)) {
                    displayedMovies.add(movie);
                }
            }
        }

        static class MovieViewHolder extends RecyclerView.ViewHolder {

            ImageView poster;
            TextView title;
            TextView duration;
            TextView age;
            TextView format;

            MovieViewHolder(View itemView) {
                super(itemView);

                poster = itemView.findViewById(R.id.iv_movie_poster);
                title = itemView.findViewById(R.id.tv_movie_title);
                duration = itemView.findViewById(R.id.tv_movie_duration);
                age = itemView.findViewById(R.id.tv_movie_age);
                format = itemView.findViewById(R.id.tv_movie_format);
            }
        }
    }

    static class MoviesCategoryAdapter extends RecyclerView.Adapter<MoviesCategoryAdapter.CategoryViewHolder> {
        final List<String> categoriesData;
        private int selectedPosition = 0;
        private final OnCategoryClickListener listener;

        public interface OnCategoryClickListener {
            void onCategoryClick(String category, int position);
        }

        public MoviesCategoryAdapter(List<String> categoriesData, OnCategoryClickListener listener) { // constructor
            this.categoriesData = categoriesData;
            this.listener = listener;
        }

        private int dpToPx(View view, int dp) {
            return (int) (
                    dp * view.getResources().getDisplayMetrics().density + 0.5f
            );
        }

        @Override
        public CategoryViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recycle_view_category, parent, false);
            return new CategoryViewHolder(view);
        }

        @Override
        public void onBindViewHolder(CategoryViewHolder holder, int position) {
            String category = categoriesData.get(position);

            holder.tvCategoryName.setText(category);
            holder.tvCategoryName.setSelected(
                    position == selectedPosition
            );

            RecyclerView.LayoutParams params =
                    (RecyclerView.LayoutParams) holder.itemView.getLayoutParams();

            if (position == 0) {
                params.leftMargin = dpToPx(holder.itemView, 17);
            } else {
                params.leftMargin = 0;
            }

            if (position == categoriesData.size() - 1) {
                params.rightMargin = dpToPx(holder.itemView, 17);
            } else {
                params.rightMargin = 0;
            }

            if (position < categoriesData.size() - 1) {
                params.rightMargin = dpToPx(holder.itemView, 8);
            }

            holder.itemView.setLayoutParams(params);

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
                            categoriesData.get(selectedPosition),
                            selectedPosition
                    );
                }
            });
        }

        @Override
        public int getItemCount() {
            return categoriesData.size();
        }

        static class CategoryViewHolder extends RecyclerView.ViewHolder {
            TextView tvCategoryName;

            public CategoryViewHolder(View itemView) {
                super(itemView);
                tvCategoryName = itemView.findViewById(R.id.tv_category_name);
            }
        }
    }

    // supaya ada space grid nya
    static class GridSpacingItemDecoration
            extends RecyclerView.ItemDecoration {

        private final int spanCount;
        private final int spacing;
        private final boolean includeEdge;

        public GridSpacingItemDecoration(
                int spanCount,
                int spacingDp,
                boolean includeEdge
        ) {
            this.spanCount = spanCount;
            this.spacing = (int) (
                    spacingDp *
                            android.content.res.Resources
                                    .getSystem()
                                    .getDisplayMetrics().density
            );
            this.includeEdge = includeEdge;
        }

        @Override
        public void getItemOffsets(
                android.graphics.Rect outRect,
                View view,
                RecyclerView parent,
                RecyclerView.State state
        ) {
            int position = parent.getChildAdapterPosition(view);

            if (position == RecyclerView.NO_POSITION) {
                return;
            }

            int column = position % spanCount;

            if (includeEdge) {
                outRect.left = spacing - column * spacing / spanCount;
                outRect.right =
                        (column + 1) * spacing / spanCount;

                if (position < spanCount) {
                    outRect.top = spacing;
                }

                outRect.bottom = spacing;
            } else {
                outRect.left = column * spacing / spanCount;
                outRect.right =
                        spacing - (column + 1) * spacing / spanCount;

                if (position >= spanCount) {
                    outRect.top = spacing;
                }
            }
        }
    }

}