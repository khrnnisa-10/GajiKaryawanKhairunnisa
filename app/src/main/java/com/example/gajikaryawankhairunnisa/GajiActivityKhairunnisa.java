package com.example.gajikaryawankhairunnisa;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import java.text.NumberFormat;
import java.util.Locale;

public class GajiActivityKhairunnisa extends AppCompatActivity {

    // Deklarasi Variabel
    EditText etNIK, etNama, etGajiPokok, etTunjanganJabatan, etHariKerja;
    TextView tvMakan, tvTransport, tvKotor, tvBersih;
    Button btnHitung, btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gaji_khairunnisa); // Layout yang sudah diganti

        // --- 1. INISIALISASI (ID baru: _khairunnisa) ---
        etNIK = findViewById(R.id.et_nik_khairunnisa);
        etNama = findViewById(R.id.et_nama_khairunnisa);
        etGajiPokok = findViewById(R.id.et_gaji_pokok_khairunnisa);
        etTunjanganJabatan = findViewById(R.id.et_tunjangan_jabatan_khairunnisa);
        etHariKerja = findViewById(R.id.et_hari_kerja_khairunnisa);

        tvMakan = findViewById(R.id.tv_makan_khairunnisa);
        tvTransport = findViewById(R.id.tv_transport_khairunnisa);
        tvKotor = findViewById(R.id.tv_kotor_khairunnisa);
        tvBersih = findViewById(R.id.tv_bersih_khairunnisa);

        btnHitung = findViewById(R.id.btn_hitung_khairunnisa);
        btnKembali = findViewById(R.id.btn_kembali_khairunnisa);

        // --- 2. LOGIKA LISTENER ---
        btnHitung.setOnClickListener(v -> hitungGaji());
        btnKembali.setOnClickListener(v -> finish());
    }

    // --- 3. METODE HITUNG GAJI ---
    private void hitungGaji() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));

        try {
            double gajiPokok = Double.parseDouble(etGajiPokok.getText().toString());
            double tunjanganJabatan = Double.parseDouble(etTunjanganJabatan.getText().toString());
            int hariKerja = Integer.parseInt(etHariKerja.getText().toString());

            // Perhitungan gaji
            double tunjanganMakan = hariKerja * 10000.0;
            double tunjanganTransport = hariKerja * 5000.0;
            double gajiKotor = gajiPokok + tunjanganJabatan + tunjanganMakan + tunjanganTransport;
            double pajak = gajiKotor * 0.10;
            double gajiBersih = gajiKotor - pajak;

            // Tampilkan hasil
            tvMakan.setText("Tunjangan Makan: " + nf.format(tunjanganMakan));
            tvTransport.setText("Tunjangan Transport: " + nf.format(tunjanganTransport));
            tvKotor.setText("Gaji Kotor: " + nf.format(gajiKotor));
            tvBersih.setText("Gaji Bersih: " + nf.format(gajiBersih));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Mohon lengkapi semua input data angka yang wajib.", Toast.LENGTH_LONG).show();
        }
    }
}
