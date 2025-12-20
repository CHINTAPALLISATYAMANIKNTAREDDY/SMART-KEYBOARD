package com.smartkeyboard.ime;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView statusText = findViewById(R.id.statusText);
        Button enableButton = findViewById(R.id.enableButton);
        Button selectButton = findViewById(R.id.selectButton);
        Button settingsButton = findViewById(R.id.settingsButton);

        // Enable Keyboard Button
        enableButton.setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS);
            startActivity(intent);
        });

        // Select Keyboard Button
        selectButton.setOnClickListener(v -> {
            InputMethodManager imeManager = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (imeManager != null) {
                imeManager.showInputMethodPicker();
            }
        });

        // Settings Button
        settingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, SettingsActivity.class);
            startActivity(intent);
        });

        updateStatus(statusText);
    }

    @Override
    protected void onResume() {
        super.onResume();
        TextView statusText = findViewById(R.id.statusText);
        updateStatus(statusText);
    }

    private void updateStatus(TextView statusText) {
        InputMethodManager imeManager = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        String packageName = getPackageName();
        
        boolean isEnabled = false;
        if (imeManager != null) {
            isEnabled = imeManager.getEnabledInputMethodList().stream()
                    .anyMatch(info -> info.getPackageName().equals(packageName));
        }

        if (isEnabled) {
            statusText.setText("✓ Smart Keyboard is Enabled!\n\nTap 'Select Keyboard' to activate it.");
            statusText.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            statusText.setText("⚠ Please enable Smart Keyboard first");
            statusText.setTextColor(getResources().getColor(android.R.color.holo_orange_dark));
        }
    }
}
