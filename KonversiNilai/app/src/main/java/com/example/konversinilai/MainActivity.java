package com.example.konversinilai;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edNama, edTugas, edKehadiran, edUTS, edUAS;
    private Button btHitung;
    private TextView tvHasil;

    private static final double BOBOT_TUGAS = 0.20;
    private static final double BOBOT_KEHADIRAN = 0.10;
    private static final double BOBOT_UTS = 0.30;
    private static final double BOBOT_UAS = 0.40;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edNama = findViewById(R.id.edNama);
        edTugas = findViewById(R.id.edTugas);
        edKehadiran = findViewById(R.id.edKehadiran);
        edUTS = findViewById(R.id.edUTS);
        edUAS = findViewById(R.id.edUAS);
        btHitung = findViewById(R.id.btHitung);
        tvHasil = findViewById(R.id.tvHasil);

        btHitung.setOnClickListener(v -> hitungNilai());
    }

    private void hitungNilai() {
        String nama = edNama.getText().toString().trim();
        String strTugas = edTugas.getText().toString().trim();
        String strKehadiran = edKehadiran.getText().toString().trim();
        String strUTS = edUTS.getText().toString().trim();
        String strUAS = edUAS.getText().toString().trim();

        if (TextUtils.isEmpty(nama)) {
            edNama.setError("Nama mahasiswa wajib diisi");
            edNama.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(strTugas)) {
            edTugas.setError("Nilai tugas wajib diisi");
            edTugas.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(strKehadiran)) {
            edKehadiran.setError("Nilai kehadiran wajib diisi");
            edKehadiran.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(strUTS)) {
            edUTS.setError("Nilai UTS wajib diisi");
            edUTS.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(strUAS)) {
            edUAS.setError("Nilai UAS wajib diisi");
            edUAS.requestFocus();
            return;
        }

        double tugas, kehadiran, uts, uas;
        try {
            tugas = Double.parseDouble(strTugas);
            kehadiran = Double.parseDouble(strKehadiran);
            uts = Double.parseDouble(strUTS);
            uas = Double.parseDouble(strUAS);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Format nilai tidak valid", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!nilaiValid(tugas) || !nilaiValid(kehadiran) || !nilaiValid(uts) || !nilaiValid(uas)) {
            Toast.makeText(this, "Nilai harus berada di rentang 0 - 100", Toast.LENGTH_SHORT).show();
            return;
        }

        double nilaiAkhir = (tugas * BOBOT_TUGAS)
                + (kehadiran * BOBOT_KEHADIRAN)
                + (uts * BOBOT_UTS)
                + (uas * BOBOT_UAS);

        String hurufMutu = konversiHurufMutu(nilaiAkhir);
        String status = nilaiAkhir >= 55.0 ? "LULUS" : "TIDAK LULUS";

        String hasil = "Nama Mahasiswa : " + nama + "\n"
                + "Nilai Akhir    : " + String.format("%.2f", nilaiAkhir) + "\n"
                + "Huruf Mutu     : " + hurufMutu + "\n"
                + "Status         : " + status;

        tvHasil.setText(hasil);
    }

    private boolean nilaiValid(double nilai) {
        return nilai >= 0.0 && nilai <= 100.0;
    }

    private String konversiHurufMutu(double nilai) {
        if (nilai >= 85.0) return "A";
        else if (nilai >= 80.0) return "A-";
        else if (nilai >= 75.0) return "B+";
        else if (nilai >= 70.0) return "B";
        else if (nilai >= 65.0) return "B-";
        else if (nilai >= 60.0) return "C+";
        else if (nilai >= 55.0) return "C";
        else if (nilai >= 40.0) return "D";
        else return "E";
    }
}