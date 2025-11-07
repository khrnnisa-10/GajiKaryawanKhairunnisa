package com.example.gajikaryawankhairunnisa;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import androidx.cardview.widget.CardView;

public class MainActivityKhairunnisa extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_khairunnisa);

        // --- INISIALISASI CardView (ID menggunakan card_..._khairunnisa) ---
        CardView cardGaji = findViewById(R.id.card_gaji_khairunnisa);
        CardView cardPetunjuk = findViewById(R.id.card_petunjuk_khairunnisa);
        CardView cardTentang = findViewById(R.id.card_tentang_khairunnisa);
        CardView cardExit = findViewById(R.id.card_exit_khairunnisa);

        // A. Intent ke Activity Perhitungan Gaji
        cardGaji.setOnClickListener(v -> {
            Intent intent = new Intent(this, GajiActivityKhairunnisa.class);
            startActivity(intent);
        });

        // B. Intent ke Activity Petunjuk
        cardPetunjuk.setOnClickListener(v -> {
            Intent intent = new Intent(this, PetunjukActivityKhairunnisa.class);
            startActivity(intent);
        });

        // C. Intent ke Activity Tentang
        cardTentang.setOnClickListener(v -> {
            Intent intent = new Intent(this, TentangActivityKhairunnisa.class);
            startActivity(intent);
        });

        // D. Logika Exit
        cardExit.setOnClickListener(v -> {
            finishAffinity(); // Menutup semua activity terkait aplikasi
        });
    }
}