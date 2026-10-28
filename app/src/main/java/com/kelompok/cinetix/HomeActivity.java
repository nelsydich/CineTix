package com.kelompok.cinetix;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (view, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    view.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        if (savedInstanceState == null) { // tampilan awal fragment
            loadFragment(new HomeHomeFragment());
        }

        setupHeaderClickListeners();
        setupBottomNavigation();
    }

    private void loadFragment(Fragment fragment) { // function panggil fragment
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void setupHeaderClickListeners() {
        View btnSearch = findViewById(R.id.btn_search);

        if (btnSearch != null) {
            btnSearch.setOnClickListener(
                    v -> showToast("Search")
            );
        }
    }

    private void setupBottomNavigation() {
        View navHome = findViewById(R.id.navbar_home);
        View navOrders = findViewById(R.id.navbar_orders);
        View navPromos = findViewById(R.id.navbar_promos);
        View navProfile = findViewById(R.id.navbar_profile);

        if (navHome != null) {
            navHome.setOnClickListener(
                    v -> loadFragment(new HomeHomeFragment())
            );
        }

        if (navOrders != null) {
            navOrders.setOnClickListener(
                    v -> showToast("OrdersFragment belum dibuat")
            );
        }

        if (navPromos != null) {
            navPromos.setOnClickListener(
                    v -> showToast("PromosFragment belum dibuat")
            );
        }

        if (navProfile != null) {
            navProfile.setOnClickListener(
                    v -> loadFragment(new HomeMymtixFragment())
            );
        }
    }
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
