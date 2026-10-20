package com.kelompok.cinetix;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private ViewPager2 viewPager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setContentView(R.layout.activity_home);

        viewPager = findViewById(R.id.viewPager);

        // Masukkan data gambar (simulasi resource drawable)
        List<Integer> posterList = new ArrayList<>();
        posterList.add(R.drawable.poster_1);
        posterList.add(R.drawable.poster_2);
        posterList.add(R.drawable.poster_3);

        PosterAdapter adapter = new PosterAdapter(posterList);
        viewPager.setAdapter(adapter);

        // Pengaturan agar halaman terasa mulus
        viewPager.setOffscreenPageLimit(3);
        viewPager.getChildAt(0).setOverScrollMode(RecyclerView.OVER_SCROLL_NEVER);

        // Menambahkan efek animasi pergerakan (Zoom untuk item di tengah)
        CompositePageTransformer transformer = new CompositePageTransformer();
        transformer.addTransformer(new MarginPageTransformer(40));
        transformer.addTransformer((page, position) -> {
            float v = 1 - Math.abs(position);
            // Mengatur skala tinggi/besar kartu saat di tengah
            page.setScaleY(0.85f + v * 0.15f);
        });

        viewPager.setPageTransformer(transformer);
    }
}