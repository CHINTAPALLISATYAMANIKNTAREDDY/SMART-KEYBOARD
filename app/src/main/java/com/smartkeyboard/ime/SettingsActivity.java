package com.smartkeyboard.ime;

import android.os.Bundle;
import android.widget.Switch;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;

public class SettingsActivity extends AppCompatActivity {

    private SharedPreferences prefs;
    private Switch hapticFeedbackSwitch;
    private Switch soundFeedbackSwitch;
    private Switch autoTranslateSwitch;
    private Switch darkThemeSwitch;
    private Switch ttsEnabledSwitch;
    private Switch transliterationSwitch;
    private Switch autoSendSwitch;
    private EditText apiKeyInput;
    private Button saveButton;
    private Button manageShortcutsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        prefs = getSharedPreferences("keyboard_settings", MODE_PRIVATE);

        hapticFeedbackSwitch = findViewById(R.id.hapticFeedbackSwitch);
        soundFeedbackSwitch = findViewById(R.id.soundFeedbackSwitch);
        autoTranslateSwitch = findViewById(R.id.autoTranslateSwitch);
        darkThemeSwitch = findViewById(R.id.darkThemeSwitch);
        ttsEnabledSwitch = findViewById(R.id.ttsEnabledSwitch);
        transliterationSwitch = findViewById(R.id.transliterationSwitch);
        autoSendSwitch = findViewById(R.id.autoSendSwitch);
        apiKeyInput = findViewById(R.id.apiKeyInput);
        saveButton = findViewById(R.id.saveButton);
        manageShortcutsButton = findViewById(R.id.manageShortcutsButton);

        loadSettings();

        saveButton.setOnClickListener(v -> saveSettings());
        manageShortcutsButton.setOnClickListener(v -> {
            Toast.makeText(this, "Shortcuts feature coming soon!", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadSettings() {
        hapticFeedbackSwitch.setChecked(prefs.getBoolean("hapticFeedback", true));
        soundFeedbackSwitch.setChecked(prefs.getBoolean("soundFeedback", true));
        darkThemeSwitch.setChecked(prefs.getBoolean("dark_theme", false));
        ttsEnabledSwitch.setChecked(prefs.getBoolean("tts_enabled", false));
        transliterationSwitch.setChecked(prefs.getBoolean("transliteration_mode", false));
        autoSendSwitch.setChecked(prefs.getBoolean("auto_send", false));
        transliterationSwitch.setChecked(prefs.getBoolean("transliteration_mode", false));
        
        String apiKey = prefs.getString("groqApiKey", "");
        if (!apiKey.isEmpty()) {
            apiKeyInput.setText(apiKey);
        }
    }

    private void saveSettings() {
        SharedPreferences.Editor editor = prefs.edit();
        
        editor.putBoolean("hapticFeedback", hapticFeedbackSwitch.isChecked());
        editor.putBoolean("soundFeedback", soundFeedbackSwitch.isChecked());
        editor.putBoolean("dark_theme", darkThemeSwitch.isChecked());
        editor.putBoolean("tts_enabled", ttsEnabledSwitch.isChecked());
        editor.putBoolean("transliteration_mode", transliterationSwitch.isChecked());
        editor.putBoolean("auto_send", autoSendSwitch.isChecked());
        editor.putString("groqApiKey", apiKeyInput.getText().toString().trim());
        
        editor.apply();
        
        Toast.makeText(this, "✅ Settings saved! Restart keyboard to apply.", Toast.LENGTH_LONG).show();
        finish();
    }
}
