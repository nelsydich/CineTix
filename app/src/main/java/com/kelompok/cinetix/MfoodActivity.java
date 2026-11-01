package com.kelompok.cinetix;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/**
 * Halaman 1 m.food: daftar XXI Café di kota yang dipilih.
 * Materi: Intent + Bundle (membuka MfoodCafeActivity), Threading (Handler untuk loading),
 * dan bottom sheet untuk memilih kota.
 */
public class MfoodActivity extends AppCompatActivity {

    // Key Bundle yang dipakai bersama dengan MfoodCafeActivity
    public static final String EXTRA_CINEMA_ID = "cinema_id";
    public static final String EXTRA_CINEMA_NAME = "cinema_name";

    private static final long LOADING_DELAY_MS = 800;

    private final Handler handler = new Handler(Looper.getMainLooper());

    private String selectedCity = MfoodCinemaData.CITIES[0];

    private TextView tvCity;
    private TextView tvEmpty;
    private TextView tvCartFab;
    private View layoutSkeleton;
    private View btnCartFab;
    private RecyclerView rvCinema;
    private MfoodCinemaAdapter cinemaAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mfood);
        // Ikon status bar berwarna putih karena latar halaman gelap
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(false);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvCity = findViewById(R.id.tvCity);
        tvEmpty = findViewById(R.id.tvEmpty);
        tvCartFab = findViewById(R.id.tvCartFab);
        layoutSkeleton = findViewById(R.id.layoutSkeleton);
        btnCartFab = findViewById(R.id.btnCartFab);
        rvCinema = findViewById(R.id.rvCinema);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnSearch).setOnClickListener(v ->
                Toast.makeText(this, "Cari XXI Café", Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnLocation).setOnClickListener(v ->
                MfoodSheets.showOptions(this, "Select city", MfoodCinemaData.CITIES, selectedCity, city -> {
                    selectedCity = city;
                    tvCity.setText(city);
                    loadCinemas();
                }));

        cinemaAdapter = new MfoodCinemaAdapter(this::openCafe);
        rvCinema.setLayoutManager(new LinearLayoutManager(this));
        rvCinema.setAdapter(cinemaAdapter);

        // Tombol keranjang: kembali ke Café tempat pesanan dibuat
        btnCartFab.setOnClickListener(v -> {
            MfoodCinema cinema = MfoodCinemaData.findById(MfoodCart.get().getCinemaId());
            if (cinema != null) {
                openCafe(cinema);
            }
        });

        loadCinemas();
    }

    /**
     * THREADING: tampilkan skeleton dulu, lalu Handler menjalankan pengisian daftar
     * setelah jeda singkat (seolah-olah data sedang dimuat dari server).
     */
    private void loadCinemas() {
        handler.removeCallbacksAndMessages(null);
        layoutSkeleton.setVisibility(View.VISIBLE);
        rvCinema.setVisibility(View.GONE);
        tvEmpty.setVisibility(View.GONE);

        handler.postDelayed(() -> {
            List<MfoodCinema> cinemas = MfoodCinemaData.getByCity(selectedCity);
            cinemaAdapter.submit(cinemas);
            layoutSkeleton.setVisibility(View.GONE);
            rvCinema.setVisibility(cinemas.isEmpty() ? View.GONE : View.VISIBLE);
            tvEmpty.setVisibility(cinemas.isEmpty() ? View.VISIBLE : View.GONE);
        }, LOADING_DELAY_MS);
    }

    /** INTENT + BUNDLE: kirim id dan nama bioskop ke halaman Café. */
    private void openCafe(MfoodCinema cinema) {
        Bundle bundle = new Bundle();
        bundle.putInt(EXTRA_CINEMA_ID, cinema.getId());
        bundle.putString(EXTRA_CINEMA_NAME, cinema.getName());

        Intent intent = new Intent(this, MfoodCafeActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    private void updateCartFab() {
        MfoodCart cart = MfoodCart.get();
        if (cart.isEmpty()) {
            btnCartFab.setVisibility(View.GONE);
        } else {
            btnCartFab.setVisibility(View.VISIBLE);
            tvCartFab.setText(cart.getTotalItems() + " items");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartFab();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
