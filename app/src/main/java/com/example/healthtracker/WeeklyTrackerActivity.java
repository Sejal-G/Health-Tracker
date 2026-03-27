package com.example.healthtracker;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WeeklyTrackerActivity extends AppCompatActivity {

    private TableLayout tableLayout;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tracker);

        tableLayout = findViewById(R.id.tableLayout);
        prefs = getSharedPreferences("HealthTracker", MODE_PRIVATE);

        // Mock expected
        float expectedFats = 350.0f;
        float expectedCarbs = 1400.0f;
        float expectedProtein = 700.0f;
        float expectedFiber = 175.0f;

        float intakeFats = prefs.getFloat("weeklyFats", 0);
        float intakeCarbs = prefs.getFloat("weeklyCarbs", 0);
        float intakeProtein = prefs.getFloat("weeklyProtein", 0);
        float intakeFiber = prefs.getFloat("weeklyFiber", 0);

        addRow("Fats", intakeFats, expectedFats);
        addRow("Carbs", intakeCarbs, expectedCarbs);
        addRow("Protein", intakeProtein, expectedProtein);
        addRow("Fiber", intakeFiber, expectedFiber);
    }

    private void addRow(String spec, float intake, float expected) {
        TableRow row = new TableRow(this);
        TextView specView = new TextView(this);
        specView.setText(spec);
        specView.setPadding(8, 8, 8, 8);

        TextView intakeView = new TextView(this);
        intakeView.setText(String.valueOf(intake));
        intakeView.setPadding(8, 8, 8, 8);

        TextView expectedView = new TextView(this);
        expectedView.setText(String.valueOf(expected));
        expectedView.setPadding(8, 8, 8, 8);

        row.addView(specView);
        row.addView(intakeView);
        row.addView(expectedView);
        tableLayout.addView(row);
    }
}