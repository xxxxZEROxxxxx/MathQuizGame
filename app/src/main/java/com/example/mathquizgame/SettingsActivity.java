package com.example.mathquizgame;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    RadioGroup radioGroupLanguage, radioGroupLevel;
    RadioButton radioEnglish, radioArabic;
    RadioButton radioEasy, radioMedium, radioHard;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // connect UI elements
        radioGroupLanguage = findViewById(R.id.radioGroupLanguage);
        radioGroupLevel = findViewById(R.id.radioGroupLevel);
        radioEnglish = findViewById(R.id.radioEnglish);
        radioArabic = findViewById(R.id.radioArabic);
        radioEasy = findViewById(R.id.radioEasy);
        radioMedium = findViewById(R.id.radioMedium);
        radioHard = findViewById(R.id.radioHard);
        btnSave = findViewById(R.id.btnSave);

        // load saved settings and set radio buttons
        loadSettings();

        // save button click
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveSettings();
            }
        });
    }

    // load previously saved settings from SharedPreferences
    private void loadSettings() {
        SharedPreferences prefs = getSharedPreferences("GameSettings", MODE_PRIVATE);
        String language = prefs.getString("language", "en");
        String level = prefs.getString("level", "easy");

        // set language radio button
        if (language.equals("ar")) {
            radioArabic.setChecked(true);
        } else {
            radioEnglish.setChecked(true);
        }

        // set level radio button
        if (level.equals("medium")) {
            radioMedium.setChecked(true);
        } else if (level.equals("hard")) {
            radioHard.setChecked(true);
        } else {
            radioEasy.setChecked(true);
        }
    }

    // save selected settings to SharedPreferences
    private void saveSettings() {
        // determine selected language
        String language;
        if (radioArabic.isChecked()) {
            language = "ar";
        } else {
            language = "en";
        }

        // determine selected level
        String level;
        if (radioMedium.isChecked()) {
            level = "medium";
        } else if (radioHard.isChecked()) {
            level = "hard";
        } else {
            level = "easy";
        }

        // save to SharedPreferences
        SharedPreferences prefs = getSharedPreferences("GameSettings", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("language", language);
        editor.putString("level", level);
        editor.apply();

        Toast.makeText(this, "Settings saved!", Toast.LENGTH_SHORT).show();

        // go back to MainActivity
        finish();
    }
}
