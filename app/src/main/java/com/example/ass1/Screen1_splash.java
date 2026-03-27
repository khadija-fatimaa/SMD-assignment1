package com.example.ass1;

import android.content.Intent;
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
    private ImageView logo;
    private Animation anim;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash1);
        logo=findViewById(R.id.logo);
        anim= AnimationUtils.loadAnimation(this,R.anim.logo_move);
        logo.startAnimation(anim);
        moveToScreen2();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @Override
    protected void onStart(){
        super.onStart();
        logo.startAnimation(anim);
    }
    private void moveToScreen2(){
        new Handler(Looper.getMainLooper()).postDelayed(()->{
            Intent intent=new Intent(Screen1_splash.this, Screen2.class);
            startActivity(intent);
            finish();
        },3000);
    }
}