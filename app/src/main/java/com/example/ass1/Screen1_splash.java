package com.example.ass1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Screen1_splash extends AppCompatActivity {

    private static final String PREF_NAME = "cinefast_session_pref_v3";

    private ImageView logo;
    private Animation anim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash1);

        logo = findViewById(R.id.logo);
        anim = AnimationUtils.loadAnimation(this, R.anim.logo_move);
        logo.startAnimation(anim);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // After splash delay, check session
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            SharedPreferences prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
            boolean isLoggedIn = prefs.getBoolean("is_logged_in", false);

            if (isLoggedIn) {
                // Already logged in — skip onboarding and login, go straight to MainActivity
                startActivity(new Intent(Screen1_splash.this, MainActivity.class));
            } else {
                // Not logged in — go through normal onboarding flow
                startActivity(new Intent(Screen1_splash.this, Screen2.class));
            }
            finish();
        }, 3000);
    }

    @Override
    protected void onStart() {
        super.onStart();
        logo.startAnimation(anim);
    }
}