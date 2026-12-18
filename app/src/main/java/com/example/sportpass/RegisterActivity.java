package com.example.sportpass;

import android.os.Bundle;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        SystemBars.setup(this, findViewById(R.id.main));

        TextInputEditText inputUsername = findViewById(R.id.input_username);
        TextInputEditText inputPassword = findViewById(R.id.input_password);
        Spinner spinnerStatus = findViewById(R.id.spinner_status);

        findViewById(R.id.button_reset).setOnClickListener(v -> {
            inputUsername.setText(null);
            inputPassword.setText(null);
            spinnerStatus.setSelection(0);
        });
        findViewById(R.id.link_switch).setOnClickListener(v -> finish());
    }
}
