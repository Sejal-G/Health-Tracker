package com.example.healthtracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private EditText foodDescription;
    private ImageButton addImageButton;
    private Button showStatsButton;
    private TextView profileTextView;
    private SharedPreferences prefs;
    private boolean isLoggedIn = false;
    private String userDescription = "";
    private String imagePath = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("HealthTracker", MODE_PRIVATE);

        // Check login status
        isLoggedIn = prefs.getBoolean("loggedIn", false);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        foodDescription = findViewById(R.id.foodDescription);
        addImageButton = findViewById(R.id.addImageButton);
        showStatsButton = findViewById(R.id.showStatsButton);
        profileTextView = findViewById(R.id.profileTextView);

        // Setup drawer
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.app_name, R.string.app_name);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_daily) {
                startActivity(new Intent(MainActivity.this, DailyTrackerActivity.class));
            } else if (id == R.id.nav_weekly) {
                startActivity(new Intent(MainActivity.this, WeeklyTrackerActivity.class));
            } else if (id == R.id.nav_monthly) {
                startActivity(new Intent(MainActivity.this, MonthlyStatsActivity.class));
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // Profile
        if (isLoggedIn) {
            String age = prefs.getString("age", "");
            String gender = prefs.getString("gender", "");
            String bmi = prefs.getString("bmi", "");
            profileTextView.setText("Age: " + age + ", Gender: " + gender + ", BMI: " + bmi);
        } else {
            profileTextView.setText("Guest Mode");
        }

        addImageButton.setOnClickListener(v -> {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(intent, 1);
        });

        showStatsButton.setOnClickListener(v -> {
            userDescription = foodDescription.getText().toString();
            // For simplicity, mock stats
            Intent intent = new Intent(MainActivity.this, NutritionStatsActivity.class);
            intent.putExtra("description", userDescription);
            intent.putExtra("imagePath", imagePath);
            startActivity(intent);
        });

        // Reset data if needed
        resetDataIfNecessary();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            // Handle image, for simplicity, just set a path
            imagePath = "captured_image";
            Toast.makeText(this, "Image captured", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetDataIfNecessary() {
        Calendar cal = Calendar.getInstance();
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);

        if (hour == 0) {
            // Reset daily
            SharedPreferences.Editor editor = prefs.edit();
            editor.putFloat("dailyFats", 0);
            editor.putFloat("dailyCarbs", 0);
            editor.putFloat("dailyProtein", 0);
            editor.putFloat("dailyFiber", 0);
            editor.apply();
        }

        if (dayOfWeek == Calendar.SUNDAY && hour == 0) {
            // Reset weekly
            SharedPreferences.Editor editor = prefs.edit();
            editor.putFloat("weeklyFats", 0);
            editor.putFloat("weeklyCarbs", 0);
            editor.putFloat("weeklyProtein", 0);
            editor.putFloat("weeklyFiber", 0);
            editor.apply();
        }
    }
}