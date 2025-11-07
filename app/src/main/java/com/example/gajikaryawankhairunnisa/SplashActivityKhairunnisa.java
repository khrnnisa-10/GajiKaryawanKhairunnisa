package com.example.gajikaryawankhairunnisa;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

public class SplashActivityKhairunnisa extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_khairunnisa);

        // Delay 2,5 detik lalu pindah ke MainActivity
        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivityKhairunnisa.this, MainActivityKhairunnisa.class));
            finish();
        }, 2500);
    }
}
