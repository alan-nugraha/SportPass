package com.example.sportpass;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        DashboardActivity activity = (DashboardActivity) requireActivity();
        boolean admin = activity.isAdmin();

        ((TextView) view.findViewById(R.id.text_name)).setText(activity.getName());
        ((TextView) view.findViewById(R.id.text_status)).setText(activity.getStatus());

        TextView chip = view.findViewById(R.id.chip_access);
        chip.setText(admin ? R.string.access_full : R.string.access_limited);
        chip.getBackground().mutate().setTint(ContextCompat.getColor(requireContext(),
                admin ? R.color.chip_primary : R.color.chip_warning));
        chip.setTextColor(ContextCompat.getColor(requireContext(),
                admin ? R.color.on_chip_primary : R.color.on_chip_warning));

        int active = SportPassData.countActive(admin ? null : activity.getUsername());
        ((TextView) view.findViewById(R.id.text_stat_active)).setText(
                getString(admin ? R.string.stat_active_admin : R.string.stat_active_user, active));
        ((TextView) view.findViewById(R.id.text_stat_available)).setText(
                getString(R.string.stat_available, SportPassData.totalAvailable()));

        ((TextView) view.findViewById(R.id.text_access_info)).setText(
                admin ? R.string.access_info_admin : R.string.access_info_user);

        bindFeature(view, R.id.feature_equipment, R.drawable.ic_inventory_2,
                admin ? R.string.feature_manage_equipment : R.string.feature_catalog,
                v -> activity.openTab(R.id.nav_equipment));
        bindFeature(view, R.id.feature_rentals, R.drawable.ic_assignment,
                admin ? R.string.feature_rentals : R.string.feature_my_rentals,
                v -> activity.openTab(R.id.nav_rentals));
        bindFeature(view, R.id.feature_help, R.drawable.ic_help_outline,
                R.string.feature_help,
                v -> showDialog(R.string.feature_help,
                        getString(admin ? R.string.help_admin : R.string.help_user)));

        int[] adminOnly = {R.id.feature_report, R.id.feature_low_stock, R.id.feature_visitors};
        if (!admin) {
            for (int id : adminOnly) view.findViewById(id).setVisibility(View.GONE);
            return;
        }
        bindFeature(view, R.id.feature_report, R.drawable.ic_bar_chart,
                R.string.feature_report, v -> showReport());
        bindFeature(view, R.id.feature_low_stock, R.drawable.ic_warning_amber,
                R.string.feature_low_stock, v -> showLowStock());
        bindFeature(view, R.id.feature_visitors, R.drawable.ic_group,
                R.string.feature_visitors, v -> showVisitors());
    }

    private static void bindFeature(View root, int id, int icon, int title, View.OnClickListener click) {
        View card = root.findViewById(id);
        ((ImageView) card.findViewById(R.id.feature_icon)).setImageResource(icon);
        ((TextView) card.findViewById(R.id.feature_title)).setText(title);
        card.setOnClickListener(click);
    }

    private void showReport() {
        List<Rental> all = SportPassData.getRentals(null);
        int active = SportPassData.countActive(null);
        showDialog(R.string.feature_report, getString(R.string.report_body,
                SportPassData.getEquipment().size(),
                SportPassData.totalUnits(),
                active,
                all.size() - active,
                SportPassData.formatRupiah(SportPassData.totalIncome())));
    }

    private void showLowStock() {
        List<String> lines = new ArrayList<>();
        for (Equipment e : SportPassData.getLowStock()) {
            lines.add(getString(R.string.low_stock_item, e.getName(), e.getAvailable(), e.getTotal()));
        }
        showDialog(R.string.feature_low_stock,
                lines.isEmpty() ? getString(R.string.low_stock_none) : TextUtils.join("\n", lines));
    }

    private void showVisitors() {
        List<String> lines = new ArrayList<>();
        for (String u : SportPassData.getVisitors()) lines.add("• @" + u);
        showDialog(R.string.feature_visitors,
                lines.isEmpty() ? getString(R.string.visitors_none) : TextUtils.join("\n", lines));
    }

    private void showDialog(int title, String message) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton(R.string.close, null)
                .show();
    }
}
