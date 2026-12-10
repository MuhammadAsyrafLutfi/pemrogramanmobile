package com.example.latihanintent2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText etNama = findViewById(R.id.etNama);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPosisi = findViewById(R.id.etPosisi);
        Button btnDaftar = findViewById(R.id.btnDaftar);

        btnDaftar.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String posisi = etPosisi.getText().toString().trim();

            if (nama.isEmpty() || email.isEmpty() || posisi.isEmpty()) {
                Toast.makeText(this, "Semua data harus diisi", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Pendaftaran berhasil\nNama: " + nama + "\nPosisi: " + posisi,
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}