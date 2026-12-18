package com.example.sportpass;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class EquipmentAdapter extends RecyclerView.Adapter<EquipmentAdapter.Holder> {
    public interface Listener {
        void onBorrow(Equipment equipment, int position);
        void onAddStock(Equipment equipment, int position);
        void onRemoveStock(Equipment equipment, int position);
    }

    private final List<Equipment> items;
    private final boolean admin;
    private final Listener listener;

    public EquipmentAdapter(List<Equipment> items, boolean admin, Listener listener) {
        this.items = items;
        this.admin = admin;
        this.listener = listener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_equipment, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        Equipment e = items.get(position);
        h.icon.setImageResource(e.getIconRes());
        h.name.setText(e.getName());
        String price = SportPassData.formatRupiah(e.getPricePerHour());
        h.stock.setText(admin
                ? h.itemView.getContext().getString(R.string.equipment_stock_admin, price, e.getAvailable())
                : h.itemView.getContext().getString(R.string.equipment_stock, price, e.getAvailable(), e.getTotal()));

        h.borrow.setVisibility(admin ? View.GONE : View.VISIBLE);
        h.groupStock.setVisibility(admin ? View.VISIBLE : View.GONE);
        if (admin) {
            h.total.setText(String.valueOf(e.getTotal()));
            h.add.setOnClickListener(v -> listener.onAddStock(e, h.getBindingAdapterPosition()));
            h.remove.setOnClickListener(v -> listener.onRemoveStock(e, h.getBindingAdapterPosition()));
        } else {
            boolean empty = e.getAvailable() == 0;
            h.borrow.setEnabled(!empty);
            h.borrow.setText(empty ? R.string.out_of_stock : R.string.borrow);
            h.borrow.setOnClickListener(v -> listener.onBorrow(e, h.getBindingAdapterPosition()));
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final ImageView icon;
        final TextView name, stock, total;
        final MaterialButton borrow, add, remove;
        final View groupStock;

        Holder(View v) {
            super(v);
            icon = v.findViewById(R.id.image_icon);
            name = v.findViewById(R.id.text_name);
            stock = v.findViewById(R.id.text_stock);
            total = v.findViewById(R.id.text_total);
            borrow = v.findViewById(R.id.button_borrow);
            add = v.findViewById(R.id.button_add);
            remove = v.findViewById(R.id.button_remove);
            groupStock = v.findViewById(R.id.group_stock);
        }
    }
}
