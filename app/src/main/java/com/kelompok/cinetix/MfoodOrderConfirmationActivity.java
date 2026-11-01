package com.kelompok.cinetix;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Halaman 3 m.food: "Order confirmation".
 * Materi: Bundle (menerima nama bioskop & jam ambil dari MfoodCafeActivity, lalu mengirim
 * data pembayaran ke MfoodPaymentActivity), Fragment (bottom sheet metode pembayaran),
 * Threading (loading kutipan film sebelum halaman Payment).
 */
public class MfoodOrderConfirmationActivity extends AppCompatActivity implements MfoodPaymentMethodSheet.Listener {

    public static final String EXTRA_CINEMA_NAME = "cinema_name";
    public static final String EXTRA_PICKUP_TIME = "pickup_time";

    private LinearLayout layoutOrderLines;
    private TextView tvTotalPayment;
    private String cinemaName;
    private String pickupTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mfood_order_confirmation);
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(false);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // BUNDLE: data dari halaman Café
        Bundle extras = getIntent().getExtras();
        cinemaName = MfoodCart.get().getCinemaName();
        pickupTime = MfoodCart.get().getPickupTime();
        if (extras != null) {
            cinemaName = extras.getString(EXTRA_CINEMA_NAME, cinemaName);
            pickupTime = extras.getString(EXTRA_PICKUP_TIME, pickupTime);
        }

        String today = new SimpleDateFormat("EEE, MMM d yyyy", Locale.ENGLISH).format(new Date());
        ((TextView) findViewById(R.id.tvPickupPlace)).setText("Self pickup at " + cinemaName);
        ((TextView) findViewById(R.id.tvPickupTime)).setText("Pick up on " + today + ", " + pickupTime);

        layoutOrderLines = findViewById(R.id.layoutOrderLines);
        tvTotalPayment = findViewById(R.id.tvTotalPayment);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnVoucher).setOnClickListener(v ->
                Toast.makeText(this, "Belum ada voucher yang tersedia", Toast.LENGTH_SHORT).show());
        findViewById(R.id.btnPaymentMethod).setOnClickListener(v -> openPaymentMethods());
        findViewById(R.id.btnConfirmContinue).setOnClickListener(v -> {
            if (!MfoodCart.get().hasPayment()) {
                Toast.makeText(this, "Pilih metode pembayaran terlebih dahulu", Toast.LENGTH_SHORT).show();
                openPaymentMethods();
                return;
            }
            // Konfirmasi -> loading kutipan film (Threading) -> halaman Payment
            MfoodSheets.showPayConfirm(this, () -> MfoodLoadingQuote.show(this, this::openPayment));
        });

        renderOrder();
        renderPaymentMethod();
    }

    /** FRAGMENT: bottom sheet "Select payment method". */
    private void openPaymentMethods() {
        if (getSupportFragmentManager().findFragmentByTag(MfoodPaymentMethodSheet.TAG) != null) return;
        new MfoodPaymentMethodSheet().show(getSupportFragmentManager(), MfoodPaymentMethodSheet.TAG);
    }

    /** Dipanggil MfoodPaymentMethodSheet setelah metode dipilih. */
    @Override
    public void onPaymentMethodChosen(String name, int logoRes) {
        MfoodCart.get().setPayment(name, logoRes);
        renderPaymentMethod();
    }

    /** Pita metode bayar: ikon kartu + teks oranye jika belum dipilih, logo + nama jika sudah. */
    private void renderPaymentMethod() {
        MfoodCart cart = MfoodCart.get();
        ImageView logo = findViewById(R.id.ivPaymentLogo);
        TextView name = findViewById(R.id.tvPaymentMethod);
        if (cart.hasPayment()) {
            logo.setImageResource(cart.getPaymentLogoRes());
            name.setText(cart.getPaymentName());
            name.setTextColor(0xFF9E9E9E);
        } else {
            logo.setImageResource(R.drawable.mf_ic_card);
            name.setText("Select Payment Method");
            name.setTextColor(0xFFF2B705);
        }
    }

    /** INTENT + BUNDLE: kirim data pembayaran ke halaman Payment. */
    private void openPayment() {
        Bundle bundle = new Bundle();
        bundle.putInt(MfoodPaymentActivity.EXTRA_TOTAL, MfoodCart.get().getTotalPrice());
        bundle.putString(MfoodPaymentActivity.EXTRA_METHOD, MfoodCart.get().getPaymentName());
        bundle.putString(MfoodPaymentActivity.EXTRA_CINEMA_NAME, cinemaName);
        bundle.putString(MfoodPaymentActivity.EXTRA_PICKUP_TIME, pickupTime);

        Intent intent = new Intent(this, MfoodPaymentActivity.class);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /** Tampilkan semua pesanan di keranjang beserta pilihan, catatan, harga, dan jumlah. */
    private void renderOrder() {
        MfoodCart cart = MfoodCart.get();
        if (cart.isEmpty()) {
            // Semua pesanan dihapus: kembali ke halaman Café
            finish();
            return;
        }

        layoutOrderLines.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);
        List<MfoodCartLine> lines = cart.getLines();

        for (int i = 0; i < lines.size(); i++) {
            final MfoodCartLine line = lines.get(i);
            MfoodMenuItem item = line.getItem();
            if (item == null) continue;

            View row = inflater.inflate(R.layout.item_mfood_order_line, layoutOrderLines, false);
            ((TextView) row.findViewById(R.id.tvLineName)).setText(item.getName());
            ((TextView) row.findViewById(R.id.tvLinePrice)).setText(MfoodUi.rupiah(line.getLineTotal()));
            ((TextView) row.findViewById(R.id.tvLineQty)).setText(String.valueOf(line.getQuantity()));

            LinearLayout details = row.findViewById(R.id.layoutLineDetails);
            for (String label : line.getChosenOptionLabels()) {
                details.addView(detailText(label, false));
            }
            String note = line.getNote().isEmpty() ? "-" : line.getNote();
            details.addView(detailText("Notes: " + note, true));

            row.findViewById(R.id.btnLineMinus).setOnClickListener(v -> {
                cart.decrease(line.getItemId());
                renderOrder();
            });
            row.findViewById(R.id.btnLinePlus).setOnClickListener(v -> {
                cart.increase(line.getItemId());
                renderOrder();
            });

            // Garis pemisah tidak ditampilkan di pesanan terakhir
            row.findViewById(R.id.lineDivider).setVisibility(i == lines.size() - 1 ? View.GONE : View.VISIBLE);
            layoutOrderLines.addView(row);
        }

        tvTotalPayment.setText(MfoodUi.rupiah(cart.getTotalPrice()));
    }

    private TextView detailText(String text, boolean isNote) {
        TextView textView = new TextView(this);
        textView.setText(text);
        textView.setTextColor(0xFFCFCFCF);
        textView.setTextSize(isNote ? 15 : 14);
        textView.setPadding(0, 0, 0, MfoodUi.dp(this, 3));
        return textView;
    }
}
