package com.example.healthtracker;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import java.util.ArrayList;
import java.util.List;

public class MonthlyStatsActivity extends AppCompatActivity {

    private LineChart lineChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_monthly_stats);

        lineChart = findViewById(R.id.lineChart);

        // Mock data for 30 days
        List<Entry> intakeEntries = new ArrayList<>();
        List<Entry> expectedEntries = new ArrayList<>();
        for (int i = 1; i <= 30; i++) {
            intakeEntries.add(new Entry(i, (float) Math.random() * 100)); // Mock intake
            expectedEntries.add(new Entry(i, 50.0f)); // Mock expected
        }

        LineDataSet intakeDataSet = new LineDataSet(intakeEntries, "Intake");
        LineDataSet expectedDataSet = new LineDataSet(expectedEntries, "Expected");

        LineData lineData = new LineData(intakeDataSet, expectedDataSet);
        lineChart.setData(lineData);
        lineChart.invalidate();
    }
}