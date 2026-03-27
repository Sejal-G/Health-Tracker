package com.example.healthtracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class LandingActivity extends AppCompatActivity {

    private String[] quotes = {
        "You are loved beyond measure.",
        "Every day is a new opportunity to love yourself.",
        "Love is the greatest healer.",
        // Add 27 more quotes here
        "Love yourself first, and everything else falls into line.",
        "You are worthy of love and respect.",
        "Your heart is full of love.",
        "Embrace the love within you.",
        "Love makes the world go round.",
        "You are cherished and adored.",
        "Love is your superpower.",
        "Spread love wherever you go.",
        "You are surrounded by love.",
        "Love is the answer to everything.",
        "Your love lights up the world.",
        "Be kind to yourself with love.",
        "Love is eternal.",
        "You are a beacon of love.",
        "Love heals all wounds.",
        "Cherish the love in your life.",
        "You are loved unconditionally.",
        "Love is the foundation of happiness.",
        "Your love inspires others.",
        "Embrace love in all its forms.",
        "You are worthy of all the love in the world.",
        "Love is the key to joy.",
        "Your heart is pure love.",
        "Love yourself fiercely.",
        "You are loved more than you know.",
        "Love is the greatest gift."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        TextView quoteTextView = findViewById(R.id.quoteTextView);
        Random random = new Random();
        int index = random.nextInt(quotes.length);
        quoteTextView.setText(quotes[index]);

        // Simulate delay or on click to proceed
        quoteTextView.setOnClickListener(v -> {
            Intent intent = new Intent(LandingActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}