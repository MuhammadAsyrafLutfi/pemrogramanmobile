package com.example.latihanintent2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnProfil = findViewById(R.id.btnProfil);
        Button btnRegister = findViewById(R.id.btnRegister);
        Button btnNilai = findViewById(R.id.btnNilai);
        Button btnTentang = findViewById(R.id.btnTentang);
        Button btnKomentar = findViewById(R.id.btnKomentar);

        btnProfil.setOnClickListener(v ->
                startActivity(new Intent(this, ProfilActivity.class)));

        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));

        btnNilai.setOnClickListener(v ->
                startActivity(new Intent(this, NilaiWawancaraActivity.class)));

        btnTentang.setOnClickListener(v ->
                startActivity(new Intent(this, AboutActivity.class)));

        btnKomentar.setOnClickListener(v ->
                startActivity(new Intent(this, KomentarActivity.class)));
    }
}