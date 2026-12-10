package com.sandrio.gridviewcardview5;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    GridView gridMenu;

    String[] judul = {
            "Gaji Pegawai", "Petunjuk Aplikasi", "Tentang Aplikasi",
            "Profil Pegawai", "Nilai Mahasiswa", "Nilai Mahasiswa",
            "Nilai Mahasiswa", "Nilai Mahasiswa", "Nilai Mahasiswa",
            "Nilai Mahasiswa", "Nilai Mahasiswa", "Tentang Kampus"
    };

    int[] gambar = {
            R.drawable.ic_flower, R.drawable.ic_umbrella, R.drawable.ic_party,
            R.drawable.ic_person, R.drawable.ic_flower, R.drawable.ic_flower,
            R.drawable.ic_flower, R.drawable.ic_flower, R.drawable.ic_flower,
            R.drawable.ic_flower, R.drawable.ic_flower, R.drawable.ic_home
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gridMenu = findViewById(R.id.gridMenu);
        gridMenu.setAdapter(new MenuAdapter(this, judul, gambar));

        gridMenu.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent;
            switch (position) {
                case 0:
                    intent = new Intent(MainActivity.this, GajiPegawaiBudi.class);
                    break;
                case 1:
                    intent = new Intent(MainActivity.this, PetunjukAplikasi.class);
                    break;
                case 3:
                    intent = new Intent(MainActivity.this, ProfilPegawai.class);
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    intent = new Intent(MainActivity.this, NilaiActivity.class);
                    break;
                default:
                    Toast.makeText(MainActivity.this, judul[position], Toast.LENGTH_SHORT).show();
                    return;
            }
            startActivity(intent);
        });
    }
}
