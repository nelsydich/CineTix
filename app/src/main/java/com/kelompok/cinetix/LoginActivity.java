package com.kelompok.cinetix;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView signUpButton = findViewById(R.id.tv_sign_up);
        EditText phoneNumber = findViewById(R.id.et_phone_number);
        Button loginButton = findViewById(R.id.btn_login_login);

        signUpButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, SignupActivity.class);
            startActivity(intent);
        });

        loginButton.setOnClickListener(v -> {

            if (phoneNumber.length() == 0) {
                Toast.makeText(this, "Mohon mengisi nomor telepon pada field yang tersedia", Toast.LENGTH_SHORT).show();
                return;
            }
            if (phoneNumber.length() < 10) {
                Toast.makeText(this, "Nomor telepon tidak boleh kurang dari 10 angkat", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, HomeActivity.class);
            startActivity(intent);
        });

        ImageView backButton = findViewById(R.id.back_button_login);
        backButton.setOnClickListener(v -> {
            finish();
        });


    }
}