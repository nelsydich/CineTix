package com.kelompok.cinetix;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/**
 * Bottom sheet "Choose a pick up time for today" (FRAGMENT).
 * Jam ditampilkan per 15 menit, mulai sekitar 30 menit dari sekarang sampai café tutup.
 */
public class MfoodPickupTimeSheet extends BottomSheetDialogFragment {

    /** Dipanggil ke Activity setelah pengguna menekan Next. */
    public interface Listener {
        void onPickupTimeChosen(String time, boolean pickupNow);
    }

    public static final String TAG = "mfood_pickup_time";

    private final List<String> times = new ArrayList<>();
    private int selectedIndex = 0;

    private RecyclerView rvTime;
    private SwitchCompat switchPickupNow;
    private View layoutTimeWheel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.sheet_mfood_pickup_time, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rvTime = view.findViewById(R.id.rvTime);
        switchPickupNow = view.findViewById(R.id.switchPickupNow);
        layoutTimeWheel = view.findViewById(R.id.layoutTimeWheel);

        view.findViewById(R.id.btnClosePickup).setOnClickListener(v -> dismiss());
        view.findViewById(R.id.btnPickupNext).setOnClickListener(v -> onNextClicked());

        buildTimes();
        setupWheel();

        switchPickupNow.setOnCheckedChangeListener((button, checked) -> updateWheelEnabled());
        // Jika sudah terlalu malam (tidak ada jam tersisa), hanya bisa "Pick up now"
        if (times.isEmpty()) {
            switchPickupNow.setChecked(true);
            switchPickupNow.setEnabled(false);
        }
        updateWheelEnabled();
    }

    @Override
    public void onStart() {
        super.onStart();
        // Latar bawaan bottom sheet dibuat transparan (agar sudut lengkung layout terlihat) dan langsung terbuka penuh
        View sheet = getDialog() == null ? null
                : getDialog().findViewById(com.google.android.material.R.id.design_bottom_sheet);
        if (sheet != null) {
            sheet.setBackgroundColor(Color.TRANSPARENT);
            BottomSheetBehavior<View> behavior = BottomSheetBehavior.from(sheet);
            behavior.setSkipCollapsed(true);
            behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
        }
    }

    /** Daftar jam per 15 menit: dari (sekarang + 30 menit, dibulatkan ke atas) sampai jam tutup café. */
    private void buildTimes() {
        int closeMinutes = 21 * 60;
        MfoodCinema cinema = MfoodCinemaData.findById(MfoodCart.get().getCinemaId());
        if (cinema != null) {
            closeMinutes = parseCloseMinutes(cinema.getHours(), closeMinutes);
        }

        Calendar now = Calendar.getInstance();
        int start = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE) + 30;
        start = ((start + 14) / 15) * 15;

        for (int m = start; m <= closeMinutes; m += 15) {
            times.add(formatMinutes(m));
        }
    }

    /** "11:30 - 21:00" -> 1260 (menit dari tengah malam untuk 21:00). */
    private static int parseCloseMinutes(String hours, int fallback) {
        try {
            String close = hours.split("-")[1].trim();
            String[] parts = close.split(":");
            return Integer.parseInt(parts[0]) * 60 + Integer.parseInt(parts[1]);
        } catch (Exception e) {
            return fallback;
        }
    }

    private static String formatMinutes(int minutes) {
        return String.format(Locale.US, "%02d:%02d", minutes / 60, minutes % 60);
    }

    /** Roda jam: RecyclerView + LinearSnapHelper agar selalu berhenti tepat di satu jam. */
    private void setupWheel() {
        final LinearLayoutManager layoutManager = new LinearLayoutManager(requireContext());
        rvTime.setLayoutManager(layoutManager);
        rvTime.setAdapter(new TimeAdapter());
        new LinearSnapHelper().attachToRecyclerView(rvTime);

        rvTime.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                updateSelectedFromCenter();
            }
        });
    }

    /** Jam yang paling dekat dengan tengah roda menjadi jam terpilih (berwarna toska). */
    private void updateSelectedFromCenter() {
        int center = rvTime.getHeight() / 2;
        int best = selectedIndex;
        int bestDistance = Integer.MAX_VALUE;
        for (int i = 0; i < rvTime.getChildCount(); i++) {
            View child = rvTime.getChildAt(i);
            int childCenter = (child.getTop() + child.getBottom()) / 2;
            int distance = Math.abs(childCenter - center);
            if (distance < bestDistance) {
                bestDistance = distance;
                best = rvTime.getChildAdapterPosition(child);
            }
        }
        if (best != RecyclerView.NO_POSITION && best != selectedIndex) {
            selectedIndex = best;
            for (int i = 0; i < rvTime.getChildCount(); i++) {
                View child = rvTime.getChildAt(i);
                styleTime((TextView) child, rvTime.getChildAdapterPosition(child) == selectedIndex);
            }
        }
    }

    private static void styleTime(TextView textView, boolean selected) {
        textView.setTextColor(selected ? Color.parseColor("#6ED3C7") : Color.parseColor("#CFCFCF"));
        textView.setTextSize(selected ? 20 : 18);
        textView.setTypeface(null, selected ? Typeface.BOLD : Typeface.NORMAL);
    }

    /** Jika "Pick up now" aktif, roda jam dibuat redup dan tidak bisa digeser. */
    private void updateWheelEnabled() {
        boolean now = switchPickupNow.isChecked();
        layoutTimeWheel.setAlpha(now ? 0.4f : 1f);
        rvTime.suppressLayout(now);
    }

    private void onNextClicked() {
        boolean pickupNow = switchPickupNow.isChecked();
        String time;
        if (pickupNow || times.isEmpty()) {
            Calendar now = Calendar.getInstance();
            now.add(Calendar.MINUTE, 15);
            time = formatMinutes(now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE));
            pickupNow = true;
        } else {
            time = times.get(Math.max(0, Math.min(selectedIndex, times.size() - 1)));
        }

        // Beri tahu Activity SEBELUM sheet ditutup (saat fragment masih terhubung ke Activity)
        Context context = getContext();
        if (context instanceof Listener) {
            ((Listener) context).onPickupTimeChosen(time, pickupNow);
        }
        dismiss();
    }

    private class TimeAdapter extends RecyclerView.Adapter<TimeAdapter.Holder> {

        @NonNull
        @Override
        public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_mfood_time, parent, false);
            return new Holder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull Holder holder, int position) {
            holder.tvTime.setText(times.get(position));
            styleTime(holder.tvTime, position == selectedIndex);
        }

        @Override
        public int getItemCount() {
            return times.size();
        }

        class Holder extends RecyclerView.ViewHolder {
            final TextView tvTime;

            Holder(@NonNull View itemView) {
                super(itemView);
                tvTime = (TextView) itemView;
            }
        }
    }
}
