package com.kelompok.cinetix;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SignupActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText txtFullname = findViewById(R.id.et_signup_fullname);
        EditText txtPhone = findViewById(R.id.et_signup_phone);
        EditText txtEmail = findViewById(R.id.et_signup_email);
        RadioGroup rgGender = findViewById(R.id.rg_signup_gender);

        String regexName = "^[a-zA-Z\\s]+$";
        String regexEmail = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";

        Button next = findViewById(R.id.btn_signUp);

        next.setOnClickListener(v -> {
            String fullname = txtFullname.getText().toString();
            String email = txtEmail.getText().toString();
            String phoneNumber = txtPhone.getText().toString();

            int selectedGenderId = rgGender.getCheckedRadioButtonId();
            String gender = "";

            if (selectedGenderId != -1) {
                RadioButton selectedRb = findViewById(selectedGenderId);
                if (selectedRb != null) {
                    gender = selectedRb.getText().toString();
                }
            }

            if (fullname.isEmpty()) {
                Toast.makeText(this, "Mohon isi nama lengkap anda", Toast.LENGTH_SHORT).show();
                return;
            } else if (!fullname.matches(regexName)) {
                Toast.makeText(this, "Mohon isi nama lengkap anda dengan huruf", Toast.LENGTH_SHORT).show();
                return;
            }

            if (phoneNumber.isEmpty()) {
                Toast.makeText(this, "Mohon isi nomor telepon anda", Toast.LENGTH_SHORT).show();
                return;
            } else if (phoneNumber.length() < 10) {
                Toast.makeText(this, "Nomor telepon tidak boleh kurang dari 10 angka", Toast.LENGTH_SHORT).show();
                return;
            } else if (phoneNumber.length() > 15) {
                Toast.makeText(this, "Nomor telepon tidak boleh lebih dari 15 angka", Toast.LENGTH_SHORT).show();
                return;
            }

            if (email.isEmpty()) {
                Toast.makeText(this, "Mohon isi email anda", Toast.LENGTH_SHORT).show();
                return;
            } else if (!email.matches(regexEmail)) {
                Toast.makeText(this, "Mohon isi email anda dengan benar", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedGenderId == -1 || gender.isEmpty()) {
                Toast.makeText(this, "Mohon pilih gender anda", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, HomeActivity.class);
            startActivity(intent);
        });
    }
}