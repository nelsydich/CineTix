package com.kelompok.cinetix;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;
import java.util.Random;

/**
 * Halaman 4 m.food: "Payment" dengan QRIS.
 * Materi:
 * - BUNDLE: menerima total, metode, nama bioskop, dan jam ambil.
 * - THREADING: hitung mundur 5 menit berjalan di background Thread, setiap detik
 *   memperbarui teks lewat runOnUiThread(). Thread dihentikan di onDestroy().
 */
public class MfoodPaymentActivity extends AppCompatActivity {

    public static final String EXTRA_TOTAL = "total_payment";
    public static final String EXTRA_METHOD = "payment_method";
    public static final String EXTRA_CINEMA_NAME = "cinema_name";
    public static final String EXTRA_PICKUP_TIME = "pickup_time";

    private static final int PAYMENT_SECONDS = 5 * 60;

    private TextView tvCountdown;
    private Thread countdownThread;
    private volatile boolean finishedPayment = false;

    private int total;
    private String cinemaName;
    private String pickupTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mfood_payment);
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(false);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // BUNDLE: data dari halaman Order confirmation
        Bundle extras = getIntent().getExtras();
        total = MfoodCart.get().getTotalPrice();
        String method = "QRIS";
        cinemaName = MfoodCart.get().getCinemaName();
        pickupTime = MfoodCart.get().getPickupTime();
        if (extras != null) {
            total = extras.getInt(EXTRA_TOTAL, total);
            method = extras.getString(EXTRA_METHOD, method);
            cinemaName = extras.getString(EXTRA_CINEMA_NAME, cinemaName);
            pickupTime = extras.getString(EXTRA_PICKUP_TIME, pickupTime);
        }

        tvCountdown = findViewById(R.id.tvCountdown);
        ((TextView) findViewById(R.id.tvPayTotal)).setText(MfoodUi.rupiah(total));
        ((TextView) findViewById(R.id.tvPayWithName)).setText(method);
        if (MfoodCart.get().hasPayment()) {
            ((ImageView) findViewById(R.id.ivPayWithLogo)).setImageResource(MfoodCart.get().getPaymentLogoRes());
        }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnOrderDetails).setOnClickListener(v -> MfoodSheets.showOrderDetails(this));
        findViewById(R.id.btnDownloadQr).setOnClickListener(v ->
                Toast.makeText(this, "QR code berhasil diunduh (simulasi)", Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnCopyTotal).setOnClickListener(v -> copyTotal());
        setupAccordion(R.id.btnToggleInfo, R.id.tvInfoBody, R.id.ivInfoArrow);
        setupAccordion(R.id.btnToggleHowTo, R.id.tvHowToBody, R.id.ivHowToArrow);

        // Check status -> loading kutipan film (Threading) -> pembayaran berhasil
        findViewById(R.id.btnCheckStatus).setOnClickListener(v ->
                MfoodLoadingQuote.show(this, this::showPaymentSuccess));

        startCountdown();
    }

    /** THREADING: hitung mundur di background thread, UI diperbarui lewat runOnUiThread(). */
    private void startCountdown() {
        countdownThread = new Thread(() -> {
            for (int remaining = PAYMENT_SECONDS; remaining >= 0; remaining--) {
                final String text = String.format(Locale.US, "%02d:%02d", remaining / 60, remaining % 60);
                runOnUiThread(() -> tvCountdown.setText(text));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    return; // halaman ditutup atau pembayaran selesai
                }
            }
            runOnUiThread(this::showPaymentExpired);
        });
        countdownThread.start();
    }

    private void stopCountdown() {
        if (countdownThread != null) {
            countdownThread.interrupt();
        }
    }

    private void setupAccordion(int headerId, int bodyId, int arrowId) {
        final View body = findViewById(bodyId);
        final ImageView arrow = findViewById(arrowId);
        findViewById(headerId).setOnClickListener(v -> {
            boolean open = body.getVisibility() == View.VISIBLE;
            body.setVisibility(open ? View.GONE : View.VISIBLE);
            arrow.setImageResource(open ? R.drawable.mf_ic_chevron_down : R.drawable.mf_ic_chevron_up);
        });
    }

    private void copyTotal() {
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard != null) {
            clipboard.setPrimaryClip(ClipData.newPlainText("Total payment", String.valueOf(total)));
            Toast.makeText(this, "Total payment disalin", Toast.LENGTH_SHORT).show();
        }
    }

    private void showPaymentSuccess() {
        if (finishedPayment || isFinishing()) return;
        finishedPayment = true;
        stopCountdown();

        String code = randomOrderCode();
        String message = "Pick up your order at " + cinemaName + " at " + pickupTime
                + ".\nShow this order code at the XXI Café counter.";
        showResultDialog(true, "Payment successful", message, code, "Back to m.food");
    }

    private void showPaymentExpired() {
        if (finishedPayment || isFinishing() || isDestroyed()) return;
        finishedPayment = true;
        showResultDialog(false, "Payment time is up",
                "Your order was cancelled because the payment was not completed in time.", null, "OK");
    }

    private void showResultDialog(boolean success, String title, String message, String code, String button) {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_mfood_payment_result, null);
        ((TextView) view.findViewById(R.id.tvResultTitle)).setText(title);
        ((TextView) view.findViewById(R.id.tvResultMessage)).setText(message);
        ((TextView) view.findViewById(R.id.btnResultOk)).setText(button);

        TextView tvCode = view.findViewById(R.id.tvResultCode);
        if (code == null) {
            tvCode.setVisibility(View.GONE);
        } else {
            tvCode.setText(code);
        }
        if (!success) {
            view.findViewById(R.id.layoutResultIcon).setBackgroundResource(R.drawable.mf_bg_circle_info);
            ((ImageView) view.findViewById(R.id.ivResultIcon)).setImageResource(R.drawable.mf_ic_info_large);
        }

        final Dialog dialog = new Dialog(this, android.R.style.Theme_Translucent_NoTitleBar);
        dialog.setContentView(view);
        dialog.setCancelable(false);
        view.findViewById(R.id.btnResultOk).setOnClickListener(v -> {
            dialog.dismiss();
            if (success) {
                MfoodCart.get().clear();
            }
            backToMfood();
        });
        dialog.show();
    }

    /** Kembali ke daftar XXI Café dan tutup halaman Café, konfirmasi, dan Payment. */
    private void backToMfood() {
        Intent intent = new Intent(this, MfoodActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }

    private static String randomOrderCode() {
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder("MF");
        for (int i = 0; i < 4; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopCountdown();
    }
}
