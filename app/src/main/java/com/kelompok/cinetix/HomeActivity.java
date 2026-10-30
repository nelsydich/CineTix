package com.kelompok.cinetix;

import android.graphics.Color;
import android.os.Bundle;
//import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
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

        setupBottomNavigation();
    }

    private void loadFragment(Fragment fragment) { // function panggil fragment
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void setupBottomNavigation() {
        LinearLayout navHome = findViewById(R.id.navbar_home);
        LinearLayout navOrders = findViewById(R.id.navbar_orders);
        LinearLayout navPromos = findViewById(R.id.navbar_promos);
        LinearLayout navProfile = findViewById(R.id.navbar_profile);

        selectNavbar(0);

        if (navHome != null) {
            navHome.setOnClickListener(
                    v -> {
                        loadFragment(new HomeHomeFragment());
                        selectNavbar(0);
                    }
            );
        }

        if (navOrders != null) {
            navOrders.setOnClickListener(
                    v -> {
                        showToast("OrdersFragment belum dibuat");
                        selectNavbar(1);
                    }
            );
        }

        if (navPromos != null) {
            navPromos.setOnClickListener(
                    v -> {
                        showToast("PromosFragment belum dibuat");
                        selectNavbar(2);
                    }
            );
        }

        if (navProfile != null) {
            navProfile.setOnClickListener(
                    v -> {
                        loadFragment(new HomeMymtixFragment());
                        selectNavbar(3);
                    }
            );
        }
    }

    private void selectNavbar(int selected) {
        int[] imageIds = {
                R.id.imageView5,
                R.id.imageView6,
                R.id.imageView7,
                R.id.imageView8,
        };

        int[] textIds = {
                R.id.home_navbar,
                R.id.orders_navbar,
                R.id.promos_navbar,
                R.id.profile_navbar,
        };

        int[] icons ={
                R.drawable.home_icon,
                R.drawable.order_icon,
                R.drawable.promo_icon,
                R.drawable.profile_icon,
        };

        int[] filledIcons ={
                R.drawable.home_filled_icon,
                R.drawable.order_filled_icon,
                R.drawable.promo_filled_icon,
                R.drawable.profile_filled_icon,
        };

        int activeColor = Color.parseColor("#17C3B2");
        int inactiveColor = Color.parseColor("#B0AEAE");

        for (int i = 0; i < imageIds.length; i++) {
            ImageView image = findViewById(imageIds[i]);
            TextView text = findViewById((textIds[i]));

            if (i == selected) {
                image.setImageResource(filledIcons[i]);
                image.setColorFilter(activeColor);
                text.setTextColor(activeColor);
            } else {
                image.setImageResource(icons[i]);
                image.setColorFilter(inactiveColor);
                text.setTextColor(inactiveColor);
            }
        }
    }
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
