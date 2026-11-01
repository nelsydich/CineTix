package com.kelompok.cinetix;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;

import java.util.Arrays;
import java.util.List;

/**
 * Halaman 2 m.food: menu XXI Café untuk satu bioskop.
 * Materi: Bundle (menerima data bioskop), Threading (banner bergeser otomatis dengan Handler),
 * Fragment (MfoodFoodDetailSheet untuk detail menu, MfoodPickupTimeSheet untuk jam ambil).
 */
public class MfoodCafeActivity extends AppCompatActivity implements MfoodFoodDetailSheet.Listener, MfoodPickupTimeSheet.Listener {

    private static final long BANNER_INTERVAL_MS = 3000;

    private final Handler bannerHandler = new Handler(Looper.getMainLooper());

    private MfoodCinema cinema;
    private String selectedCategory = MfoodMenuData.CATEGORIES[0];

    private ViewPager2 bannerPager;
    private RecyclerView rvCategory;
    private RecyclerView rvMenu;
    private View layoutCartBar;
    private TextView tvCartCount;
    private TextView tvCartTotal;

    private MfoodCategoryAdapter categoryAdapter;
    private MfoodMenuAdapter menuAdapter;

    private int bottomInset = 0;

    /** THREADING: Runnable yang menggeser banner ke halaman berikutnya setiap 3 detik. */
    private final Runnable bannerRunnable = new Runnable() {
        @Override
        public void run() {
            RecyclerView.Adapter<?> adapter = bannerPager.getAdapter();
            if (adapter != null && adapter.getItemCount() > 1) {
                int next = (bannerPager.getCurrentItem() + 1) % adapter.getItemCount();
                bannerPager.setCurrentItem(next, true);
            }
            bannerHandler.postDelayed(this, BANNER_INTERVAL_MS);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mfood_cafe);
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(false);

        if (!readCinemaFromBundle()) {
            Toast.makeText(this, "Bioskop tidak ditemukan", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        bannerPager = findViewById(R.id.bannerPager);
        rvCategory = findViewById(R.id.rvCategory);
        rvMenu = findViewById(R.id.rvMenu);
        layoutCartBar = findViewById(R.id.layoutCartBar);
        tvCartCount = findViewById(R.id.tvCartCount);
        tvCartTotal = findViewById(R.id.tvCartTotal);

        setupInsets();
        setupHeader();
        setupBanner();
        setupCategories();
        setupMenu();

        // Continue -> loading kutipan film (Threading) -> bottom sheet pilih jam ambil
        findViewById(R.id.btnContinue).setOnClickListener(v -> {
            if (MfoodCart.get().isEmpty()) return;
            MfoodLoadingQuote.show(this, this::openPickupTime);
        });
    }

    /** FRAGMENT: bottom sheet "Choose a pick up time for today". */
    private void openPickupTime() {
        if (getSupportFragmentManager().findFragmentByTag(MfoodPickupTimeSheet.TAG) != null) return;
        new MfoodPickupTimeSheet().show(getSupportFragmentManager(), MfoodPickupTimeSheet.TAG);
    }

    /**
     * Dipanggil MfoodPickupTimeSheet setelah tombol Next ditekan.
     * Loading kutipan film lagi, lalu buka halaman Order confirmation dengan INTENT + BUNDLE.
     */
    @Override
    public void onPickupTimeChosen(String time, boolean pickupNow) {
        MfoodCart.get().setPickup(time, pickupNow);
        MfoodLoadingQuote.show(this, () -> {
            Bundle bundle = new Bundle();
            bundle.putString(MfoodOrderConfirmationActivity.EXTRA_CINEMA_NAME, cinema.getName());
            bundle.putString(MfoodOrderConfirmationActivity.EXTRA_PICKUP_TIME, time);

            Intent intent = new Intent(this, MfoodOrderConfirmationActivity.class);
            intent.putExtras(bundle);
            startActivity(intent);
        });
    }

    /** BUNDLE: ambil id bioskop yang dikirim MfoodActivity. */
    private boolean readCinemaFromBundle() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return false;
        }
        int cinemaId = extras.getInt(MfoodActivity.EXTRA_CINEMA_ID, -1);
        cinema = MfoodCinemaData.findById(cinemaId);
        if (cinema == null) {
            return false;
        }

        // Satu keranjang hanya untuk satu bioskop
        boolean cleared = MfoodCart.get().setCinema(cinema.getId(), cinema.getName());
        if (cleared) {
            Toast.makeText(this, "Keranjang dari bioskop sebelumnya dikosongkan", Toast.LENGTH_SHORT).show();
        }
        return true;
    }

    /**
     * Foto kafe tampil sampai ke belakang status bar, jadi jarak status bar
     * hanya diberikan ke toolbar (tombol back/search) dan ke bar keranjang di bawah.
     */
    private void setupInsets() {
        final Toolbar toolbar = findViewById(R.id.toolbar);
        final int toolbarHeight = MfoodUi.dp(this, 72);
        final int pad = MfoodUi.dp(this, 16);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            toolbar.setPadding(0, bars.top, 0, 0);
            ViewGroup.LayoutParams params = toolbar.getLayoutParams();
            params.height = toolbarHeight + bars.top;
            toolbar.setLayoutParams(params);

            bottomInset = bars.bottom;
            layoutCartBar.setPadding(pad, pad, pad, pad + bars.bottom);
            updateCartBar();
            return insets;
        });
    }

    private void setupHeader() {
        ((TextView) findViewById(R.id.tvCinemaName)).setText(cinema.getName());
        ((TextView) findViewById(R.id.tvCinemaHours)).setText(cinema.getHours());

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnSearch).setOnClickListener(v ->
                Toast.makeText(this, "Cari menu", Toast.LENGTH_SHORT).show());
        findViewById(R.id.cardCinemaInfo).setOnClickListener(v ->
                MfoodSheets.showCinemaInfo(this, cinema));
    }

    private void setupBanner() {
        List<Integer> banners = Arrays.asList(
                R.drawable.mfood_promo_1,
                R.drawable.mfood_promo_2,
                R.drawable.mfood_promo_3
        );
        bannerPager.setAdapter(new BannerAdapter(banners));
        bannerPager.setOffscreenPageLimit(2);

        CompositePageTransformer transformer = new CompositePageTransformer();
        transformer.addTransformer(new MarginPageTransformer(MfoodUi.dp(this, 12)));
        bannerPager.setPageTransformer(transformer);

        // Saat pengguna menggeser banner sendiri, timer otomatis diulang dari awal
        bannerPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrollStateChanged(int state) {
                if (state == ViewPager2.SCROLL_STATE_DRAGGING) {
                    restartBannerTimer();
                }
            }
        });
    }

    private void restartBannerTimer() {
        if (bannerPager == null) return; // activity ditutup sebelum selesai dibuat
        bannerHandler.removeCallbacks(bannerRunnable);
        bannerHandler.postDelayed(bannerRunnable, BANNER_INTERVAL_MS);
    }

    private void setupCategories() {
        categoryAdapter = new MfoodCategoryAdapter(MfoodMenuData.CATEGORIES, selectedCategory, this::selectCategory);
        rvCategory.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvCategory.setAdapter(categoryAdapter);

        findViewById(R.id.btnFilter).setOnClickListener(v ->
                MfoodSheets.showOptions(this, "Select menu category",
                        MfoodMenuData.CATEGORIES, selectedCategory, this::selectCategory));
    }

    private void setupMenu() {
        menuAdapter = new MfoodMenuAdapter(new MfoodMenuAdapter.MenuActionListener() {
            @Override
            public void onAdd(MfoodMenuItem item) {
                openFoodDetail(item);
            }

            @Override
            public void onPlus(MfoodMenuItem item) {
                MfoodCart.get().increase(item.getId());
                refreshMenuAndCart();
            }

            @Override
            public void onMinus(MfoodMenuItem item) {
                MfoodCart.get().decrease(item.getId());
                refreshMenuAndCart();
            }

            @Override
            public void onEdit(MfoodMenuItem item) {
                openFoodDetail(item);
            }
        });

        rvMenu.setLayoutManager(new LinearLayoutManager(this));
        rvMenu.setAdapter(menuAdapter);
        menuAdapter.submit(selectedCategory, MfoodMenuData.getByCategory(selectedCategory));
    }

    /** FRAGMENT + BUNDLE: buka bottom sheet detail menu dengan membawa id menu. */
    private void openFoodDetail(MfoodMenuItem item) {
        // Cegah sheet terbuka dua kali jika tombol ditekan cepat berulang
        if (getSupportFragmentManager().findFragmentByTag(MfoodFoodDetailSheet.TAG) != null) return;
        MfoodFoodDetailSheet.newInstance(item.getId())
                .show(getSupportFragmentManager(), MfoodFoodDetailSheet.TAG);
    }

    /** Dipanggil MfoodFoodDetailSheet setelah menu disimpan ke keranjang. */
    @Override
    public void onCartUpdated() {
        refreshMenuAndCart();
    }

    private void selectCategory(String category) {
        selectedCategory = category;
        categoryAdapter.setSelected(category);
        rvCategory.smoothScrollToPosition(categoryAdapter.indexOf(category));
        menuAdapter.submit(category, MfoodMenuData.getByCategory(category));
        rvMenu.scrollToPosition(0);
    }

    private void refreshMenuAndCart() {
        menuAdapter.notifyDataSetChanged();
        updateCartBar();
    }

    /** Bar bawah "x item selected" + total + Continue, hanya muncul jika keranjang berisi. */
    private void updateCartBar() {
        if (layoutCartBar == null) return;

        MfoodCart cart = MfoodCart.get();
        boolean hasItems = !cart.isEmpty();
        layoutCartBar.setVisibility(hasItems ? View.VISIBLE : View.GONE);

        if (hasItems) {
            int count = cart.getTotalItems();
            tvCartCount.setText(count + (count == 1 ? " item selected" : " items selected"));
            tvCartTotal.setText(MfoodUi.rupiah(cart.getTotalPrice()));
        }

        // Beri ruang di bawah daftar supaya item terakhir tidak tertutup bar keranjang
        int extra = hasItems ? MfoodUi.dp(this, 150) : MfoodUi.dp(this, 24);
        rvMenu.setPadding(0, 0, 0, extra + bottomInset);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (menuAdapter != null) {
            refreshMenuAndCart();
        }
        restartBannerTimer();
    }

    @Override
    protected void onPause() {
        super.onPause();
        bannerHandler.removeCallbacks(bannerRunnable);
    }
}
