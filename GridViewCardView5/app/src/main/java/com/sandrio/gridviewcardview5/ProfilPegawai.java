package com.sandrio.gridviewcardview5;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

public class ProfilPegawai extends AppCompatActivity {

    EditText edNamaPegawai, edAlamat;
    RadioGroup rgJenisKelamin;
    RadioButton rbPria, rbWanita;
    Spinner spAgama;
    Button btnKirim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil_pegawai);

        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }

        edNamaPegawai = findViewById(R.id.edNamaPegawai);
        edAlamat = findViewById(R.id.edAlamat);
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin);
        rbPria = findViewById(R.id.rbPria);
        rbWanita = findViewById(R.id.rbWanita);
        spAgama = findViewById(R.id.spAgama);
        btnKirim = findViewById(R.id.btnKirim);

        btnKirim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama = edNamaPegawai.getText().toString().trim();
                String alamat = edAlamat.getText().toString().trim();

                if (nama.isEmpty() || alamat.isEmpty()) {
                    Toast.makeText(ProfilPegawai.this,
                            "Nama dan alamat harus diisi", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Umur contoh (tidak ada input umur di form ini), dikirim sebagai float
                float umur = 20.0f;

                Intent x = new Intent(ProfilPegawai.this, ProfilPegawaiKirim.class);
                x.putExtra("nama", nama);
                x.putExtra("alamat", alamat);
                x.putExtra("umur", umur);
                startActivity(x);
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
