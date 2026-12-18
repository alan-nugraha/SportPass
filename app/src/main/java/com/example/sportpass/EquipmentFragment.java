package com.example.sportpass;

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

public class EquipmentFragment extends Fragment implements EquipmentAdapter.Listener {
    private EquipmentAdapter adapter;
    private DashboardActivity activity;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_equipment, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        activity = (DashboardActivity) requireActivity();
        boolean admin = activity.isAdmin();

        ((TextView) view.findViewById(R.id.text_title)).setText(
                admin ? R.string.equipment_title_admin : R.string.equipment_title_user);
        ((TextView) view.findViewById(R.id.text_subtitle)).setText(
                admin ? R.string.equipment_subtitle_admin : R.string.equipment_subtitle_user);

        RecyclerView recycler = view.findViewById(R.id.recycler);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new EquipmentAdapter(SportPassData.getEquipment(), admin, this);
        recycler.setAdapter(adapter);
    }

    @Override
    public void onBorrow(Equipment equipment, int position) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(getString(R.string.borrow_title, equipment.getName()))
                .setMessage(getString(R.string.borrow_message,
                        SportPassData.formatRupiah(equipment.getPricePerHour())))
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.borrow, (d, w) -> {
                    Rental rental = SportPassData.borrow(activity.getUsername(), equipment,
                            System.currentTimeMillis());
                    toast(getString(rental == null ? R.string.borrow_failed : R.string.borrow_success,
                            equipment.getName()));
                    adapter.notifyItemChanged(position);
                })
                .show();
    }

    @Override
    public void onAddStock(Equipment equipment, int position) {
        equipment.addStock();
        adapter.notifyItemChanged(position);
    }

    @Override
    public void onRemoveStock(Equipment equipment, int position) {
        if (equipment.removeStock()) {
            adapter.notifyItemChanged(position);
        } else {
            toast(getString(R.string.remove_stock_failed, equipment.getName()));
        }
    }

    private void toast(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }
}
