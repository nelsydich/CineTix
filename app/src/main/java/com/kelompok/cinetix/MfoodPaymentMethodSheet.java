package com.kelompok.cinetix;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/**
 * Bottom sheet "Select payment method" (FRAGMENT).
 * THREADING: spinner -> kotak skeleton -> daftar metode, memakai Handler.postDelayed.
 * Untuk tugas ini hanya QRIS yang bisa dipakai; metode lain menampilkan pesan.
 */
public class MfoodPaymentMethodSheet extends BottomSheetDialogFragment {

    public interface Listener {
        void onPaymentMethodChosen(String name, int logoRes);
    }

    public static final String TAG = "mfood_payment_method";

    /** Satu metode: nama, logo, keterangan kecil (boleh kosong), bisa dipakai atau tidak. */
    private static final class Method {
        final String name;
        final int logo;
        final String sub;
        final boolean available;

        Method(String name, int logo, String sub, boolean available) {
            this.name = name;
            this.logo = logo;
            this.sub = sub;
            this.available = available;
        }
    }

    private final Handler handler = new Handler(Looper.getMainLooper());

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.sheet_mfood_payment_method, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(R.id.btnClosePayment).setOnClickListener(v -> dismiss());

        final View progress = view.findViewById(R.id.progressPayment);
        final View skeleton = view.findViewById(R.id.layoutPaymentSkeleton);
        final View list = view.findViewById(R.id.scrollPaymentList);
        buildList(view.findViewById(R.id.layoutPaymentList));

        // THREADING: tampilan bertahap seperti data yang sedang dimuat dari server
        handler.postDelayed(() -> {
            progress.setVisibility(View.GONE);
            skeleton.setVisibility(View.VISIBLE);
        }, 700);
        handler.postDelayed(() -> {
            skeleton.setVisibility(View.GONE);
            list.setVisibility(View.VISIBLE);
        }, 1300);
    }

    @Override
    public void onStart() {
        super.onStart();
        // Hampir setinggi layar, latar bawaan transparan agar sudut lengkung layout terlihat
        View sheet = getDialog() == null ? null
                : getDialog().findViewById(com.google.android.material.R.id.design_bottom_sheet);
        if (sheet != null) {
            sheet.setBackgroundColor(Color.TRANSPARENT);
            ViewGroup.LayoutParams params = sheet.getLayoutParams();
            params.height = (int) (getResources().getDisplayMetrics().heightPixels * 0.85f);
            sheet.setLayoutParams(params);
            BottomSheetBehavior<View> behavior = BottomSheetBehavior.from(sheet);
            behavior.setSkipCollapsed(true);
            behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        handler.removeCallbacksAndMessages(null); // hentikan jeda yang belum berjalan
    }

    private void buildList(LinearLayout container) {
        addMethod(container, new Method("m.tix POINT", R.drawable.logo_mtix_point, "Balance: Rp0", false));

        addSection(container, "E-Wallet");
        addMethod(container, new Method("GoPay", R.drawable.logo_gopay, "Link Now", false));
        addMethod(container, new Method("SAKUKU", R.drawable.logo_sakuku, "Link Now", false));

        addSection(container, "Digital Banking");
        addMethod(container, new Method("Allo Bank", R.drawable.logo_allobank, "Link Now", false));
        addMethod(container, new Method("blu by BCA Digital", R.drawable.logo_blu, "Link Now", false));

        addSection(container, "Other");
        addMethod(container, new Method("QRIS", R.drawable.logo_qris, "", true));

        addSection(container, "Virtual Account");
        addMethod(container, new Method("BCA Virtual Account", R.drawable.logo_bca_va, "", false));
        addMethod(container, new Method("Mandiri Virtual Account", R.drawable.logo_mandiri_va, "", false));

        addSection(container, "Cards");
        addUnsavedCard(container);
    }

    private void addSection(LinearLayout container, String title) {
        TextView tv = new TextView(requireContext());
        tv.setText(title);
        tv.setTextColor(Color.parseColor("#F2F2F2"));
        tv.setTextSize(14);
        tv.setTypeface(null, android.graphics.Typeface.BOLD);
        int pad = MfoodUi.dp(requireContext(), 16);
        tv.setPadding(pad, MfoodUi.dp(requireContext(), 22), pad, MfoodUi.dp(requireContext(), 8));
        container.addView(tv);
    }

    private void addMethod(LinearLayout container, final Method method) {
        View row = LayoutInflater.from(requireContext()).inflate(R.layout.item_mfood_payment_method, container, false);
        ((ImageView) row.findViewById(R.id.ivPaymentLogo)).setImageResource(method.logo);
        ((TextView) row.findViewById(R.id.tvPaymentName)).setText(method.name);

        TextView sub = row.findViewById(R.id.tvPaymentSub);
        if (method.sub.isEmpty()) {
            sub.setVisibility(View.GONE);
        } else {
            sub.setVisibility(View.VISIBLE);
            sub.setText(method.sub);
            // "Link Now" berwarna toska, saldo berwarna abu-abu
            sub.setTextColor(method.sub.startsWith("Link") ? Color.parseColor("#6ED3C7") : Color.parseColor("#9E9E9E"));
        }

        row.setOnClickListener(v -> {
            if (!method.available) {
                Toast.makeText(requireContext(), method.name + " belum tersedia, gunakan QRIS", Toast.LENGTH_SHORT).show();
                return;
            }
            // Beri tahu Activity SEBELUM sheet ditutup
            Context context = getContext();
            if (context instanceof Listener) {
                ((Listener) context).onPaymentMethodChosen(method.name, method.logo);
            }
            dismiss();
        });
        container.addView(row);
    }

    private void addUnsavedCard(LinearLayout container) {
        LinearLayout box = new LinearLayout(requireContext());
        box.setOrientation(LinearLayout.HORIZONTAL);
        box.setGravity(android.view.Gravity.CENTER_VERTICAL);
        box.setBackgroundResource(R.drawable.mf_bg_add_card);
        int pad = MfoodUi.dp(requireContext(), 16);
        box.setPadding(pad, pad, pad, pad);

        ImageView plus = new ImageView(requireContext());
        plus.setImageResource(R.drawable.mf_ic_plus);
        box.addView(plus, new LinearLayout.LayoutParams(MfoodUi.dp(requireContext(), 20), MfoodUi.dp(requireContext(), 20)));

        TextView label = new TextView(requireContext());
        label.setText("Use an unsaved card");
        label.setTextColor(Color.parseColor("#E6E6E6"));
        label.setTextSize(14);
        label.setPadding(MfoodUi.dp(requireContext(), 12), 0, 0, 0);
        box.addView(label);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.setMargins(pad, MfoodUi.dp(requireContext(), 4), pad, 0);
        box.setOnClickListener(v ->
                Toast.makeText(requireContext(), "Kartu belum tersedia, gunakan QRIS", Toast.LENGTH_SHORT).show());
        container.addView(box, params);
    }
}
