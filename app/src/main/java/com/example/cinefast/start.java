package com.example.cinefast;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class start extends AppCompatActivity {
    ImageView main_logo;
    Animation logo;
    private static final String PREF_NAME = "cinefast_session_pref_v3";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.start);
        main_logo = findViewById(R.id.image_logo);

        applyanimation();
        checkSessionAndMove();
    }

    private void applyanimation() {
        logo = AnimationUtils.loadAnimation(this, R.anim.logo);
        main_logo.startAnimation(logo);
    }

    private void checkSessionAndMove() {
        new Handler().postDelayed(() -> {
            SharedPreferences sharedPreferences = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
            boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);

            if (isLoggedIn) {
                startActivity(new Intent(start.this, MainActivity.class));
            } else {
                startActivity(new Intent(start.this, Onboarding.class));
            }
            finish();
        }, 5000);
    }
}