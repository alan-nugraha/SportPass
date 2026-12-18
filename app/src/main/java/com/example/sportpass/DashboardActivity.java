package com.example.sportpass;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class DashboardActivity extends AppCompatActivity {
    public static final String EXTRA_USERNAME = "extra_username";
    public static final String EXTRA_NAME = "extra_name";
    public static final String EXTRA_STATUS = "extra_status";

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        SystemBars.setup(this, findViewById(R.id.main));

        ((TextView) findViewById(R.id.text_avatar)).setText(Accounts.initials(getName()));
        ((TextView) findViewById(R.id.text_header_name)).setText(
                getString(R.string.hello, getName().trim().split("\\s+")[0]));
        findViewById(R.id.button_logout).setOnClickListener(v -> confirmLogout());

        bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            Fragment fragment;
            if (id == R.id.nav_equipment) {
                fragment = new EquipmentFragment();
            } else if (id == R.id.nav_rentals) {
                fragment = new RentalsFragment();
            } else {
                fragment = new HomeFragment();
            }
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
            return true;
        });
        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_home);
        }
    }

    void openTab(int menuId) {
        bottomNav.setSelectedItemId(menuId);
    }

    String getUsername() { return getIntent().getStringExtra(EXTRA_USERNAME); }
    String getName() { return getIntent().getStringExtra(EXTRA_NAME); }
    String getStatus() { return getIntent().getStringExtra(EXTRA_STATUS); }

    boolean isAdmin() {
        return Accounts.ADMIN.equals(getStatus());
    }

    private void confirmLogout() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.logout)
                .setMessage(R.string.logout_confirm)
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.logout, (d, w) -> {
                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .show();
    }
}
