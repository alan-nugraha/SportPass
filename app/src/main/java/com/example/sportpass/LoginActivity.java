package com.example.sportpass;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {
    private TextInputLayout layoutUsername;
    private TextInputLayout layoutPassword;
    private TextInputEditText inputUsername;
    private TextInputEditText inputPassword;
    private Spinner spinnerStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        SystemBars.setup(this, findViewById(R.id.main));

        layoutUsername = findViewById(R.id.layout_username);
        layoutPassword = findViewById(R.id.layout_password);
        inputUsername = findViewById(R.id.input_username);
        inputPassword = findViewById(R.id.input_password);
        spinnerStatus = findViewById(R.id.spinner_status);

        findViewById(R.id.button_primary).setOnClickListener(v -> login());
        findViewById(R.id.button_reset).setOnClickListener(v -> reset());
        findViewById(R.id.link_switch).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void login() {
        String username = text(inputUsername);
        String password = text(inputPassword);
        showError(layoutUsername, username.isEmpty() ? getString(R.string.error_username_empty) : null);
        showError(layoutPassword, password.isEmpty() ? getString(R.string.error_password_empty) : null);
        if (username.isEmpty() || password.isEmpty()) return;

        if (spinnerStatus.getSelectedItemPosition() == 0) {
            Toast.makeText(this, R.string.error_status_empty, Toast.LENGTH_SHORT).show();
            return;
        }
        String status = spinnerStatus.getSelectedItem().toString();

        String name = Accounts.login(username, password, status);
        if (name == null) {
            Toast.makeText(this, R.string.error_login_failed, Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, getString(R.string.login_success, status), Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, DashboardActivity.class);
        intent.putExtra(DashboardActivity.EXTRA_USERNAME, username);
        intent.putExtra(DashboardActivity.EXTRA_NAME, name);
        intent.putExtra(DashboardActivity.EXTRA_STATUS, status);
        startActivity(intent);
        finish();
    }

    private void reset() {
        inputUsername.setText(null);
        inputPassword.setText(null);
        spinnerStatus.setSelection(0);
        showError(layoutUsername, null);
        showError(layoutPassword, null);
        inputUsername.requestFocus();
    }

    private static String text(TextInputEditText input) {
        Editable e = input.getText();
        return e == null ? "" : e.toString().trim();
    }

    private static void showError(TextInputLayout layout, String message) {
        layout.setError(message);
        layout.setErrorEnabled(message != null);
    }
}
