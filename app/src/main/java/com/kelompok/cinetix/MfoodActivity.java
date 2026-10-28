package com.kelompok.cinetix;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class MfoodActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mfood);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView rvPlaceFood = findViewById(R.id.rv_place_food);
        rvPlaceFood.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        List<String> placeCityData = Arrays.asList("JAKARTA", "BOGOR", "DEPOK", "TANGERANG", "BEKASI");

        rvPlaceFood.setAdapter(new CinemaActivity.CinemaPlaceCityAdapter(placeCityData, (category, position) -> {

        }));

        LinearLayout cinemaContainer =
                findViewById(R.id.cinema_container);

        int horizontalPadding = dpToPx(15);
        int verticalPadding = dpToPx(20);
        int bottomSpacing = dpToPx(12);

        for (Cinema cinema : CinemaData.getCinemas()) {
            TextView item = new TextView(this);

            item.setText(cinema.getName());
            item.setTextColor(Color.WHITE);
            item.setTextSize(16);
            item.setPadding(
                    horizontalPadding,
                    verticalPadding,
                    horizontalPadding,
                    verticalPadding
            );
            item.setBackgroundResource(R.drawable.bg_mfood_place);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT
                    );

            params.bottomMargin = bottomSpacing;

            cinemaContainer.addView(item, params);
        }

    }
    private int dpToPx(int dp) {
        return (int) (dp * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

}