package com.kelompok.cinetix;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CinemaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cinema);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView rvCinemaName = findViewById(R.id.rv_cinema_name);
        List<Cinema> cinemaNameData = CinemaData.getCinemas();
        CinemaCinemaNameAdapter cinemaNameAdapter = new CinemaCinemaNameAdapter(cinemaNameData);

        rvCinemaName.setLayoutManager(new LinearLayoutManager(this));
        rvCinemaName.setAdapter(cinemaNameAdapter);

        RecyclerView rvPlaceCity = findViewById(R.id.rv_place_city);
        List<String> placeCityData = Arrays.asList("JAKARTA", "BOGOR", "DEPOK", "TANGERANG", "BEKASI");
        LinearLayoutManager horizontalLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);

        CinemaPlaceCityAdapter placeCityAdapter = new CinemaPlaceCityAdapter(placeCityData, (category, position) -> {

        });

        rvPlaceCity.setLayoutManager(horizontalLayoutManager);
        rvPlaceCity.setAdapter(placeCityAdapter);

        ImageView btnBack = findViewById(R.id.btn_back_cinema);
        btnBack.setOnClickListener(v -> {
            finish();
        });
    }


    static class CinemaCinemaNameAdapter extends RecyclerView.Adapter<CinemaCinemaNameAdapter.CinemaNameViewHolder> {
        final List<Cinema> allCinema;

        public CinemaCinemaNameAdapter(List<Cinema> cinema) {
            allCinema = new ArrayList<>(cinema);
        }

        static class CinemaNameViewHolder extends RecyclerView.ViewHolder {
            TextView cinemaName;
            RecyclerView rvCinemaName;

            CinemaNameViewHolder(View itemView) {
                super(itemView);

                cinemaName = itemView.findViewById(R.id.tv_cinema_name);
                rvCinemaName = itemView.findViewById(R.id.rv_cinema_type);
            }
        }

        @Override
        public CinemaNameViewHolder onCreateViewHolder(
                ViewGroup parent,
                int viewType
        ) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_cinema_place, parent, false);

            return new CinemaNameViewHolder(view);
        }

        @Override
        public void onBindViewHolder(
                CinemaNameViewHolder holder,
                int position
        ) {
            Cinema cinema = allCinema.get(position);

            holder.cinemaName.setText(cinema.getName());

            holder.rvCinemaName.setLayoutManager(new LinearLayoutManager(holder.itemView.getContext(), LinearLayoutManager.HORIZONTAL, false) {
                @Override
                public boolean canScrollHorizontally() {
                    return false;
                }
            });

            holder.rvCinemaName.setAdapter(new CinemaTypeImageAdapter(cinema.getCinemaType()));

            holder.itemView.setOnClickListener(v -> {
                Intent intent = new Intent(holder.itemView.getContext(), CinemaDetailActivity.class);
                intent.putExtra("cinema_id", cinema.getId());
                holder.itemView.getContext().startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return allCinema.size();
        }
    }

    static class CinemaTypeImageAdapter
            extends RecyclerView.Adapter<CinemaTypeImageAdapter.ImageViewHolder> {
        private final List<String> imageNames;

        CinemaTypeImageAdapter(List<String> imageNames) {
            this.imageNames = new ArrayList<>(imageNames);
        }

        static class ImageViewHolder extends RecyclerView.ViewHolder {
            ImageView image;

            ImageViewHolder(View itemView) {
                super(itemView);
                image = itemView.findViewById(R.id.iv_cinema_type);
            }
        }

        @NonNull
        @Override
        public ImageViewHolder onCreateViewHolder(
                @NonNull ViewGroup parent, int viewType) {

            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_cinema_type, parent, false);

            return new ImageViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ImageViewHolder holder, int position) {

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
        }

        @Override
        public int getItemCount() {
            return imageNames.size();
        }
    }

    static class CinemaPlaceCityAdapter extends RecyclerView.Adapter<CinemaPlaceCityAdapter.PlaceCityViewHolder> {
        final List<String> placeCityData;
        private int selectedPosition = 0;
        private final OnPlaceCityClickListener listener;

        public interface OnPlaceCityClickListener {
            void onPlaceCityClick(String category, int position);
        }

        public CinemaPlaceCityAdapter(List<String> placeCityData, OnPlaceCityClickListener listener) {
            this.placeCityData = placeCityData;
            this.listener = listener;
        }

        private int dpToPx(View view, int dp) {
            return (int) (
                    dp * view.getResources().getDisplayMetrics().density + 0.5f
            );
        }

        static class PlaceCityViewHolder extends RecyclerView.ViewHolder {
            TextView tvPlaceCityName;

            public PlaceCityViewHolder(View itemView) {
                super(itemView);
                tvPlaceCityName = itemView.findViewById(R.id.tv_category_name);
            }
        }

        @Override
        public PlaceCityViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recycle_view_category, parent, false);
            return new PlaceCityViewHolder(view);
        }

        @Override
        public void onBindViewHolder(PlaceCityViewHolder holder, int position) {
            String placeCity = placeCityData.get(position);

            holder.tvPlaceCityName.setText(placeCity);
            holder.tvPlaceCityName.setSelected(
                    position == selectedPosition
            );

            RecyclerView.LayoutParams params =
                    (RecyclerView.LayoutParams) holder.itemView.getLayoutParams();

            if (position == 0) {
                params.leftMargin = dpToPx(holder.itemView, 17);
            } else {
                params.leftMargin = 0;
            }

            if (position == placeCityData.size() - 1) {
                params.rightMargin = dpToPx(holder.itemView, 17);
            } else {
                params.rightMargin = 0;
            }

            if (position < placeCityData.size() - 1) {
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
                    listener.onPlaceCityClick(
                            placeCityData.get(selectedPosition),
                            selectedPosition
                    );
                }
            });
        }

        @Override
        public int getItemCount() {
            return placeCityData.size();
        }


    }


}