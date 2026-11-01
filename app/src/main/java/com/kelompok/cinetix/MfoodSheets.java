package com.kelompok.cinetix;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomsheet.BottomSheetDialog;

/** Bottom sheet yang dipakai di fitur m.food. */
public final class MfoodSheets {

    public interface OnOptionSelected {
        void onSelected(String option);
    }

    private MfoodSheets() { }

    /**
     * Bottom sheet daftar pilihan dengan tanda centang pada pilihan aktif.
     * Dipakai untuk "Select city" dan "Select menu category".
     */
    public static void showOptions(Activity activity, String title, String[] options,
                                   String selected, OnOptionSelected callback) {
        BottomSheetDialog dialog = new BottomSheetDialog(activity);
        View view = LayoutInflater.from(activity).inflate(R.layout.sheet_mfood_options, null);

        ((TextView) view.findViewById(R.id.tvSheetTitle)).setText(title);
        view.findViewById(R.id.btnCloseSheet).setOnClickListener(v -> dialog.dismiss());

        LinearLayout container = view.findViewById(R.id.layoutOptions);
        for (String option : options) {
            View row = LayoutInflater.from(activity).inflate(R.layout.item_mfood_sheet_option, container, false);
            TextView tvOption = row.findViewById(R.id.tvOption);
            ImageView ivCheck = row.findViewById(R.id.ivCheck);

            boolean active = option.equals(selected);
            tvOption.setText(option);
            tvOption.setTextColor(active ? Color.parseColor("#6ED3C7") : Color.parseColor("#E0E0E0"));
            ivCheck.setVisibility(active ? View.VISIBLE : View.INVISIBLE);

            row.setOnClickListener(v -> {
                dialog.dismiss();
                callback.onSelected(option);
            });
            container.addView(row);
        }

        dialog.setContentView(view);
        MfoodUi.prepareSheet(dialog);
        dialog.show();
    }

    /** Bottom sheet info bioskop: foto, alamat, telepon, jam, dan tombol "Get directions". */
    public static void showCinemaInfo(Activity activity, MfoodCinema cinema) {
        BottomSheetDialog dialog = new BottomSheetDialog(activity);
        View view = LayoutInflater.from(activity).inflate(R.layout.sheet_mfood_cinema_info, null);

        ((TextView) view.findViewById(R.id.tvSheetTitle)).setText(cinema.getName());
        ((TextView) view.findViewById(R.id.tvCinemaMall)).setText(cinema.getMall());
        ((TextView) view.findViewById(R.id.tvCinemaAddress))
                .setText(cinema.getAddress() + "\nPHONE : " + cinema.getPhone());
        ((TextView) view.findViewById(R.id.tvCinemaHours)).setText(cinema.getHours());
        ((TextView) view.findViewById(R.id.tvCinemaBrand)).setText(cinemaXxiText());

        view.findViewById(R.id.btnCloseSheet).setOnClickListener(v -> dialog.dismiss());
        view.findViewById(R.id.btnDirections).setOnClickListener(v -> {
            // Buka aplikasi peta dengan pencarian nama bioskop
            Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(cinema.getName() + " " + cinema.getMall()));
            try {
                activity.startActivity(new Intent(Intent.ACTION_VIEW, uri));
            } catch (ActivityNotFoundException e) {
                Toast.makeText(activity, "Aplikasi peta tidak ditemukan", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.setContentView(view);
        MfoodUi.prepareSheet(dialog);
        dialog.show();
    }

    /**
     * Bottom sheet konfirmasi sebelum membayar:
     * "Check your order status in m.tix after payment..." dengan tombol Cancel / Yes, I understand.
     */
    public static void showPayConfirm(Activity activity, Runnable onYes) {
        BottomSheetDialog dialog = new BottomSheetDialog(activity);
        View view = LayoutInflater.from(activity).inflate(R.layout.sheet_mfood_pay_confirm, null);
        view.findViewById(R.id.btnPayCancel).setOnClickListener(v -> dialog.dismiss());
        view.findViewById(R.id.btnPayYes).setOnClickListener(v -> {
            dialog.dismiss();
            onYes.run();
        });
        dialog.setContentView(view);
        MfoodUi.prepareSheet(dialog);
        dialog.show();
    }

    /** Bottom sheet "Order details" di halaman Payment: daftar pesanan dan total. */
    public static void showOrderDetails(Activity activity) {
        BottomSheetDialog dialog = new BottomSheetDialog(activity);
        View view = LayoutInflater.from(activity).inflate(R.layout.sheet_mfood_options, null);
        ((TextView) view.findViewById(R.id.tvSheetTitle)).setText("Order details");
        view.findViewById(R.id.btnCloseSheet).setOnClickListener(v -> dialog.dismiss());

        LinearLayout container = view.findViewById(R.id.layoutOptions);
        MfoodCart cart = MfoodCart.get();
        for (MfoodCartLine line : cart.getLines()) {
            MfoodMenuItem item = line.getItem();
            if (item == null) continue;
            View row = LayoutInflater.from(activity).inflate(R.layout.item_mfood_sheet_option, container, false);
            ((TextView) row.findViewById(R.id.tvOption)).setText(
                    line.getQuantity() + "x  " + item.getName() + "   " + MfoodUi.rupiah(line.getLineTotal()));
            row.setClickable(false);
            container.addView(row);
        }
        View totalRow = LayoutInflater.from(activity).inflate(R.layout.item_mfood_sheet_option, container, false);
        TextView total = totalRow.findViewById(R.id.tvOption);
        total.setText("Total payment   " + MfoodUi.rupiah(cart.getTotalPrice()));
        total.setTextColor(Color.parseColor("#6ED3C7"));
        total.setTypeface(null, Typeface.BOLD);
        totalRow.setClickable(false);
        container.addView(totalRow);

        dialog.setContentView(view);
        MfoodUi.prepareSheet(dialog);
        dialog.show();
    }

    /** Tulisan "Cinema XXI": "Cinema" serif miring, "XXI" serif tebal sedikit lebih besar. */
    private static SpannableString cinemaXxiText() {
        SpannableString text = new SpannableString("Cinema XXI");
        text.setSpan(new TypefaceSpan("serif"), 0, text.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        text.setSpan(new StyleSpan(Typeface.ITALIC), 0, 6, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        text.setSpan(new StyleSpan(Typeface.BOLD), 7, 10, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        text.setSpan(new RelativeSizeSpan(1.15f), 7, 10, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return text;
    }
}
