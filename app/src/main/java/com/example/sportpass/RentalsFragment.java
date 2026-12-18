package com.example.sportpass;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;
import java.util.List;

public class RentalsFragment extends Fragment implements RentalAdapter.Listener {
    private final List<Rental> rentals = new ArrayList<>();
    private RentalAdapter adapter;
    private TextView summary;
    private TextView empty;
    private String filterUser;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_rentals, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        DashboardActivity activity = (DashboardActivity) requireActivity();
        boolean admin = activity.isAdmin();
        filterUser = admin ? null : activity.getUsername();

        ((TextView) view.findViewById(R.id.text_title)).setText(
                admin ? R.string.rentals_title_admin : R.string.rentals_title_user);
        summary = view.findViewById(R.id.text_subtitle);
        empty = view.findViewById(R.id.text_empty);

        RecyclerView recycler = view.findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new RentalAdapter(rentals, admin, this);
        recycler.setAdapter(adapter);
        refresh();
    }

    @SuppressLint("NotifyDataSetChanged")
    private void refresh() {
        rentals.clear();
        rentals.addAll(SportPassData.getRentals(filterUser));
        adapter.notifyDataSetChanged();
        int active = SportPassData.countActive(filterUser);
        summary.setText(getString(R.string.rentals_summary, active, rentals.size() - active));
        empty.setVisibility(rentals.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onReturn(Rental rental) {
        long now = System.currentTimeMillis();
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.return_title)
                .setMessage(getString(R.string.return_message,
                        rental.getEquipment().getName(),
                        rental.getUsername(),
                        Rental.billedHours(now - rental.getStartMillis()),
                        SportPassData.formatRupiah(rental.costIfReturnedAt(now))))
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.confirm_return, (d, w) -> {
                    SportPassData.returnRental(rental, now);
                    Toast.makeText(requireContext(),
                            getString(R.string.return_success, rental.getEquipment().getName()),
                            Toast.LENGTH_SHORT).show();
                    refresh();
                })
                .show();
    }
}
