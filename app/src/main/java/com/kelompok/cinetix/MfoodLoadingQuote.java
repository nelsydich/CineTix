package com.kelompok.cinetix;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import java.util.Random;

/**
 * Layar loading kutipan film yang muncul sebentar di antara langkah pemesanan m.food.
 *
 * THREADING: jeda loading dijalankan di background Thread (Thread.sleep),
 * lalu kembali ke UI thread dengan runOnUiThread() untuk menutup loading
 * dan melanjutkan ke langkah berikutnya.
 */
public final class MfoodLoadingQuote {

    private static final long DURATION_MS = 1500;

    private static final String[][] QUOTES = {
            {"“Some people are worth melting for... just maybe not right this second.”", "Frozen, 2013"},
            {"“I never look back, darling! It distracts from the now.”", "The Incredibles, 2004"},
            {"“Any day spent with you is my favorite day. So, today is my new favorite day.”", "Winnie the Pooh, 1977"},
            {"“To infinity and beyond!”", "Toy Story, 1995"},
            {"“Just keep swimming.”", "Finding Nemo, 2003"}
    };

    private MfoodLoadingQuote() { }

    public static void show(final Activity activity, final Runnable next) {
        View view = LayoutInflater.from(activity).inflate(R.layout.dialog_mfood_loading_quote, null);

        String[] quote = QUOTES[new Random().nextInt(QUOTES.length)];
        ((TextView) view.findViewById(R.id.tvQuote)).setText(quote[0]);
        ((TextView) view.findViewById(R.id.tvQuoteSource)).setText(quote[1]);

        // Animasi dua titik (kuning & toska) yang bergeser bergantian
        float shift = MfoodUi.dp(activity, 9);
        final ObjectAnimator yellow = ObjectAnimator.ofFloat(view.findViewById(R.id.dotYellow), "translationX", -shift, shift);
        final ObjectAnimator teal = ObjectAnimator.ofFloat(view.findViewById(R.id.dotTeal), "translationX", shift, -shift);
        for (ObjectAnimator animator : new ObjectAnimator[]{yellow, teal}) {
            animator.setDuration(450);
            animator.setRepeatCount(ValueAnimator.INFINITE);
            animator.setRepeatMode(ValueAnimator.REVERSE);
            animator.start();
        }

        final Dialog dialog = new Dialog(activity, android.R.style.Theme_Translucent_NoTitleBar);
        dialog.setContentView(view);
        dialog.setCancelable(false);
        dialog.setOnDismissListener(d -> {
            yellow.cancel();
            teal.cancel();
        });
        dialog.show();

        // THREADING: tunggu di background thread agar UI tetap lancar (animasi tetap berjalan)
        new Thread(() -> {
            try {
                Thread.sleep(DURATION_MS);
            } catch (InterruptedException e) {
                return;
            }
            // Kembali ke UI thread untuk mengubah tampilan
            activity.runOnUiThread(() -> {
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return; // halaman sudah ditutup, jangan lanjut
                }
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
                next.run();
            });
        }).start();
    }
}
