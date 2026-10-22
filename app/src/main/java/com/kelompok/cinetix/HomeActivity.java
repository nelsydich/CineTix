package com.kelompok.cinetix;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private ViewPager2 bannerPager;
    private LinearLayout bannerIndicator;
    private BannerAdapter bannerAdapter;

    // THREADING: Handler dan Runnable untuk fitur auto-slide promo banner di UI Thread
    private final Handler bannerHandler = new Handler(Looper.getMainLooper());
    private final Runnable bannerRunnable = new Runnable() {
        @Override
        public void run() {
            if (bannerAdapter != null && bannerAdapter.getItemCount() > 0) {
                int currentItem = bannerPager.getCurrentItem();
                int nextItem = (currentItem + 1) % bannerAdapter.getItemCount();
                bannerPager.setCurrentItem(nextItem, true);
            }
        }
    };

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

        // Inisialisasi Promo Banner Slider
        bannerPager = findViewById(R.id.bannerPager);
        bannerIndicator = findViewById(R.id.bannerIndicator);

        List<Integer> bannerList = new ArrayList<>();
        bannerList.add(R.drawable.poster_1);
        bannerList.add(R.drawable.poster_2);
        bannerList.add(R.drawable.poster_3);

        bannerAdapter = new BannerAdapter(bannerList);
        bannerPager.setAdapter(bannerAdapter);

        setupBannerIndicators(bannerList.size());

        bannerPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                updateBannerIndicator(position);
                // THREADING: Reset timer auto-slide saat halaman berubah/digeser manual pengguna
                resetAutoScroll();
            }
        });

        // Inisialisasi Carousel Film Now Playing
        viewPager = findViewById(R.id.viewPager);
        List<Movie> nowPlayingList = MovieData.getNowPlaying();

        PosterAdapter adapter = new PosterAdapter(nowPlayingList, movie -> {
            Toast.makeText(HomeActivity.this, "Detail film: " + movie.getTitle(), Toast.LENGTH_SHORT).show();
            // TODO: ganti dengan Intent ke MovieDetailActivity + kirim movie id lewat Bundle
        });
        viewPager.setAdapter(adapter);

        viewPager.setOffscreenPageLimit(3);
        viewPager.getChildAt(0).setOverScrollMode(RecyclerView.OVER_SCROLL_NEVER);

        CompositePageTransformer transformer = new CompositePageTransformer();
        transformer.addTransformer(new MarginPageTransformer(40));
        transformer.addTransformer((page, position) -> {
            float v = 1 - Math.abs(position);
            page.setScaleY(0.85f + v * 0.15f);
        });
        viewPager.setPageTransformer(transformer);

        // BAGIAN 1: Coming Soon
        RecyclerView rvComingSoon = findViewById(R.id.rvComingSoon);
        if (rvComingSoon != null) {
            rvComingSoon.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            ComingSoonAdapter comingSoonAdapter = new ComingSoonAdapter(MovieData.getComingSoon(), movie ->
                    showToast("Segera tayang: " + movie.getTitle())
            );
            rvComingSoon.setAdapter(comingSoonAdapter);
        }

        View btnSeeAllComingSoon = findViewById(R.id.btnSeeAllComingSoon);
        if (btnSeeAllComingSoon != null) {
            btnSeeAllComingSoon.setOnClickListener(v -> showToast("Semua film segera tayang"));
        }

        // BAGIAN 2: Promos for a great time
        RecyclerView rvPromo = findViewById(R.id.rvPromo);
        if (rvPromo != null) {
            rvPromo.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            PromoAdapter promoAdapter = new PromoAdapter(getDummyPromos(), promo ->
                    showToast(promo.getTitle())
            );
            rvPromo.setAdapter(promoAdapter);
        }

        View btnSeeAllPromo = findViewById(R.id.btnSeeAllPromo);
        if (btnSeeAllPromo != null) {
            btnSeeAllPromo.setOnClickListener(v -> showToast("Semua promo"));
        }

        // BAGIAN 3: Get tasty snacks at m.food
        View btnOrderFood = findViewById(R.id.btnOrderFood);
        if (btnOrderFood != null) {
            btnOrderFood.setOnClickListener(v -> showToast("m.food"));
        }

        // BAGIAN 4: Experience our studios!
        RecyclerView rvStudio = findViewById(R.id.rvStudio);
        if (rvStudio != null) {
            rvStudio.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            StudioAdapter studioAdapter = new StudioAdapter(getDummyStudios(), studio ->
                    showToast(studio.getName())
            );
            rvStudio.setAdapter(studioAdapter);
        }

        // Setup event listener untuk tombol dasar & menu
        setupClickListeners();
    }

    private List<Promo> getDummyPromos() {
        List<Promo> promos = new ArrayList<>();
        // TODO: ganti dengan gambar asli (promo_1, promo_2, promo_3) jika sudah tersedia
        promos.add(new Promo("Promo Buy 1 Get 1 Free", R.drawable.poster_1));
        promos.add(new Promo("Diskon 50% m.food Combo", R.drawable.poster_2));
        promos.add(new Promo("Cashback 30% dengan m.tix Pay", R.drawable.poster_3));
        return promos;
    }

    private List<Studio> getDummyStudios() {
        List<Studio> studios = new ArrayList<>();
        // TODO: ganti dengan gambar asli (studio_premiere, studio_imax, studio_dolby) jika sudah tersedia
        studios.add(new Studio(
                "The Premiere Studio",
                "Enjoy premium facilities and services from reclining seats to exceptional dine-in menus.",
                R.drawable.poster_1
        ));
        studios.add(new Studio(
                "IMAX Studio",
                "Enjoy fully immersive movie watching with crystal clear images and powerful sound.",
                R.drawable.poster_2
        ));
        studios.add(new Studio(
                "Dolby Atmos Studio",
                "Feel every sound moving around you with Dolby Atmos technology.",
                R.drawable.poster_3
        ));
        return studios;
    }

    private void setupClickListeners() {
        // Ikon Search
        View btnSearch = findViewById(R.id.imageView13);
        if (btnSearch != null) {
            btnSearch.setOnClickListener(v -> showToast("Search"));
        }

        // 4 Menu Utama
        View btnCinema = findViewById(R.id.btnCinema);
        if (btnCinema != null) {
            btnCinema.setOnClickListener(v -> showToast("Cinema"));
        }

        View btnMovies = findViewById(R.id.btnMovies);
        if (btnMovies != null) {
            btnMovies.setOnClickListener(v -> showToast("Movies"));
        }

        View btnFood = findViewById(R.id.btnFood);
        if (btnFood != null) {
            btnFood.setOnClickListener(v -> showToast("m.food"));
        }

        View btnPrivateBooking = findViewById(R.id.btnPrivateBooking);
        if (btnPrivateBooking != null) {
            btnPrivateBooking.setOnClickListener(v -> showToast("Private Booking"));
        }

        // See All Now Playing
        TextView tvSeeAll = findViewById(R.id.textView23);
        if (tvSeeAll != null) {
            tvSeeAll.setOnClickListener(v -> showToast("See all"));
        }

        // Bottom Navigation
        View navHome = findViewById(R.id.navHome);
        if (navHome != null) {
            navHome.setOnClickListener(v -> showToast("Home"));
        }

        View navOrders = findViewById(R.id.navOrders);
        if (navOrders != null) {
            navOrders.setOnClickListener(v -> showToast("My orders"));
        }

        View navPromos = findViewById(R.id.navPromos);
        if (navPromos != null) {
            navPromos.setOnClickListener(v -> showToast("Promos"));
        }

        View navProfile = findViewById(R.id.navProfile);
        if (navProfile != null) {
            navProfile.setOnClickListener(v -> showToast("My m.tix"));
        }
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    // THREADING: Memulai auto-slide di onResume() saat activity aktif
    @Override
    protected void onResume() {
        super.onResume();
        startAutoScroll();
    }

    // THREADING: Menghentikan auto-slide di onPause() untuk mencegah memory leak saat activity tidak aktif
    @Override
    protected void onPause() {
        super.onPause();
        stopAutoScroll();
    }

    private void startAutoScroll() {
        stopAutoScroll();
        bannerHandler.postDelayed(bannerRunnable, 3000);
    }

    private void stopAutoScroll() {
        bannerHandler.removeCallbacks(bannerRunnable);
    }

    private void resetAutoScroll() {
        stopAutoScroll();
        startAutoScroll();
    }

    private void setupBannerIndicators(int count) {
        bannerIndicator.removeAllViews();
        for (int i = 0; i < count; i++) {
            ImageView dot = new ImageView(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(dpToPx(8), dpToPx(8));
            params.setMargins(dpToPx(4), 0, dpToPx(4), 0);
            dot.setLayoutParams(params);
            dot.setImageResource(i == 0 ? R.drawable.indicator_dot_active : R.drawable.indicator_dot_inactive);
            bannerIndicator.addView(dot);
        }
    }

    private void updateBannerIndicator(int position) {
        int childCount = bannerIndicator.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageView dot = (ImageView) bannerIndicator.getChildAt(i);
            if (dot != null) {
                dot.setImageResource(i == position ? R.drawable.indicator_dot_active : R.drawable.indicator_dot_inactive);
            }
        }
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}
