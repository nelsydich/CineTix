package com.kelompok.cinetix;

import android.content.Context;
import android.graphics.Color;
import android.view.View;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/** Fungsi bantu kecil yang dipakai bersama oleh halaman-halaman m.food. */
public final class MfoodUi {

    private MfoodUi() { }

    public static int dp(Context context, int value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }

    /** 48000 -> "Rp48.000" */
    public static String rupiah(int amount) {
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(Locale.US);
        symbols.setGroupingSeparator('.');
        DecimalFormat format = new DecimalFormat("#,###", symbols);
        return "Rp" + format.format(amount);
    }

    /**
     * Membuat latar bawaan bottom sheet transparan, supaya yang terlihat adalah latar gelap
     * bersudut lengkung dari layout kita sendiri, lalu langsung dibuka penuh.
     */
    public static void prepareSheet(final BottomSheetDialog dialog) {
        dialog.setOnShowListener(d -> {
            View sheet = dialog.findViewById(com.google.android.material.R.id.design_bottom_sheet);
            if (sheet != null) {
                sheet.setBackgroundColor(Color.TRANSPARENT);
                BottomSheetBehavior.from(sheet).setState(BottomSheetBehavior.STATE_EXPANDED);
                BottomSheetBehavior.from(sheet).setSkipCollapsed(true);
            }
        });
    }
}
