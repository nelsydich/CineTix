package com.kelompok.cinetix;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Bottom sheet detail menu: pilihan minuman/popcorn, catatan, jumlah, lalu "Add Rp...".
 * Materi:
 * - FRAGMENT: kelas ini adalah BottomSheetDialogFragment.
 * - BUNDLE: id menu dikirim lewat setArguments(bundle) di newInstance().
 */
public class MfoodFoodDetailSheet extends BottomSheetDialogFragment {

    /** Dipanggil ke Activity setelah keranjang berubah, supaya daftar menu dan bar bawah diperbarui. */
    public interface Listener {
        void onCartUpdated();
    }

    public static final String TAG = "mfood_food_detail";
    private static final String ARG_ITEM_ID = "item_id";

    private MfoodMenuItem item;
    private List<MfoodOptionGroup> groups;
    /** Pilihan yang sedang dipilih: satu Set indeks per kelompok. */
    private final List<Set<Integer>> selections = new ArrayList<>();
    /** Ikon radio/checkbox per kelompok, agar mudah diperbarui saat pilihan berubah. */
    private final List<List<ImageView>> selectorViews = new ArrayList<>();
    private int quantity = 1;

    private TextView tvQty;
    private TextView btnAddToCart;
    private EditText etNote;

    /** BUNDLE: cara membuat fragment ini sambil membawa id menu. */
    public static MfoodFoodDetailSheet newInstance(int itemId) {
        Bundle args = new Bundle();
        args.putInt(ARG_ITEM_ID, itemId);
        MfoodFoodDetailSheet sheet = new MfoodFoodDetailSheet();
        sheet.setArguments(args);
        return sheet;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.sheet_mfood_food_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Ambil id menu dari Bundle
        int itemId = getArguments() != null ? getArguments().getInt(ARG_ITEM_ID, -1) : -1;
        item = MfoodMenuData.findById(itemId);
        if (item == null) {
            dismiss();
            return;
        }
        groups = MfoodMenuData.getOptionGroups(itemId);

        // Jika menu sudah ada di keranjang (tombol Edit), isi ulang pilihan, catatan, dan jumlah
        MfoodCartLine existing = MfoodCart.get().getLine(itemId);
        for (int g = 0; g < groups.size(); g++) {
            Set<Integer> chosen = new HashSet<>();
            if (existing != null && g < existing.getSelections().size()) {
                chosen.addAll(existing.getSelections().get(g));
            }
            selections.add(chosen);
        }
        if (existing != null) {
            quantity = existing.getQuantity();
        }

        ((ImageView) view.findViewById(R.id.ivFood)).setImageResource(item.getImageRes());
        ((TextView) view.findViewById(R.id.tvFoodName)).setText(item.getName());
        ((TextView) view.findViewById(R.id.tvFoodPrice)).setText(MfoodUi.rupiah(item.getPrice()));
        ((TextView) view.findViewById(R.id.tvFoodDesc)).setText(item.getDescription());
        view.findViewById(R.id.btnCloseDetail).setOnClickListener(v -> dismiss());

        buildGroups(view.findViewById(R.id.layoutGroups));
        setupNote(view, existing);
        setupQuantity(view);

        btnAddToCart = view.findViewById(R.id.btnAddToCart);
        btnAddToCart.setOnClickListener(v -> saveToCart());

        // Tombol bawah tidak tertutup tombol navigasi HP
        final View bottom = view.findViewById(R.id.layoutDetailBottom);
        final int pad = MfoodUi.dp(requireContext(), 16);
        ViewCompat.setOnApplyWindowInsetsListener(bottom, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(pad, pad, pad, pad + bars.bottom);
            return insets;
        });

        updateAddButton();
    }

    @Override
    public void onStart() {
        super.onStart();
        // Bottom sheet dibuka hampir setinggi layar (sedikit celah di atas seperti aplikasi asli),
        // latar bawaan dibuat transparan agar sudut lengkung layout kita terlihat
        Dialog dialog = getDialog();
        if (dialog == null) return;
        View sheet = dialog.findViewById(com.google.android.material.R.id.design_bottom_sheet);
        if (sheet != null) {
            sheet.setBackgroundColor(Color.TRANSPARENT);
            ViewGroup.LayoutParams params = sheet.getLayoutParams();
            params.height = (int) (getResources().getDisplayMetrics().heightPixels * 0.92f);
            sheet.setLayoutParams(params);
            BottomSheetBehavior<View> behavior = BottomSheetBehavior.from(sheet);
            behavior.setSkipCollapsed(true);
            behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
        }
    }

    /** Membuat tampilan setiap kelompok pilihan (radio untuk wajib, checkbox untuk tambahan). */
    private void buildGroups(LinearLayout container) {
        LayoutInflater inflater = LayoutInflater.from(requireContext());

        for (int g = 0; g < groups.size(); g++) {
            final int groupIndex = g;
            MfoodOptionGroup group = groups.get(g);

            View groupView = inflater.inflate(R.layout.item_mfood_option_group, container, false);
            ((TextView) groupView.findViewById(R.id.tvGroupTitle)).setText(group.getTitle());
            LinearLayout optionsLayout = groupView.findViewById(R.id.layoutGroupOptions);

            List<ImageView> icons = new ArrayList<>();
            for (int i = 0; i < group.getOptions().size(); i++) {
                final int optionIndex = i;
                MfoodOption option = group.getOptions().get(i);

                View row = inflater.inflate(R.layout.item_mfood_option, optionsLayout, false);
                ((TextView) row.findViewById(R.id.tvOptionName)).setText(option.getName());
                ((TextView) row.findViewById(R.id.tvOptionPrice)).setText(option.getPriceLabel());
                icons.add(row.findViewById(R.id.ivOptionSelector));

                row.setOnClickListener(v -> onOptionClicked(groupIndex, optionIndex));
                optionsLayout.addView(row);
            }
            selectorViews.add(icons);
            container.addView(groupView);
        }
        refreshSelectors();
    }

    private void onOptionClicked(int groupIndex, int optionIndex) {
        Set<Integer> chosen = selections.get(groupIndex);
        if (groups.get(groupIndex).isMultiple()) {
            // Checkbox: klik untuk pilih / batal pilih
            if (!chosen.remove(optionIndex)) {
                chosen.add(optionIndex);
            }
        } else {
            // Radio: hanya satu yang terpilih
            chosen.clear();
            chosen.add(optionIndex);
        }
        refreshSelectors();
        updateAddButton();
    }

    private void refreshSelectors() {
        for (int g = 0; g < selectorViews.size(); g++) {
            boolean multiple = groups.get(g).isMultiple();
            List<ImageView> icons = selectorViews.get(g);
            for (int i = 0; i < icons.size(); i++) {
                boolean on = selections.get(g).contains(i);
                int icon;
                if (multiple) {
                    icon = on ? R.drawable.mf_ic_checkbox_on : R.drawable.mf_ic_checkbox_off;
                } else {
                    icon = on ? R.drawable.mf_ic_radio_on : R.drawable.mf_ic_radio_off;
                }
                icons.get(i).setImageResource(icon);
            }
        }
    }

    private void setupNote(View view, MfoodCartLine existing) {
        etNote = view.findViewById(R.id.etNote);
        final TextView tvCount = view.findViewById(R.id.tvNoteCount);
        etNote.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                tvCount.setText(s.length() + "/255");
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });
        if (existing != null) {
            etNote.setText(existing.getNote());
        }
    }

    private void setupQuantity(View view) {
        tvQty = view.findViewById(R.id.tvDetailQty);
        tvQty.setText(String.valueOf(quantity));
        view.findViewById(R.id.btnDetailMinus).setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                tvQty.setText(String.valueOf(quantity));
                updateAddButton();
            }
        });
        view.findViewById(R.id.btnDetailPlus).setOnClickListener(v -> {
            quantity++;
            tvQty.setText(String.valueOf(quantity));
            updateAddButton();
        });
    }

    /** Semua kelompok wajib (radio) sudah dipilih? */
    private boolean isComplete() {
        for (int g = 0; g < groups.size(); g++) {
            if (groups.get(g).isRequired() && selections.get(g).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private int calculateTotal() {
        int extra = 0;
        for (int g = 0; g < groups.size(); g++) {
            for (int index : selections.get(g)) {
                extra += groups.get(g).getOptions().get(index).getExtraPrice();
            }
        }
        return (item.getPrice() + extra) * quantity;
    }

    /** Teks "Add Rp..." selalu mengikuti total; tombol abu-abu (tidak aktif) sampai pilihan wajib lengkap. */
    private void updateAddButton() {
        if (btnAddToCart == null) return;
        boolean complete = isComplete();
        btnAddToCart.setText("Add " + MfoodUi.rupiah(calculateTotal()));
        btnAddToCart.setEnabled(complete);
        btnAddToCart.setBackgroundResource(complete ? R.drawable.mf_bg_btn_white : R.drawable.mf_bg_btn_disabled);
        btnAddToCart.setTextColor(complete ? Color.parseColor("#111111") : Color.parseColor("#9E9E9E"));
    }

    private void saveToCart() {
        if (!isComplete()) return;

        String note = etNote.getText() == null ? "" : etNote.getText().toString();
        MfoodCart.get().putLine(new MfoodCartLine(item.getId(), quantity, selections, note));

        // Beri tahu Activity SEBELUM sheet ditutup (saat fragment masih terhubung ke Activity)
        Context context = getContext();
        if (context instanceof Listener) {
            ((Listener) context).onCartUpdated();
        }
        dismiss();
    }
}
