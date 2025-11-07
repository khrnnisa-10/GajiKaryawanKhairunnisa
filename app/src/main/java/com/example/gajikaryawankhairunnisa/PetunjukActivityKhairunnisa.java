package com.example.gajikaryawankhairunnisa;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;

public class PetunjukActivityKhairunnisa extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Menghubungkan ke layout activity_petunjuk_khairunnisa.xml
        setContentView(R.layout.activity_petunjuk_khairunnisa);

        // Inisialisasi Tombol Kembali (ID: btn_kembali_petunjuk_khairunnisa)
        Button btnKembali = findViewById(R.id.btn_kembali_petunjuk_khairunnisa);

        // Listener untuk tombol Kembali: menutup activity saat ini
        btnKembali.setOnClickListener(v -> finish());
    }
}
