package com.example.cinefast;

import android.os.Bundle;
import android.content.Intent;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    ImageView main_logo;
    Animation logo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        main_logo = findViewById(R.id.image_logo);

        applyanimation();
        movetoonboarding();
    }

    private void applyanimation() {
        logo = AnimationUtils.loadAnimation(this, R.anim.logo);
        main_logo.startAnimation(logo);
    }

    private void movetoonboarding() {
        new Handler().postDelayed(() -> {
            startActivity(new Intent(MainActivity.this, Onboarding.class));
            finish();
        }, 5000);


    }
}