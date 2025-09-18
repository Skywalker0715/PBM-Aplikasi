package com.example.utspbm;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class AddItemActivity extends AppCompatActivity {
    private EditText editNamaBarang, editJumlahBarang, editLokasiSimpan;
    private Button buttonSave;
    private FirebaseDatabaseHelper databaseHelper;
    private String barangId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_item);

        editNamaBarang = findViewById(R.id.editNamaBarang);
        editJumlahBarang = findViewById(R.id.editJumlahBarang);
        editLokasiSimpan = findViewById(R.id.editLokasiSimpan);
        buttonSave = findViewById(R.id.buttonSave);

        databaseHelper = new FirebaseDatabaseHelper();

        barangId = getIntent().getStringExtra("barangId");
        if (barangId != null) {
            loadBarangData(barangId);
        }

        buttonSave.setOnClickListener(v -> {
            String namaBarang = editNamaBarang.getText().toString();
            int jumlahBarang = Integer.parseInt(editJumlahBarang.getText().toString());
            String lokasiSimpan = editLokasiSimpan.getText().toString();

            Barang barang = new Barang(barangId, namaBarang, jumlahBarang, lokasiSimpan);
            if (barangId == null) {
                databaseHelper.addData(barang);
            } else {
                databaseHelper.updateData(barangId, barang);
            }
            finish();
        });
    }

    private void loadBarangData(String id) {
        // Logika untuk mengisi data barang berdasarkan ID dari Firebase
        // Misalnya, Anda bisa menggunakan databaseHelper.readData() untuk mengambil data
    }
}
