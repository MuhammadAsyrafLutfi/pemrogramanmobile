package com.example.latihanintent2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NilaiWawancaraActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nilai_wawancara);

        EditText etKomunikasi = findViewById(R.id.etKomunikasi);
        EditText etPenampilan = findViewById(R.id.etPenampilan);
        EditText etPengetahuan = findViewById(R.id.etPengetahuan);
        Button btnHitung = findViewById(R.id.btnHitung);
        TextView tvHasil = findViewById(R.id.tvHasil);

        btnHitung.setOnClickListener(v -> {
            String a = etKomunikasi.getText().toString();
            String b = etPenampilan.getText().toString();
            String c = etPengetahuan.getText().toString();

            if (a.isEmpty() || b.isEmpty() || c.isEmpty()) {
                Toast.makeText(this, "Isi semua nilai terlebih dahulu", Toast.LENGTH_SHORT).show();
                return;
            }

            double rata = (Integer.parseInt(a) + Integer.parseInt(b) + Integer.parseInt(c)) / 3.0;
            String keterangan = rata >= 70 ? "LULUS" : "TIDAK LULUS";
            tvHasil.setText(String.format("Rata-rata: %.1f\nKeterangan: %s", rata, keterangan));
        });
    }
}