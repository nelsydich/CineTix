package com.kelompok.cinetix;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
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
            LinearLayout linearLayout = new LinearLayout(this);

            linearLayout.setOrientation(LinearLayout.HORIZONTAL);
            linearLayout.setGravity(Gravity.CENTER_VERTICAL);
            linearLayout.setPadding(
                    horizontalPadding,
                    verticalPadding,
                    horizontalPadding,
                    verticalPadding
            );
            linearLayout.setBackgroundResource(R.drawable.bg_mfood_place);


            TextView text = new TextView(this);
            ImageView arrow = new ImageView(this);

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

            cinemaContainer.addView(linearLayout, itemParams);
        }

    }
    private int dpToPx(int dp) {
        return (int) (dp * getResources()
                .getDisplayMetrics().density + 0.5f);
    }

}