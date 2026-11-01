package com.kelompok.cinetix;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter daftar menu di MfoodCafeActivity.
 * Posisi 0 = judul kategori ("Combo"), sisanya = item menu.
 */
public class MfoodMenuAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    public interface MenuActionListener {
        void onAdd(MfoodMenuItem item);
        void onPlus(MfoodMenuItem item);
        void onMinus(MfoodMenuItem item);
        void onEdit(MfoodMenuItem item);
    }

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    private final List<MfoodMenuItem> items = new ArrayList<>();
    private final MenuActionListener listener;
    private String title = "";

    public MfoodMenuAdapter(MenuActionListener listener) {
        this.listener = listener;
    }

    public void submit(String categoryTitle, List<MfoodMenuItem> newItems) {
        title = categoryTitle;
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        return position == 0 ? TYPE_HEADER : TYPE_ITEM;
    }

    @Override
    public int getItemCount() {
        return items.size() + 1;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        if (viewType == TYPE_HEADER) {
            return new HeaderHolder(inflater.inflate(R.layout.item_mfood_menu_header, parent, false));
        }
        return new ItemHolder(inflater.inflate(R.layout.item_mfood_menu, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof HeaderHolder) {
            ((HeaderHolder) holder).tvTitle.setText(title);
            return;
        }

        ItemHolder h = (ItemHolder) holder;
        MfoodMenuItem item = items.get(position - 1);
        int qty = MfoodCart.get().getQuantity(item.getId());

        h.tvName.setText(item.getName());
        h.tvDesc.setText(item.getDescription());
        h.tvPrice.setText(MfoodUi.rupiah(item.getPrice()));
        h.ivMenu.setImageResource(item.getImageRes());

        // Belum di keranjang -> tombol "Add". Sudah di keranjang -> "Edit" dan kontrol jumlah.
        if (qty == 0) {
            h.btnAdd.setVisibility(View.VISIBLE);
            h.layoutQty.setVisibility(View.GONE);
        } else {
            h.btnAdd.setVisibility(View.GONE);
            h.layoutQty.setVisibility(View.VISIBLE);
            h.tvQty.setText(String.valueOf(qty));
        }

        h.btnAdd.setOnClickListener(v -> listener.onAdd(item));
        h.btnPlus.setOnClickListener(v -> listener.onPlus(item));
        h.btnMinus.setOnClickListener(v -> listener.onMinus(item));
        h.btnEdit.setOnClickListener(v -> listener.onEdit(item));

        // Garis pemisah tidak ditampilkan di item terakhir
        h.divider.setVisibility(position == items.size() ? View.INVISIBLE : View.VISIBLE);
    }

    static class HeaderHolder extends RecyclerView.ViewHolder {
        final TextView tvTitle;

        HeaderHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvSectionTitle);
        }
    }

    static class ItemHolder extends RecyclerView.ViewHolder {
        final TextView tvName, tvDesc, tvPrice, btnAdd, btnEdit, btnMinus, btnPlus, tvQty;
        final ImageView ivMenu;
        final View layoutQty, divider;

        ItemHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvMenuName);
            tvDesc = itemView.findViewById(R.id.tvMenuDesc);
            tvPrice = itemView.findViewById(R.id.tvMenuPrice);
            ivMenu = itemView.findViewById(R.id.ivMenu);
            btnAdd = itemView.findViewById(R.id.btnAdd);
            layoutQty = itemView.findViewById(R.id.layoutQty);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnMinus = itemView.findViewById(R.id.btnMinus);
            btnPlus = itemView.findViewById(R.id.btnPlus);
            tvQty = itemView.findViewById(R.id.tvQty);
            divider = itemView.findViewById(R.id.divider);
        }
    }
}
