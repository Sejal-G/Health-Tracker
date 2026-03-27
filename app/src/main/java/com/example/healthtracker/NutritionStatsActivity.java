package com.example.healthtracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class NutritionStatsActivity extends AppCompatActivity {

    private TextView statsTextView;
    private Button addToTrackerButton;
    private SharedPreferences prefs;
    private boolean isLoggedIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nutrition_stats);

        statsTextView = findViewById(R.id.statsTextView);
        addToTrackerButton = findViewById(R.id.addToTrackerButton);
        prefs = getSharedPreferences("HealthTracker", MODE_PRIVATE);
        isLoggedIn = prefs.getBoolean("loggedIn", false);

        String description = getIntent().getStringExtra("description");
        // Mock stats based on description
        float fats = 10.0f; // Mock
        float carbs = 20.0f;
        float protein = 15.0f;
        float fiber = 5.0f;

        statsTextView.setText("Fats: " + fats + "g\nCarbs: " + carbs + "g\nProtein: " + protein + "g\nFiber: " + fiber + "g");

        addToTrackerButton.setOnClickListener(v -> {
            if (isLoggedIn) {
                // Add to daily tracker
                SharedPreferences.Editor editor = prefs.edit();
                editor.putFloat("dailyFats", prefs.getFloat("dailyFats", 0) + fats);
                editor.putFloat("dailyCarbs", prefs.getFloat("dailyCarbs", 0) + carbs);
                editor.putFloat("dailyProtein", prefs.getFloat("dailyProtein", 0) + protein);
                editor.putFloat("dailyFiber", prefs.getFloat("dailyFiber", 0) + fiber);
                editor.apply();
                finish();
            } else {
                // Guest mode, just show
            }
        });
    }
}