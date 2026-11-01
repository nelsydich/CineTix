package com.kelompok.cinetix;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.NumberPicker;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomsheet.BottomSheetDialog;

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

        EditText txtBirthDate = findViewById(R.id.et_signup_birth_date);

        txtBirthDate.setOnClickListener(v -> {
            showDatePicker();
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
            String birthDate = txtBirthDate.getText().toString();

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

            if (birthDate.isEmpty()) {
                Toast.makeText(this, "Mohon isi tanggal lahir anda", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, HomeActivity.class);
            startActivity(intent);
        });

        ImageView backButton = findViewById(R.id.back_button_signup);
        backButton.setOnClickListener(v -> {
            finish();
        });
    }

    private void showDatePicker() {
        BottomSheetDialog dialog = new BottomSheetDialog(this);

        View view = getLayoutInflater().inflate(
                R.layout.item_signup_dialog_date_of_birth, null
        );

        dialog.setContentView(view);

        NumberPicker dayPicker = view.findViewById(R.id.picker_day);
        NumberPicker monthPicker = view.findViewById(R.id.picker_month);
        NumberPicker yearPicker = view.findViewById(R.id.picker_year);

        ImageView btnBack = view.findViewById(R.id.btn_date_back);
        Button btnNext = view.findViewById(R.id.btn_date_next);

        String[] months = {
                "January", "February", "March", "April",
                "May", "June", "July", "August",
                "September", "October", "November", "December"
        };

        int currentYear = java.time.LocalDate.now().getYear();

        // Setup year
        yearPicker.setMinValue(currentYear - 100);
        yearPicker.setMaxValue(currentYear);
        yearPicker.setValue(currentYear - 18);

        // Setup month
        monthPicker.setMinValue(1);
        monthPicker.setMaxValue(12);
        monthPicker.setDisplayedValues(months);
        monthPicker.setValue(1);

        // Setup day
        dayPicker.setMinValue(1);
        dayPicker.setMaxValue(31);
        dayPicker.setValue(1);

        // Update jumlah hari sesuai bulan dan tahun
        Runnable updateDays = () -> {

            int year = yearPicker.getValue();
            int month = monthPicker.getValue();

            int maxDays = java.time.YearMonth.of(year, month)
                    .lengthOfMonth();

            int currentDay = dayPicker.getValue();

            dayPicker.setMaxValue(maxDays);

            if (currentDay > maxDays) {
                dayPicker.setValue(maxDays);
            }
        };

        monthPicker.setOnValueChangedListener(
                (picker, oldValue, newValue) -> updateDays.run()
        );

        yearPicker.setOnValueChangedListener(
                (picker, oldValue, newValue) -> updateDays.run()
        );

        // Tombol back
        btnBack.setOnClickListener(v -> dialog.dismiss());

        // Tombol Next
        btnNext.setOnClickListener(v -> {

            int day = dayPicker.getValue();
            int month = monthPicker.getValue();
            int year = yearPicker.getValue();

            java.time.LocalDate selectedDate =
                    java.time.LocalDate.of(year, month, day);

            String formattedDate = selectedDate.format(
                    java.time.format.DateTimeFormatter.ofPattern(
                            "dd MMMM yyyy",
                            java.util.Locale.ENGLISH
                    )
            );

            EditText etBirthDate = findViewById(R.id.et_signup_birth_date);
            etBirthDate.setText(formattedDate);

            dialog.dismiss();
        });

        dialog.setOnShowListener(d -> {

            com.google.android.material.bottomsheet.BottomSheetDialog bottomSheet =
                    (com.google.android.material.bottomsheet.BottomSheetDialog) d;

            View bottomSheetView = bottomSheet.findViewById(
                    com.google.android.material.R.id.design_bottom_sheet
            );

            if (bottomSheetView != null) {
                com.google.android.material.bottomsheet.BottomSheetBehavior<View>
                        behavior =
                        com.google.android.material.bottomsheet.BottomSheetBehavior
                                .from(bottomSheetView);

                behavior.setState(
                        com.google.android.material.bottomsheet.BottomSheetBehavior
                                .STATE_EXPANDED
                );

                behavior.setSkipCollapsed(true);
            }
        });

        dialog.show();

    }
}