package com.example.sportpass;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RentalAdapter extends RecyclerView.Adapter<RentalAdapter.Holder> {
    public interface Listener {
        void onReturn(Rental rental);
    }

    private final SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
    private final List<Rental> items;
    private final boolean admin;
    private final Listener listener;

    public RentalAdapter(List<Rental> items, boolean admin, Listener listener) {
        this.items = items;
        this.admin = admin;
        this.listener = listener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rental, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        Rental r = items.get(position);
        Context c = h.itemView.getContext();
        h.icon.setImageResource(r.getEquipment().getIconRes());
        h.name.setText(r.getEquipment().getName());
        h.meta.setText(c.getString(R.string.rental_meta, r.getUsername(),
                timeFormat.format(new Date(r.getStartMillis()))));

        boolean active = r.isActive();
        h.status.setText(active ? c.getString(R.string.rental_active)
                : c.getString(R.string.rental_done, SportPassData.formatRupiah(r.getCost())));
        h.status.getBackground().mutate().setTint(ContextCompat.getColor(c,
                active ? R.color.chip_warning : R.color.chip_neutral));
        h.status.setTextColor(ContextCompat.getColor(c,
                active ? R.color.on_chip_warning : R.color.on_chip_neutral));

        h.returnButton.setVisibility(admin && active ? View.VISIBLE : View.GONE);
        h.returnButton.setOnClickListener(v -> listener.onReturn(r));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final ImageView icon;
        final TextView name, meta, status;
        final View returnButton;

        Holder(View v) {
            super(v);
            icon = v.findViewById(R.id.image_icon);
            name = v.findViewById(R.id.text_name);
            meta = v.findViewById(R.id.text_meta);
            status = v.findViewById(R.id.chip_status);
            returnButton = v.findViewById(R.id.button_return);
        }
    }
}
