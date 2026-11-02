package com.kelompok.cinetix;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class HomeHomeFragment extends Fragment {

    private ViewPager2 viewPager;
    private ViewPager2 bannerPager;
    private BannerAdapter bannerAdapter;

    private final Handler bannerHandler =
            new Handler(Looper.getMainLooper());

    private final Runnable bannerRunnable = new Runnable() {
        @Override
        public void run() {
            if (bannerPager != null
                    && bannerAdapter != null
                    && bannerAdapter.getItemCount() > 0) {

                int currentItem = bannerPager.getCurrentItem();
                int nextItem = (currentItem + 1)
                        % bannerAdapter.getItemCount();

                bannerPager.setCurrentItem(nextItem, true);
                bannerHandler.postDelayed(this, 3000);
            }
        }
    };

    public HomeHomeFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_home_home,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        setupBanner(view);
        setupNowPlaying(view);
        setupComingSoon(view);
        setupPromos(view);
        setupFood(view);
        setupStudios(view);
        setupClickListeners(view);

    }

    private void setupBanner(View root) {
        bannerPager = root.findViewById(R.id.bannerPager);

        List<Integer> bannerList = BannerData.getBanners();

        bannerAdapter = new BannerAdapter(bannerList);
        bannerPager.setAdapter(bannerAdapter);

        setupBannerIndicators(bannerList.size());

        bannerPager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {
                    @Override
                    public void onPageSelected(int position) {
                        resetAutoScroll();
                    }
                }
        );
    }

    private void setupNowPlaying(View root) {
        viewPager = root.findViewById(R.id.viewPager);

        List<Movie> movies = MovieData.getNowPlaying();

        PosterAdapter adapter = new PosterAdapter(movies, movie ->
                showToast("Detail film: " + movie.getTitle())
        );

        viewPager.setAdapter(adapter);
        viewPager.setOffscreenPageLimit(3);

        View child = viewPager.getChildAt(0);
        if (child != null) {
            child.setOverScrollMode(View.OVER_SCROLL_NEVER);
        }

        CompositePageTransformer transformer =
                new CompositePageTransformer();

        transformer.addTransformer(new MarginPageTransformer(40));
        transformer.addTransformer((page, position) -> {
            float v = 1 - Math.abs(position);
            page.setScaleY(0.85f + v * 0.15f);
        });

        viewPager.setPageTransformer(transformer);
    }

    private void setupComingSoon(View root) {
        RecyclerView rv = root.findViewById(R.id.rvComingSoon);

        rv.setLayoutManager(new LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
        ));

        ComingSoonAdapter adapter = new ComingSoonAdapter(
                MovieData.getComingSoon(),
                movie -> showToast("Segera tayang: " + movie.getTitle())
        );

        rv.setAdapter(adapter);
    }

    private void setupPromos(View root) {
        RecyclerView rv = root.findViewById(R.id.rvPromo);

        rv.setLayoutManager(new LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
        ));

       List<Promo> promosData = PromoData.getPromos();

        PromoAdapter adapter = new PromoAdapter(
                promosData,
                promo -> showToast(promo.getTitle())
        );

        rv.setAdapter(adapter);
    }

    private void setupFood(View root) {
        View btn = root.findViewById(R.id.btnOrderFood);

        btn.setOnClickListener(v -> showToast("m.food"));
    }

    private void setupStudios(View root) {
        RecyclerView rv = root.findViewById(R.id.rvStudio);

        rv.setLayoutManager(new LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
        ));

        List<Studio> studiosData = StudioData.getStudios();

        StudioAdapter adapter = new StudioAdapter(
                studiosData,
                studio -> showToast(studio.getName())
        );

        rv.setAdapter(adapter);
    }

    private void setupClickListeners(View root) {
        root.findViewById(R.id.btnCinema)
                .setOnClickListener(v -> {
                    Intent intent = new Intent(requireActivity(), CinemaActivity.class);
                    startActivity(intent);
                });

        root.findViewById(R.id.btnMovies)
                .setOnClickListener(v -> {
                    Intent intent = new Intent(requireActivity(), MoviesActivity.class);
                    startActivity(intent);
                });

        root.findViewById(R.id.btnFood)
                .setOnClickListener(v -> {
                    Intent intent = new Intent(requireActivity(), MfoodActivity.class);
                    startActivity(intent);
                });

        root.findViewById(R.id.btnPrivateBooking)
                .setOnClickListener(v -> showToast("Private Booking Hasn't Finish"));

        root.findViewById(R.id.btnSeeAllNowPlaying)
                .setOnClickListener(v -> {
                    Intent intent = new Intent(requireActivity(), MoviesActivity.class);
                    startActivity(intent);
                });

        root.findViewById(R.id.btnSeeAllComingSoon)
                .setOnClickListener(
                        v -> {
                            Intent intent = new Intent(requireActivity(), MoviesActivity.class);
                            startActivity(intent);
                        }
                );

        root.findViewById(R.id.btnSeeAllPromo)
                .setOnClickListener(v -> showToast("Semua promo"));

        root.findViewById(R.id.btn_search)
                .setOnClickListener(v -> {
                    Intent intent = new Intent(requireActivity(), SearchActivity.class);
                    startActivity(intent);
                });
    }

    private void setupBannerIndicators(int count) {

        for (int i = 0; i < count; i++) {
            ImageView dot = new ImageView(requireContext());

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(dpToPx(8), dpToPx(8));

            params.setMargins(dpToPx(4), 0, dpToPx(4), 0);
            dot.setLayoutParams(params);

            dot.setImageResource(
                    i == 0
                            ? R.drawable.indicator_dot_active
                            : R.drawable.indicator_dot_inactive
            );

        }
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources()
                .getDisplayMetrics().density);
    }

    private void showToast(String message) {
        Toast.makeText(
                requireContext(),
                message,
                Toast.LENGTH_SHORT
        ).show();
    }

    private void startAutoScroll() {
        bannerHandler.removeCallbacks(bannerRunnable);

        if (bannerPager != null && bannerAdapter != null
                && bannerAdapter.getItemCount() > 1) {
            bannerHandler.postDelayed(bannerRunnable, 3000);
        }
    }

    private void stopAutoScroll() {
        bannerHandler.removeCallbacks(bannerRunnable);
    }

    private void resetAutoScroll() {
        startAutoScroll();
    }

    @Override
    public void onResume() {
        super.onResume();
        startAutoScroll();
    }

    @Override
    public void onPause() {
        stopAutoScroll();
        super.onPause();
    }

    @Override
    public void onDestroyView() {
        stopAutoScroll();

        if (bannerPager != null) {
            bannerPager.setAdapter(null);
            bannerPager = null;
        }

        if (viewPager != null) {
            viewPager.setAdapter(null);
            viewPager = null;
        }

        bannerAdapter = null;

        super.onDestroyView();
    }

}