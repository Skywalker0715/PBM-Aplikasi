package com.example.datamahasiswa;

// Mengimport library yang diperlukan
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

// Kelas BuatBiodata yang merupakan turunan dari AppCompatActivity untuk membuat activity
public class BuatBiodata extends AppCompatActivity {
    // Deklarasi variabel yang akan digunakan dalam class
    protected Cursor cursor;
    DataHelper dbHelper; // Objek DataHelper untuk mengelola database
    Button ton1, ton2;    // Tombol untuk menyimpan data dan membatalkan input
    EditText text1, text2, text3, text4, text5; // Field input untuk biodata

    // Method onCreate() dipanggil saat activity pertama kali dijalankan
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Menghubungkan activity dengan layout XML
        setContentView(R.layout.activity_buat_biodata);

        // Inisialisasi objek DataHelper untuk mengakses database SQLite
        dbHelper = new DataHelper(this);
        // Menghubungkan EditText di layout dengan kode Java
        text1 = (EditText) findViewById(R.id.editText1);
        text2 = (EditText) findViewById(R.id.editText2);
        text3 = (EditText) findViewById(R.id.editText3);
        text4 = (EditText) findViewById(R.id.editText4);
        text5 = (EditText) findViewById(R.id.editText5);
        // Menghubungkan Button di layout dengan kode Java
        ton1 = (Button) findViewById(R.id.button1);
        ton2 = (Button) findViewById(R.id.button2);

        // Listener untuk tombol simpan data (ton1)
        ton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                // Membuat database yang dapat ditulis
                SQLiteDatabase db = dbHelper.getWritableDatabase();
                // Query SQL untuk memasukkan data biodata ke tabel
                db.execSQL("insert into biodata(no, nama, tgl, jk, alamat) values('" +
                        text1.getText().toString() + "','" +
                        text2.getText().toString() + "','" +
                        text3.getText().toString() + "','" +
                        text4.getText().toString() + "','" +
                        text5.getText().toString() + "')");
                // Menampilkan toast sebagai notifikasi "Berhasil" saat data tersimpan
                Toast.makeText(getApplicationContext(), "Berhasil", Toast.LENGTH_LONG).show();
                // Memanggil method RefreshList() di MainActivity untuk memperbarui daftar
                MainActivity.ma.RefreshList();
                // Menutup activity setelah data disimpan
                finish();
            }
        });

        // Listener untuk tombol batal (ton2) yang hanya menutup activity tanpa menyimpan
        ton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                // Menutup activity
                finish();
            }
        });
    }
}
